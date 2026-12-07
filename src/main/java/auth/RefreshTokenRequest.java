package auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RefreshTokenRequest {
    @Schema(description = "Refsresh Token")
    @NotBlank
    @Size(max = 128)
    String refreshToken;
}{}
