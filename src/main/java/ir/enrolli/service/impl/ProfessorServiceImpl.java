package ir.enrolli.service.impl;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CreateProfessorRequest;
import ir.enrolli.model.dto.ProfessorResponse;
import ir.enrolli.model.entity.Professor;
import ir.enrolli.repository.ProfessorRepository;
import ir.enrolli.service.ProfessorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 7:39 PM
 */

@Service
public class ProfessorServiceImpl implements ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorServiceImpl(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }


    @Override
    @Transactional
    public ProfessorResponse create(CreateProfessorRequest createProfessorRequest) {
        if (professorRepository.existsByProfessorCode(createProfessorRequest.professorCode())) {
            throw new ConflictException("professorCode already exists: " + createProfessorRequest.professorCode());
        }
        Professor professor = Professor.builder()
                .fullName(createProfessorRequest.fullName())
                .professorCode(createProfessorRequest.professorCode())
                .build();
        professorRepository.save(professor);
        return toResponse(professor);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfessorResponse getById(Long id) {
        return toResponse(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Professor getEntityById(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("professor not found: id= " + id));
    }

    @Override
    public List<ProfessorResponse> getAll() {
        return professorRepository.findAll()
                .stream()
                .map(ProfessorServiceImpl::toResponse)
                .toList();
    }

    private static ProfessorResponse toResponse(Professor professor) {
        return new ProfessorResponse(
                professor.getId(),
                professor.getFullName(),
                professor.getProfessorCode()
        );
    }
}
