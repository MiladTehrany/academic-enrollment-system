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
 * Time: 1:07 PM
 */

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Table(name = "students")
public class Student extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 30)
    private String studentNumber;

    public Student(String fullName, String studentNumber) {
        this.fullName = fullName;
        this.studentNumber = studentNumber;
    }

    public void changeFullName(String newFullName) {
        this.fullName = newFullName;
    }
}
