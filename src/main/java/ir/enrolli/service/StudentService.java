package ir.enrolli.service;

import ir.enrolli.model.dto.CreateStudentRequest;
import ir.enrolli.model.dto.StudentResponse;
import ir.enrolli.model.entity.Student;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 9:14 PM
 */
public interface StudentService {

    StudentResponse create(CreateStudentRequest request);
    StudentResponse getById(Long id);
    Student getEntityById(Long id);
    List<StudentResponse> getAll();
}
