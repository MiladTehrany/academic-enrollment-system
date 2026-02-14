package ir.enrolli.model.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 12:46 AM
 */

public record CreateEnrollmentRequest(
        @NotNull @Positive Long studentId,
        @NotNull @Positive Long courseOfferingId
) {
}
