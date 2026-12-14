package Service;

import Entity.User;
import Reposittory.UserRepository;
import auth.RegisterRequest;
import enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import userDto.UserResponse;

@Service
@RequiredArgsConstructor
public class UserService {

    public UserResponse getCurrentUser(String username) {
        User user = findCurrentUser(username);
        return toResponse(user);
    }

    private final UserRepository userRepository;

    private User findCurrentUser(String username) {

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"
                ));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}