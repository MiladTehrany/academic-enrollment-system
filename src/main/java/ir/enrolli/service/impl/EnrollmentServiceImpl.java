package ir.enrolli.service.impl;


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
import ir.enrolli.service.CourseOfferingService;
import ir.enrolli.service.EnrollmentService;
import ir.enrolli.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 12:55 AM
 */
@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseOfferingService courseOfferingService;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository, StudentService studentService, CourseOfferingService offeringService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseOfferingService = offeringService;
    }

    @Override
    @Transactional
    public EnrollmentResponse create(CreateEnrollmentRequest request) {
        Student student = studentService.getEntityById(request.studentId());
        CourseOffering offering = courseOfferingService.getEntityById(request.courseOfferingId());

        if (offering.getStatus() != OfferingStatus.OPEN) {
            throw new ConflictException("Offering is not open: id=" + offering.getId());
        }
        boolean duplicate = enrollmentRepository.existsByStudentIdAndCourseOfferingId(
                student.getId(), offering.getId()
        );

        if (duplicate) {
            throw new ConflictException("Student already enrolled: studentId=" + student.getId() + ", OfferingId=" + offering.getId());
        }

        long enrolledCount = enrollmentRepository.countByCourseOfferingIdAndEnrollmentStatus(offering.getId(), EnrollmentStatus.ENROLLED);
        if (enrolledCount >= offering.getCapacity()) {
            throw new ConflictException("Offering capacity is full: offeringId=" + offering.getId());
        }
        Enrollment enrollment = new Enrollment(student, offering, EnrollmentStatus.ENROLLED);
        Enrollment save = enrollmentRepository.save(enrollment);
        return toResponse(save);
    }

    @Override
    @Transactional(readOnly = true)
    public EnrollmentResponse getById(Long id) {
        return toResponse(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Enrollment getEntityById(Long id) {
        return enrollmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Enrollment with id=" + id + " not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getStudentEnrollmentsForTerm(Long studentId, String term) {
        studentService.getEntityById(studentId);
        return enrollmentRepository.findStudentEnrollmentsForTermWithDetails(
                        studentId, term, EnrollmentStatus.ENROLLED
                ).stream()
                .map(EnrollmentServiceImpl::toResponse)
                .toList();
    }

    private static EnrollmentResponse toResponse(Enrollment enrollment) {
        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getStudent().getId(),
                enrollment.getCourseOffering().getId(),
                enrollment.getEnrollmentStatus(),
                enrollment.getCreatedAt()
        );
    }
}
