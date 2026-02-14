package ir.enrolli.service;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CreateStudentRequest;
import ir.enrolli.model.dto.StudentResponse;
import ir.enrolli.model.entity.Student;
import ir.enrolli.repository.StudentRepository;
import ir.enrolli.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 2:38 AM
 */

public class StudentServiceImplTest {

    private final StudentRepository studentRepository = mock(StudentRepository.class);
    private final StudentServiceImpl studentService = new StudentServiceImpl(studentRepository);

    @Test
    void create_shouldSaveStudent_whenStudentNumberIsUnique() {
        when(studentRepository.existsByStudentNumber("S-100")).thenReturn(false);

        Student student = Student.builder().fullName("Milad").studentNumber("S-100").build();
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        StudentResponse studentResponse = studentService.create(new CreateStudentRequest("Milad", "S-100"));

        assertEquals("Milad", studentResponse.fullName());
        assertEquals("S-100", studentResponse.studentNumber());

        verify(studentRepository).existsByStudentNumber("S-100");
        verify(studentRepository).save(any(Student.class));
        verifyNoMoreInteractions(studentRepository);
    }

    @Test
    void create_shouldThrowConflict_whenStudentNumberAlreadyExists() {
        when(studentRepository.existsByStudentNumber("S-100")).thenReturn(true);

        assertThrows(ConflictException.class,
                () -> studentService.create(new CreateStudentRequest("Milad", "S-100")));

        verify(studentRepository).existsByStudentNumber("S-100");
        verify(studentRepository,  never()).save(any());
        verifyNoMoreInteractions(studentRepository);
    }

    @Test
    void getById_shouldReturnStudent_whenExists() {
        Student student = Student.builder().fullName("Milad").studentNumber("S-100").build();
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponse studentServiceById = studentService.getById(1L);
        assertEquals("Milad", studentServiceById.fullName());
        assertEquals("S-100", studentServiceById.studentNumber());

        verify(studentRepository).findById(1L);
        verifyNoMoreInteractions(studentRepository);
    }

    @Test
    void getById_shouldThrowNotFound_whenMissing() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,
                () -> studentService.getById(1L));

        verify(studentRepository).findById(1L);
        verifyNoMoreInteractions(studentRepository);
    }
}
