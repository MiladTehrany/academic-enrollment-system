package ir.enrolli.model.dto;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 8:36 PM
 */

public record CourseResponse(
        Long id,
        String title,
        String courseCode,
        int credits
) {
}
