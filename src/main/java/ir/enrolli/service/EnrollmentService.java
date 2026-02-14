package ir.enrolli.service;

import ir.enrolli.model.dto.CreateEnrollmentRequest;
import ir.enrolli.model.dto.EnrollmentResponse;
import ir.enrolli.model.entity.Enrollment;
import ir.enrolli.repository.EnrollmentRepository;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 12:51 AM
 */

public interface EnrollmentService {

    EnrollmentResponse create(CreateEnrollmentRequest createEnrollmentRequest);

    EnrollmentResponse getById(Long id);

    Enrollment getEntityById(Long id);

    List<EnrollmentResponse> getStudentEnrollmentsForTerm(Long studentId, String term);
}
