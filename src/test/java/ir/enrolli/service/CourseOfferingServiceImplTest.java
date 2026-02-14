package ir.enrolli.service;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.model.dto.CourseOfferingResponse;
import ir.enrolli.model.dto.CreateCourseOfferingRequest;
import ir.enrolli.model.entity.Course;
import ir.enrolli.model.entity.CourseOffering;
import ir.enrolli.model.entity.Professor;
import ir.enrolli.model.enumeration.OfferingStatus;
import ir.enrolli.repository.CourseOfferingRepository;
import ir.enrolli.service.impl.CourseOfferingServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 12:19 AM
 */
public class CourseOfferingServiceImplTest {

    private final CourseOfferingRepository repository = mock(CourseOfferingRepository.class);
    private final CourseService courseService = mock(CourseService.class);
    private final ProfessorService professorService = mock(ProfessorService.class);

    private final CourseOfferingService service =
            new CourseOfferingServiceImpl(repository, courseService, professorService);

    @Test
    void create_shouldSaveOffering_whenUnique() {
        Course course = new Course("Intro", "CS-100", 3);
        Professor professor = new Professor("Dr X", "P-100");

        when(courseService.getEntityById(1L)).thenReturn(course);
        when(professorService.getEntityById(2L)).thenReturn(professor);

        when(repository.existsByCourseIdAndProfessorIdAndTerm(
                any(), any(), eq("2026-Spring")
        )).thenReturn(false);
        when(repository.save(any(CourseOffering.class))).
                thenAnswer(inv -> inv.getArgument(0));
        CourseOfferingResponse response = service.create(new CreateCourseOfferingRequest(1L, 2L, "2026-Spring", 30));

        assertEquals("2026-Spring", response.term());
        assertEquals(30, response.capacity());
        assertEquals(OfferingStatus.OPEN, response.status());

        verify(courseService).getEntityById(1L);
        verify(professorService).getEntityById(2L);
        verify(repository).existsByCourseIdAndProfessorIdAndTerm(any(), any(), eq("2026-Spring"));
        verify(repository).save(any(CourseOffering.class));
        verifyNoMoreInteractions(repository, courseService, professorService);
    }

    @Test
    void create_shouldThrowConflict_whenOfferingAlreadyExists() {
        Course course = new Course("Intro", "CS-100", 3);
        Professor professor = new Professor("Dr X", "P-100");

        when(courseService.getEntityById(1L)).thenReturn(course);
        when(professorService.getEntityById(2L)).thenReturn(professor);

        when(repository.existsByCourseIdAndProfessorIdAndTerm(any(), any(), eq("2026-Spring"))).thenReturn(true);

        assertThrows(ConflictException.class,
                () -> service.create(new CreateCourseOfferingRequest(1L, 2L, "2026-Spring", 30)));

        verify(courseService).getEntityById(1L);
        verify(professorService).getEntityById(2L);
        verify(repository).existsByCourseIdAndProfessorIdAndTerm(any(), any(), eq("2026-Spring"));
        verify(repository, never()).save(any());
        verifyNoMoreInteractions(repository,  courseService, professorService);
    }
}
