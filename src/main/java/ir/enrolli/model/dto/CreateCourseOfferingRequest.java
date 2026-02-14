package ir.enrolli.model.dto;


import jakarta.validation.constraints.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 9:24 PM
 */
public record CreateCourseOfferingRequest (
        @NotNull @Positive Long id,
        @NotNull @Positive Long professorId,
        @NotBlank @Size(max = 30) String term,
        @Min(1) int capacity
){
}
