package Thyme_wizards.user.jpa;

import io.github.wimdeblauwe.jpearl.AbstractEntity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.Audited;
import Thyme_wizards.user.Email;
import Thyme_wizards.user.EmailAttributeConverter;
import jakarta.persistence.Convert;

import java.time.LocalDate;

@Entity
@Table(name = "tw_user")
@Audited.Table(name = "tt_user")
public class User extends AbstractEntity<UserId> {

    @NotNull
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "firstName", column = @Column(name = "first_name", nullable = false)),
            @AttributeOverride(name = "lastName", column = @Column(name = "last_name", nullable = false))
    })
    private UserName userName; //<.>
    @NotNull
    @Enumerated(EnumType.STRING)
    private Gender gender; //<.>
    @NotNull
    private LocalDate birthday; //<.>
    @NotNull
    @Convert(converter = EmailAttributeConverter.class)
    private Email email; //<.>
    @NotNull
    @Embedded
    @AttributeOverride(name = "number", column = @Column(name = "phone_number", nullable = false))
    private PhoneNumber phoneNumber; //<.>

    protected User() {
    }

    public User(UserId id,
                UserName userName,
                Gender gender,
                LocalDate birthday,
                Email email,
                PhoneNumber phoneNumber) {
        super(id);
        this.userName = userName;
        this.gender = gender;
        this.birthday = birthday;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public User(UserId id) {
        super(id);
    }

    public UserName getUserName() {
        return userName;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public Email getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }
}