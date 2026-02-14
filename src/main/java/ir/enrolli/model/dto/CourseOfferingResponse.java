package ir.enrolli.model.dto;

import ir.enrolli.model.enumeration.OfferingStatus;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 9:26 PM
 */
public record CourseOfferingResponse(
        Long id,
        Long courseId,
        String courseTitle,
        String courseCode,
        Long professorId,
        String professorFullName,
        String professorCode,
        String term,
        int capacity,
        OfferingStatus status
) {
}
