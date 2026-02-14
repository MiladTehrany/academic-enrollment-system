package ir.enrolli.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 8:35 PM
 */

public record CreateCourseRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 30) String courseCode,
        @Min(1) @Max(30) int credits
) {
}
