package ir.enrolli.model.entity;


import ir.enrolli.model.enumeration.EnrollmentStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 1:08 PM
 */

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "enrollments",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_enrollment_student_offering",
                        columnNames = {"student_id", "offering_id"})
        }
)
public class Enrollment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "offering_id", nullable = false)
    private CourseOffering courseOffering;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private EnrollmentStatus enrollmentStatus = EnrollmentStatus.ENROLLED;

    public Enrollment(Student student, CourseOffering courseOffering, EnrollmentStatus enrollmentStatus) {
        this.student = student;
        this.courseOffering = courseOffering;
        this.enrollmentStatus = enrollmentStatus;
    }

    public void drop() {
        this.enrollmentStatus = EnrollmentStatus.DROPPED;
    }
}
