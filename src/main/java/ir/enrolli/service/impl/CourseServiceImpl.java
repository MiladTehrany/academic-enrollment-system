package ir.enrolli.service.impl;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CourseResponse;
import ir.enrolli.model.dto.CreateCourseRequest;
import ir.enrolli.model.entity.Course;
import ir.enrolli.repository.CourseRepository;
import ir.enrolli.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 8:39 PM
 */

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public CourseResponse create(CreateCourseRequest request) {
        if (courseRepository.existsByCourseCode(request.courseCode())) {
            throw new ConflictException(String.format("Course with code %s already exists", request.courseCode()));
        }
        Course course = Course.builder()
                .title(request.title())
                .courseCode(request.courseCode())
                .credits(request.credits())
                .build();
        courseRepository.save(course);
        return toResponse(course);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getById(Long id) {
        return toResponse(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Course getEntityById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course with id: " + id + " not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> getAll() {
        return courseRepository.findAll()
                .stream()
                .map(CourseServiceImpl::toResponse)
                .toList();
    }

    private static CourseResponse toResponse(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getCourseCode(),
                course.getCredits()
        );
    }
}
