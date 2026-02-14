package ir.enrolli.model.entity;


import ir.enrolli.model.enumeration.OfferingStatus;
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
@Table(
        name = "course_offerings",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_offering_course_prof_term",
                        columnNames = {"course_id", "professor_id", "term"}
                )
        }
)
public class CourseOffering extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "professor_id", nullable = false)
    private Professor professor;

    @Column(nullable = false, length = 30)
    private String term;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private OfferingStatus status = OfferingStatus.OPEN;

    public CourseOffering(Course course, Professor professor, String term, int capacity) {
        this.course = course;
        this.professor = professor;
        this.term = term;
        this.capacity = capacity;
        this.status = OfferingStatus.OPEN;
    }

    public void close() {
        this.status = OfferingStatus.CLOSED;
    }
}
