package ir.enrolli.repository;

import ir.enrolli.model.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 8:37 PM
 */
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    Optional<Professor> findByProfessorCode(String professorCode);

    boolean existsByProfessorCode(String professorCode);
}
