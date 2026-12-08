package Thyme_wizards.user.jpa;

import Thyme_wizards.user.Email;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.PagingAndSortingRepository;

@Transactional(readOnly = true)
public interface UserRepository extends CrudRepository<User, UserId>, PagingAndSortingRepository<User, UserId>, UserRepositoryCustom {
    boolean existsByEmail(Email email);
}