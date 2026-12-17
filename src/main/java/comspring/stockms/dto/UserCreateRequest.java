package comspring.stockms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank
        @Size (min=5, max=40)
        String name,

        @NotBlank
        @Size (min=5, max=40)
        String username,

        @NotBlank
        @Email
        @Size (min=5, max=40)
        String email,

        @NotBlank
        @Size (min=8, max=50)
        String password


) {
}
