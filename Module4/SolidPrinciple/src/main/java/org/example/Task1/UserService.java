package org.example.Task1;

public class UserService {
    private final UserValidator userValidator;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public UserService(
            UserValidator userValidator,
            UserRepository userRepository,
            EmailService emailService) {
        this.userValidator = userValidator;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public void registerUser(String email, String password) {
        userValidator.validate(email, password);

        User user = new User(email);
        userRepository.save(user);
        emailService.sendWelcomeEmail(user.email());
    }
}
