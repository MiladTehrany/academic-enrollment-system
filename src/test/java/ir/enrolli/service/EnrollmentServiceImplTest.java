package ir.enrolli.service;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CreateEnrollmentRequest;
import ir.enrolli.model.dto.EnrollmentResponse;
import ir.enrolli.model.entity.CourseOffering;
import ir.enrolli.model.entity.Enrollment;
import ir.enrolli.model.entity.Student;
import ir.enrolli.model.enumeration.EnrollmentStatus;
import ir.enrolli.model.enumeration.OfferingStatus;
import ir.enrolli.repository.EnrollmentRepository;
import ir.enrolli.service.impl.EnrollmentServiceImpl;
import ir.enrolli.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 2:28 AM
 */
public class EnrollmentServiceImplTest {

    private final EnrollmentRepository repository = mock(EnrollmentRepository.class);
    private final StudentService studentService = mock(StudentService.class);
    private final CourseOfferingService courseOfferingService = mock(CourseOfferingService.class);
    private final EnrollmentService enrollmentService = new EnrollmentServiceImpl(repository, studentService, courseOfferingService);

    @Test
    void create_shouldCreateEnrollment_whenValidAndCapacityAvailable() {
        Long studentId = 1L;
        Long courseOfferingId = 10L;

        Student student = mock(Student.class);
        when(student.getId()).thenReturn(studentId);

        CourseOffering courseOffering = mock(CourseOffering.class);
        when(courseOffering.getId()).thenReturn(courseOfferingId);
        when(courseOffering.getStatus()).thenReturn(OfferingStatus.OPEN);
        when(courseOffering.getCapacity()).thenReturn(30);

        when(studentService.getEntityById(studentId)).thenReturn(student);
        when(courseOfferingService.getEntityById(courseOfferingId)).thenReturn(courseOffering);

        when(repository.existsByStudentIdAndCourseOfferingId(studentId, courseOfferingId)).thenReturn(false);
        when(repository.countByCourseOfferingIdAndEnrollmentStatus(courseOfferingId, EnrollmentStatus.ENROLLED)).thenReturn(5L);

        when(repository.save(any(Enrollment.class))).thenAnswer(i -> i.getArgument(0));

        EnrollmentResponse response = enrollmentService.create(new CreateEnrollmentRequest(studentId, courseOfferingId));

        assertEquals(studentId, response.studentId());
        assertEquals(courseOfferingId, response.courseOfferingId());
        assertEquals(EnrollmentStatus.ENROLLED, response.status());

        verify(studentService).getEntityById(studentId);
        verify(courseOfferingService).getEntityById(courseOfferingId);
        verify(repository).existsByStudentIdAndCourseOfferingId(studentId, courseOfferingId);
        verify(repository).countByCourseOfferingIdAndEnrollmentStatus(courseOfferingId, EnrollmentStatus.ENROLLED);
        verify(repository).save(any(Enrollment.class));
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }

    @Test
    void create_shouldThrowConflict_whenOfferingIsClosed() {
        Long studentId = 1L;
        Long courseOfferingId = 10L;

        Student student = mock(Student.class);
        when(student.getId()).thenReturn(studentId);

        CourseOffering courseOffering = mock(CourseOffering.class);
        when(courseOffering.getId()).thenReturn(courseOfferingId);
        when(courseOffering.getStatus()).thenReturn(OfferingStatus.CLOSED);

        when(studentService.getEntityById(studentId)).thenReturn(student);
        when(courseOfferingService.getEntityById(courseOfferingId)).thenReturn(courseOffering);

        assertThrows(ConflictException.class,
                () -> enrollmentService.create(new CreateEnrollmentRequest(studentId, courseOfferingId)));

        verify(studentService).getEntityById(studentId);
        verify(courseOfferingService).getEntityById(courseOfferingId);

        verify(repository, never()).existsByStudentIdAndCourseOfferingId(anyLong(), anyLong());
        verify(repository, never()).countByCourseOfferingIdAndEnrollmentStatus(anyLong(), any());
        verify(repository, never()).save(any());
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }

    @Test
    void create_shouldThrowConflict_whenStudentAlreadyEnrolledForOffering() {
        Long studentId = 1L;
        Long courseOfferingId = 10L;

        Student student = mock(Student.class);
        when(student.getId()).thenReturn(studentId);

        CourseOffering courseOffering = mock(CourseOffering.class);
        when(courseOffering.getId()).thenReturn(courseOfferingId);
        when(courseOffering.getStatus()).thenReturn(OfferingStatus.OPEN);

        when(studentService.getEntityById(studentId)).thenReturn(student);
        when(courseOfferingService.getEntityById(courseOfferingId)).thenReturn(courseOffering);

        when(repository.existsByStudentIdAndCourseOfferingId(studentId, courseOfferingId)).thenReturn(true);

        assertThrows(ConflictException.class,
                () ->  enrollmentService.create(new CreateEnrollmentRequest(studentId, courseOfferingId)));

        verify(studentService).getEntityById(studentId);
        verify(courseOfferingService).getEntityById(courseOfferingId);
        verify(repository).existsByStudentIdAndCourseOfferingId(studentId, courseOfferingId);

        verify(repository, never()).countByCourseOfferingIdAndEnrollmentStatus(anyLong(), any());
        verify(repository, never()).save(any());
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }

