package ir.enrolli.service;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CreateProfessorRequest;
import ir.enrolli.model.dto.ProfessorResponse;
import ir.enrolli.model.entity.Professor;
import ir.enrolli.repository.ProfessorRepository;
import ir.enrolli.service.impl.ProfessorServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 7:46 PM
 */

public class ProfessorServiceImplTest {

    private final ProfessorRepository repository = mock(ProfessorRepository.class);
    private final ProfessorService service = new ProfessorServiceImpl(repository);

    @Test
    void create_shouldSaveProfessor_whenProfessorCodeIsUnique() {
        when(repository.existsByProfessorCode("P-100")).thenReturn(false);

        Professor professor = new Professor("Dr X", "P-100");
        when(repository.save(any(Professor.class))).thenReturn(professor);

        ProfessorResponse response = service.create(new CreateProfessorRequest("Dr X", "P-100"));

        assertEquals("Dr X", response.fullName());
        assertEquals("P-100", response.professorCode());

        verify(repository).existsByProfessorCode("P-100");
        verify(repository).save(any(Professor.class));
        verifyNoMoreInteractions(repository);
    }

    @Test
    void create_shouldThrowConflict_whenProfessorCodeAlreadyExists() {
        when(repository.existsByProfessorCode("P-100")).thenReturn(true);

        assertThrows(ConflictException.class,
                () -> service.create(new CreateProfessorRequest("Dr X", "P-100")));

        verify(repository).existsByProfessorCode("P-100");
        verify(repository, never()).save(any());
        verifyNoMoreInteractions(repository);
    }

    @Test
    void create_shouldReturnProfessor_whenExists() {
        Professor professor = new Professor("Dr X", "P-100");
        when(repository.findById(1L)).thenReturn(Optional.of(professor));

        ProfessorResponse professorResponse = service.getById(1L);
        assertEquals("Dr X", professorResponse.fullName());
        assertEquals("P-100", professorResponse.professorCode());

        verify(repository).findById(1L);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void getById_shouldThrowNotFound_whenMissing() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.getById(1L));

        verify(repository).findById(1L);
        verifyNoMoreInteractions(repository);
    }
}
