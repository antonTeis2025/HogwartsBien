package com.example.hogwarts_bien.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class EnrollmentId implements Serializable {
    private static final long serialVersionUID = 8119587166867490096L;
    @Column(name = "person_enrollment", nullable = false)
    private Integer personEnrollment;

    @Column(name = "course_enrollment", nullable = false)
    private Integer courseEnrollment;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EnrollmentId entity = (EnrollmentId) o;
        return Objects.equals(this.personEnrollment, entity.personEnrollment) &&
                Objects.equals(this.courseEnrollment, entity.courseEnrollment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personEnrollment, courseEnrollment);
    }

}