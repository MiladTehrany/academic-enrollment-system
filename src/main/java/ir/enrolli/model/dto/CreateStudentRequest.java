package ir.enrolli.model.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 9:10 PM
 */
public record CreateStudentRequest(
        @NotBlank @Size(max = 100) String fullName,
        @NotBlank @Size(max = 30) String studentNumber
) {
}
