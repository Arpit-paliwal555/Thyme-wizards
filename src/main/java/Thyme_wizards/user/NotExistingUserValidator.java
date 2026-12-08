package Thyme_wizards.user;

import Thyme_wizards.user.Email;
import Thyme_wizards.user.jpa.UserRepository;
import Thyme_wizards.user.web.CreateUserFormData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NotExistingUserValidator implements ConstraintValidator<NotExistingUser, CreateUserFormData> {

    private final UserRepository userRepository;

    @Autowired
    public NotExistingUserValidator(UserRepository userRepository) { //<.>
        this.userRepository = userRepository;
    }

    public void initialize(NotExistingUser constraint) { //<.>
        // intentionally empty
    }

    public boolean isValid(CreateUserFormData formData, ConstraintValidatorContext context) {
        if (StringUtils.hasText(formData.getEmail())
                && userRepository.existsByEmail(new Email(formData.getEmail()))) { //<.>
            context.disableDefaultConstraintViolation(); //<.>
            context.buildConstraintViolationWithTemplate("{UserAlreadyExisting}") //<.>
                    .addPropertyNode("email") //<.>
                    .addConstraintViolation(); //<.>

            return false; //<.>
        }

        return true;
    }
}