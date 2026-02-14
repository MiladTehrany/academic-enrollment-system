package ir.enrolli.model.dto;

import ir.enrolli.model.enumeration.EnrollmentStatus;

import java.time.Instant;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 12:47 AM
 */

public record EnrollmentResponse(
        Long id,
        Long studentId,
        Long courseOfferingId,
        EnrollmentStatus status,
        Instant createAt
) {
}