    @Test
    void create_shouldThrowConflict_whenCapacityIsFull() {
        Long studentId = 1L;
        Long courseOfferingId = 10L;

        Student student = mock(Student.class);
        when(student.getId()).thenReturn(studentId);

        CourseOffering courseOffering = mock(CourseOffering.class);
        when(courseOffering.getId()).thenReturn(courseOfferingId);
        when(courseOffering.getStatus()).thenReturn(OfferingStatus.OPEN);
        when(courseOffering.getCapacity()).thenReturn(2);

        when(studentService.getEntityById(studentId)).thenReturn(student);
        when(courseOfferingService.getEntityById(courseOfferingId)).thenReturn(courseOffering);

        when(repository.existsByStudentIdAndCourseOfferingId(studentId, courseOfferingId)).thenReturn(false);
        when(repository.countByCourseOfferingIdAndEnrollmentStatus(courseOfferingId, EnrollmentStatus.ENROLLED)).thenReturn(2L); //Full Capacity

        assertThrows(ConflictException.class,
                () -> enrollmentService.create(new CreateEnrollmentRequest(studentId, courseOfferingId)));

        verify(studentService).getEntityById(studentId);
        verify(courseOfferingService).getEntityById(courseOfferingId);
        verify(repository).existsByStudentIdAndCourseOfferingId(studentId, courseOfferingId);
        verify(repository).countByCourseOfferingIdAndEnrollmentStatus(courseOfferingId, EnrollmentStatus.ENROLLED);

        verify(repository, never()).save(any());
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }

    @Test
    void create_shouldPropagateNotFound_whenStudentMissing() {
        Long studentId = 1L;
        Long courseOfferingId = 10L;

        when(studentService.getEntityById(studentId)).thenThrow(new ResourceNotFoundException("Student not found"));

        assertThrows(ResourceNotFoundException.class,
                () ->  enrollmentService.create(new CreateEnrollmentRequest(studentId, courseOfferingId)));

        verify(studentService).getEntityById(studentId);
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }

    @Test
    void create_shouldPropagateNotFound_whenOfferingMissing() {
        Long studentId = 1L;
        Long courseOfferingId = 10L;

        Student student = mock(Student.class);
        when(student.getId()).thenReturn(studentId);

        when(studentService.getEntityById(studentId)).thenReturn(student);
        when(courseOfferingService.getEntityById(courseOfferingId)).thenThrow(new ResourceNotFoundException("Course Offering not found"));

        assertThrows(ResourceNotFoundException.class,
                () -> enrollmentService.create(new CreateEnrollmentRequest(studentId, courseOfferingId)));

        verify(studentService).getEntityById(studentId);
        verify(courseOfferingService).getEntityById(courseOfferingId);

        verify(repository, never()).existsByStudentIdAndCourseOfferingId(anyLong(), anyLong());
        verify(repository, never()).countByCourseOfferingIdAndEnrollmentStatus(anyLong(), any());
        verify(repository, never()).save(any());
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }

    @Test
    void listStudentEnrollmentsForTerm_shouldReturnEnrollments_usingFetchJoinQuery() {
        Long studentId = 1L;
        String term = "2026-Spring";

        when(studentService.getEntityById(studentId)).thenReturn(mock(Student.class));

        Enrollment enrollmentOne = mock(Enrollment.class);
        Enrollment enrollmentTwo = mock(Enrollment.class);

        when(repository.findStudentEnrollmentsForTermWithDetails(studentId, term, EnrollmentStatus.ENROLLED))
                .thenReturn(List.of(enrollmentOne, enrollmentTwo));

        when(enrollmentOne.getStudent()).thenReturn(mock(Student.class));
        when(enrollmentTwo.getStudent()).thenReturn(mock(Student.class));
        when(enrollmentOne.getCourseOffering()).thenReturn(mock(CourseOffering.class));
        when(enrollmentTwo.getCourseOffering()).thenReturn(mock(CourseOffering.class));
        when(enrollmentOne.getEnrollmentStatus()).thenReturn(EnrollmentStatus.ENROLLED);
        when(enrollmentTwo.getEnrollmentStatus()).thenReturn(EnrollmentStatus.ENROLLED);

        List<EnrollmentResponse> responses = enrollmentService.getStudentEnrollmentsForTerm(studentId, term);

        assertEquals(2, responses.size());

        verify(studentService).getEntityById(studentId);
        verify(repository).findStudentEnrollmentsForTermWithDetails(studentId, term, EnrollmentStatus.ENROLLED);
        verifyNoMoreInteractions(repository,  studentService, courseOfferingService);
    }
}
