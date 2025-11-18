package com.hrushant.edlink.service;

import com.hrushant.edlink.dto.AdminDashboardResponse;
import com.hrushant.edlink.entities.User;
import com.hrushant.edlink.repository.StudyMaterialRepository;
import com.hrushant.edlink.repository.SubjectRepository;
import com.hrushant.edlink.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private StudyMaterialRepository materialRepository;

    public List<User> getPendingTeachers() {
        return userRepository.findByStatus("PENDING");
    }

    public String approveTeacher(Long id) {
        User teacher = userRepository.findById(id).orElse(null);

        if (teacher == null) {
            return "Teacher not found!";
        }

        if (!teacher.getRole().equals("TEACHER")) {
            return "User is not a teacher!";
        }

        teacher.setStatus("APPROVED");
        userRepository.save(teacher);

        return "Teacher approved successfully!";
    }

    public String rejectTeacher(Long id) {
        User teacher = userRepository.findById(id).orElse(null);

        if (teacher == null) {
            return "Teacher not found!";
        }

        if (!teacher.getRole().equals("TEACHER")) {
            return "User is not a teacher!";
        }

        teacher.setStatus("REJECTED");
        userRepository.save(teacher);

        return "Teacher rejected successfully!";
    }

    public AdminDashboardResponse getDashboardStats() {

        AdminDashboardResponse response = new AdminDashboardResponse();

        response.setTotalTeachers(userRepository.countByRole("TEACHER"));
        response.setTotalStudents(userRepository.countByRole("STUDENT"));
        response.setTotalSubjects(subjectRepository.count());
        response.setTotalMaterials(materialRepository.count());
        response.setPendingTeachers(userRepository.countByRoleAndStatus("TEACHER", "PENDING"));

        return response;
    }

}