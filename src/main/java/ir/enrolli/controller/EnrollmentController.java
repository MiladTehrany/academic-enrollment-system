package ir.enrolli.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.enrolli.model.dto.CreateEnrollmentRequest;
import ir.enrolli.model.dto.EnrollmentResponse;
import ir.enrolli.service.EnrollmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 12:21 PM
 */

@Tag(
        name = "Enrollments",
        description = "Student enrollment (course selection) APIs"
)

@Validated
@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @Operation(
            summary = "Enroll a student",
            description = "Enrolls a student into a course offering (student chooses an offering = course + professor + term)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Enrollment created",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = EnrollmentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Student or offering not found",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Conflict (already enrolled / capacity / business rule)",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse enroll(@Valid @RequestBody CreateEnrollmentRequest request) {
        return enrollmentService.create(request);
    }

    @Operation(
            summary = "Get student enrollments for term",
            description = "Returns all enrollments of a student in the specified term."
    )
    @GetMapping
    public List<EnrollmentResponse> getStudentEnrollmentsForTerm(
            @RequestParam @Positive Long studentId,
            @RequestParam @NotBlank String term
    ) {
        return enrollmentService.getStudentEnrollmentsForTerm(studentId, term);
    }
}
