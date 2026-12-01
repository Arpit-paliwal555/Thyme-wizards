package Thyme_wizards.user.jpa;

import io.github.wimdeblauwe.jpearl.AbstractEntity;

import jakarta.persistence.Entity;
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
    private UserName userName; //<.>
    @NotNull
    private Gender gender; //<.>
    @NotNull
    private LocalDate birthday; //<.>
    @NotNull
    @Convert(converter = EmailAttributeConverter.class)
    private Email email; //<.>
    @NotNull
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