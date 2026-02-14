package ir.enrolli.model.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 1:08 PM
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Entity
@Table(name = "professors")
public class Professor extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 30)
    private String professorCode;

    public Professor(String fullName, String professorCode) {
        this.fullName = fullName;
        this.professorCode = professorCode;
    }

    private void checkFullName(String newFullName) {
        this.fullName = newFullName;
    }
}
