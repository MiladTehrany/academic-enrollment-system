package ir.enrolli.service;

import ir.enrolli.model.dto.CourseOfferingResponse;
import ir.enrolli.model.dto.CreateCourseOfferingRequest;
import ir.enrolli.model.entity.CourseOffering;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 9:20 PM
 */
public interface CourseOfferingService {

    CourseOfferingResponse create(CreateCourseOfferingRequest createCourseOfferingRequest);

    CourseOfferingResponse getById(Long id);

    CourseOffering getEntityById(Long id);

    List<CourseOfferingResponse> getAllByTerm(String term);
}
