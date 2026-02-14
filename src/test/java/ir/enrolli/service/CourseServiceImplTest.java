package ir.enrolli.service;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CourseResponse;
import ir.enrolli.model.dto.CreateCourseRequest;
import ir.enrolli.model.entity.Course;
import ir.enrolli.repository.CourseRepository;
import ir.enrolli.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 8:46 PM
 */

public class CourseServiceImplTest {

    private final CourseRepository courseRepository = mock(CourseRepository.class);
    private final CourseService courseService = new CourseServiceImpl(courseRepository);

    @Test
    void create_shouldSaveCourse_whenCourseCodeIsUnique() {
        when(courseRepository.existsByCourseCode("CS-100")).thenReturn(false);

        Course course = new Course("Intro", "CS-100", 3);
        when(courseRepository.save(any(Course.class))).thenReturn(course);

        CourseResponse response = courseService.create(new CreateCourseRequest("Intro", "CS-100", 3));

        assertEquals("Intro", response.title());
        assertEquals("CS-100", response.courseCode());
        assertEquals(3, response.credits());

        verify(courseRepository).existsByCourseCode("CS-100");
        verify(courseRepository).save(any(Course.class));
        verifyNoMoreInteractions(courseRepository);
    }

    @Test
    void create_shouldThrowConflict_whenCourseCodeAlreadyExists() {
        when(courseRepository.existsByCourseCode("CS-100")).thenReturn(true);

        assertThrows(ConflictException.class,
                () -> courseService.create(new CreateCourseRequest("Intro", "CS-100", 3)));

        verify(courseRepository).existsByCourseCode("CS-100");
        verify(courseRepository, never()).save(any());
        verifyNoMoreInteractions(courseRepository);
    }

    @Test
    void create_shouldReturnCourse_whenExist() {
        Course course = new Course("Intro", "CS-100", 3);
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        CourseResponse courseResponse = courseService.getById(1L);

        assertEquals("Intro", courseResponse.title());
        assertEquals("CS-100", courseResponse.courseCode());
        assertEquals(3, courseResponse.credits());

        verify(courseRepository).findById(1L);
        verifyNoMoreInteractions(courseRepository);
    }

    @Test
    void create_shouldThrowNotFound_whenMissing() {
        when(courseRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> courseService.getById(1L));

        verify(courseRepository).findById(1L);
        verifyNoMoreInteractions(courseRepository);
    }
}
