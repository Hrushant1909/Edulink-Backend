package com.hrushant.edlink.repository;

import com.hrushant.edlink.entities.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentId(Long studentId);

    boolean existsByStudentIdAndSubjectId(Long studentId, Long subjectId);
}
