package ir.enrolli.repository;

import ir.enrolli.model.entity.Enrollment;
import ir.enrolli.model.enumeration.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 8:43 PM
 */
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndCourseOfferingId(Long studentId, Long courseOfferingId);

    List<Enrollment> findAllByStudentIdAndCourseOfferingTermAndEnrollmentStatus(Long studentId, String term, EnrollmentStatus status);

    long countByCourseOfferingIdAndEnrollmentStatus(Long courseOfferingId, EnrollmentStatus status);

    @Query("""
        select e
        from Enrollment e
        join fetch e.courseOffering o
        join fetch o.course
        join fetch o.professor
        where e.student.id = :studentId
          and o.term = :term
          and e.enrollmentStatus = :status
    """)
    List<Enrollment> findStudentEnrollmentsForTermWithDetails(Long studentId, String term, EnrollmentStatus status);
}
