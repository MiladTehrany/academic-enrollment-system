package ir.enrolli.model.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 7:34 PM
 */
public record CreateProfessorRequest(
        @NotBlank @Size(max = 100) String fullName,
        @NotBlank @Size(max = 30) String professorCode
) {
}
