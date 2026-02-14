package ir.enrolli.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.enrolli.model.dto.CourseOfferingResponse;
import ir.enrolli.model.dto.CreateCourseOfferingRequest;
import ir.enrolli.service.CourseOfferingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 6:46 PM
 */

@Tag(
        name = "Course Offerings",
        description = "Create and query course offerings for a specific term (course + professor + term)."
)

@Validated
@RestController
@RequestMapping("/api/offering")
public class CourseOfferingController {

    private final CourseOfferingService courseOfferingService;

    public CourseOfferingController(CourseOfferingService courseOfferingService) {
        this.courseOfferingService = courseOfferingService;
    }

    @Operation(
            summary = "Create a course offering",
            description = "Creates an offering for a course taught by a professor in a given term."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Offering created",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CourseOfferingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Referenced course/professor not found",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Conflict (duplicate offering / business rule)",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseOfferingResponse create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Offering creation payload",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CreateCourseOfferingRequest.class))
            )
            @Valid @RequestBody CreateCourseOfferingRequest request) {
        return courseOfferingService.create(request);
    }

    @Operation(summary = "Get offering by id")
    @GetMapping("/{id}")
    public CourseOfferingResponse getById(@PathVariable @Positive Long id) {
        return courseOfferingService.getById(id);
    }

    @Operation(summary = "List offerings by term", description = "Returns all offerings for the provided term.")
    @GetMapping
    public List<CourseOfferingResponse> getAllByTerm(
            @RequestParam @NotBlank @Size(max = 30) String term
    ) {
        return courseOfferingService.getAllByTerm(term);
    }
}
