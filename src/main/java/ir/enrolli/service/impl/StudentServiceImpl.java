package ir.enrolli.service.impl;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CreateStudentRequest;
import ir.enrolli.model.dto.StudentResponse;
import ir.enrolli.model.entity.Student;
import ir.enrolli.repository.StudentRepository;
import ir.enrolli.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 9:18 PM
 */

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional
    public StudentResponse create(CreateStudentRequest request) {
        if (studentRepository.existsByStudentNumber(request.studentNumber())) {
            throw new ConflictException("Student number already exist:" + request.studentNumber());
        }
        Student student = studentRepository.save(
                Student.builder().fullName(request.fullName()).studentNumber(request.studentNumber()).build()
        );
        return toResponse(student);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return toResponse(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Student getEntityById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: id= " + id));
    }

    @Override
    public List<StudentResponse> getAll() {
        return studentRepository.findAll()
                .stream()
                .map(StudentServiceImpl::toResponse)
                .toList();
    }


    private static StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFullName(),
                student.getStudentNumber());
    }
}
