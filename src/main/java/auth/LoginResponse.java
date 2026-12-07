package auth;

public record LoginResponse {
    String token,
    String tokenType,
    String refreshToken
}
