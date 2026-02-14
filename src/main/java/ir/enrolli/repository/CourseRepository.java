package ir.enrolli.repository;

import ir.enrolli.model.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 7:34 PM
 */

public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByCourseCode(String code);

    boolean existsByCourseCode(String courseCode);
}
