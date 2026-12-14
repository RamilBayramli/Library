package controler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import Service.UserService;
import userDto.UserResponse;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/me")
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get current user")
    @SecurityRequirement(name = "bearerAuth")
    @GetMapping
    public UserResponse me(Authentication authentication) {
        return userService.getCurrentUser(
                authentication.getName()
        );
    }
}