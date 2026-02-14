package ir.enrolli.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.enrolli.model.dto.CreateProfessorRequest;
import ir.enrolli.model.dto.ProfessorResponse;
import ir.enrolli.service.ProfessorService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 4:13 PM
 */

@Tag(
        name = "Professors",
        description = "Create and query professors"
)

@Validated
@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @Operation(summary = "Create professor", description = "Creates a new professor and returns it.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Professor created",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ProfessorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Conflict (business rule / unique constraint)",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProfessorResponse create(@Valid @RequestBody CreateProfessorRequest request) {
        return professorService.create(request);
    }

    @Operation(summary = "Get professor by id")
    @GetMapping("/{id}")
    public ProfessorResponse getProfessorById(@PathVariable @Positive long id) {
        return professorService.getById(id);
    }

    @Operation(summary = "List professors")
    @GetMapping
    public List<ProfessorResponse> getProfessors() {
        return professorService.getAll();
    }
}
