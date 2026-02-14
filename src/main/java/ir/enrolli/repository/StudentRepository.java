package ir.enrolli.repository;

import ir.enrolli.model.dto.StudentResponse;
import ir.enrolli.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 8:35 PM
 */

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNumber(String studentNumber);

    boolean existsByStudentNumber(String studentNumber);
}
