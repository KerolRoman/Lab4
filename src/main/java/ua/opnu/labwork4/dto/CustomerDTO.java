package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "DTO для створення клієнта")
public class CustomerDTO {

    @Schema(description = "Ідентифікатор клієнта", example = "1")
    private Long id;

    @Schema(
            description = "Ім'я клієнта",
            example = "Roman",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "First name cannot be empty")
    private String firstName;

    @Schema(
            description = "Прізвище клієнта",
            example = "Kretsu",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Last name cannot be empty")
    private String lastName;

    @Schema(
            description = "Email клієнта",
            example = "romacretsou@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Email(message = "Invalid email")
    private String email;

    @Schema(
            description = "Телефон клієнта",
            example = "+380671234567",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Phone cannot be empty")
    private String phone;

    public CustomerDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}