package com.hrushant.edlink.repository;

import com.hrushant.edlink.entities.StudyMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudyMaterialRepository extends JpaRepository<StudyMaterial, Long> {

    List<StudyMaterial> findBySubjectId(Long subjectId);
}
