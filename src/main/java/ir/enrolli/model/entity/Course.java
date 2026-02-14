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
@Table(name = "courses")
public class Course extends BaseEntity {

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, unique = true, length = 30)
    private String courseCode;

    @Column(nullable = false)
    private int credits;

    public Course(String title, String courseCode, int credits) {
        this.title = title;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    private void changeTitle(String newTitle) {
        this.title = newTitle;
    }
}
