package ir.enrolli.repository;

import ir.enrolli.model.entity.CourseOffering;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 8:38 PM
 */
public interface CourseOfferingRepository extends JpaRepository<CourseOffering, Long> {

    boolean existsByCourseIdAndProfessorIdAndTerm(Long courseId, Long professorId, String term);

    Optional<CourseOffering> findByCourseIdAndProfessorIdAndTerm(Long courseId, Long professorId, String term);

    List<CourseOffering> findAllByTerm(String term);

    List<CourseOffering> findAllByCourseIdAndTerm(Long courseId, String term);
}
