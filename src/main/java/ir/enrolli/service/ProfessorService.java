package ir.enrolli.service;

import ir.enrolli.model.dto.CreateProfessorRequest;
import ir.enrolli.model.dto.ProfessorResponse;
import ir.enrolli.model.entity.Professor;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 7:37 PM
 */
public interface ProfessorService {

    ProfessorResponse create(CreateProfessorRequest createProfessorRequest);
    ProfessorResponse getById(Long id);
    Professor getEntityById(Long id);
    List<ProfessorResponse> getAll();
}
