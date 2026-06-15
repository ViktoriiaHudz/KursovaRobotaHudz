package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Інформація про користувача")
public class UserDTO {

    @Schema(
            description = "Ідентифікатор користувача",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Ім'я користувача",
            example = "Вікторія",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Ім'я не може бути порожнім")
    private String firstName;

    @Schema(
            description = "Прізвище користувача",
            example = "Гудз",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Прізвище не може бути порожнім")
    private String lastName;

    @Schema(
            description = "Email користувача",
            example = "viktoriia@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Email(message = "Некоректний email")
    @NotBlank(message = "Email не може бути порожнім")
    private String email;

    @Schema(
            description = "Роль користувача",
            example = "Developer",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Роль не може бути порожньою")
    private String role;

    public UserDTO() {
    }

    public UserDTO(Long id,
                   String firstName,
                   String lastName,
                   String email,
                   String role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

}