package Thyme_wizards.user.jpa;

import io.github.wimdeblauwe.jpearl.InMemoryUniqueIdGenerator;
import io.github.wimdeblauwe.jpearl.UniqueIdGenerator;
import Thyme_wizards.user.Email;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.JdbcTemplate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.time.Month;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("data-jpa-test") //<.>
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepositoryTest {
    private final UserRepository repository;
    private final JdbcTemplate jdbcTemplate;
    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    UserRepositoryTest(UserRepository repository,
                           JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @BeforeEach
    void validatePreconditions() {
        assertThat(repository.count()).isZero();
    }

    @Test
    void testSaveUser() {
        UserId id = repository.nextId();
        repository.save(new User(id,
                new UserName("Test", "User"),
                Gender.MALE,
                LocalDate.of(2001, Month.FEBRUARY, 17),
                new Email("test.user@example.com"),
                new PhoneNumber("202 555 0192")));

        entityManager.flush();
        UUID idInDb = jdbcTemplate.queryForObject("SELECT id FROM tw_user", UUID.class); //<.>
        assertThat(idInDb).isEqualTo(id.getId());
    }
    @Test
    void testFindAllPageable() {
        saveUsers(8); //<.>

        Sort sort = Sort.by(Sort.Direction.ASC, "userName.lastName", "userName.firstName"); //<.>
        assertThat(repository.findAll(PageRequest.of(0, 5, sort))) //<.>
                .hasSize(5) //<.>
                .extracting(user -> user.getUserName().getFullName()) //<.>
                .containsExactly("Tommy1 Holt", "Tommy3 Holt", "Tommy5 Holt", "Tommy7 Holt", "Tommy0 Walton"); //<.>

        assertThat(repository.findAll(PageRequest.of(1, 5, sort))) //<.>
                .hasSize(3)
                .extracting(user -> user.getUserName().getFullName())
                .containsExactly("Tommy2 Walton", "Tommy4 Walton", "Tommy6 Walton");

        assertThat(repository.findAll(PageRequest.of(2, 5, sort))).isEmpty(); //<.>
    }

    private void saveUsers(int numberOfUsers) {
        for (int i = 0; i < numberOfUsers; i++) {
            repository.save(new User(repository.nextId(),
                    new UserName(String.format("Tommy%d", i), i % 2 == 0 ? "Walton" : "Holt"),
                    Gender.MALE,
                    LocalDate.of(2001, Month.FEBRUARY, 17),
                    new Email("tommy.walton" + i +
                            "@gmail.com"),
                    new PhoneNumber("202 555 0192")));
        }
    }
    @TestConfiguration //<.>
    static class TestConfig {
        @Bean
        public UniqueIdGenerator<UUID> uniqueIdGenerator() { //<.>
            return new InMemoryUniqueIdGenerator();
        }
    }
}
