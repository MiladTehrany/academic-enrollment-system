package ir.enrolli.service;

import ir.enrolli.model.dto.CourseResponse;
import ir.enrolli.model.dto.CreateCourseRequest;
import ir.enrolli.model.entity.Course;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 8:37 PM
 */
public interface CourseService {

    CourseResponse create(CreateCourseRequest request);

    CourseResponse getById(Long id);

    Course getEntityById(Long id);

    List<CourseResponse> getAll();
}
