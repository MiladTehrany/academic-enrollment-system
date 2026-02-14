package ir.enrolli.service.impl;


import ir.enrolli.exception.ConflictException;
import ir.enrolli.exception.ResourceNotFoundException;
import ir.enrolli.model.dto.CourseOfferingResponse;
import ir.enrolli.model.dto.CreateCourseOfferingRequest;
import ir.enrolli.model.entity.Course;
import ir.enrolli.model.entity.CourseOffering;
import ir.enrolli.model.entity.Professor;
import ir.enrolli.repository.CourseOfferingRepository;
import ir.enrolli.service.CourseOfferingService;
import ir.enrolli.service.CourseService;
import ir.enrolli.service.ProfessorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Create by: Milad Tehrany
 * Date: 2/12/2026
 * Time: 9:30 PM
 */

@Service
public class CourseOfferingServiceImpl implements CourseOfferingService {

    private final CourseOfferingRepository courseOfferingRepository;
    private final CourseService courseService;
    private final ProfessorService professorService;

    public CourseOfferingServiceImpl(CourseOfferingRepository courseOfferingRepository, CourseService courseService, ProfessorService professorService) {
        this.courseOfferingRepository = courseOfferingRepository;
        this.courseService = courseService;
        this.professorService = professorService;
    }

    @Override
    @Transactional
    public CourseOfferingResponse create(CreateCourseOfferingRequest request) {
        Course course = courseService.getEntityById(request.id());
        Professor professor = professorService.getEntityById(request.professorId());

        if (courseOfferingRepository.existsByCourseIdAndProfessorIdAndTerm(request.id(), request.professorId(), request.term())) {
            throw new ConflictException(
                    "Course with id=" + request.id() +
                            ", professorId=" + request.professorId() +
                            ", term=" + request.term() +
                            " already exists");
        }
        CourseOffering courseOffering = new CourseOffering(course, professor, request.term(), request.capacity());
        CourseOffering save = courseOfferingRepository.save(courseOffering);
        return toResponse(save);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseOfferingResponse getById(Long id) {
        return toResponse(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseOffering getEntityById(Long id) {
        return courseOfferingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CourseOffering with id=" + id + " not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseOfferingResponse> getAllByTerm(String term) {
        return courseOfferingRepository.findAllByTerm(term)
                .stream()
                .map(CourseOfferingServiceImpl::toResponse)
                .toList();
    }

    private static CourseOfferingResponse toResponse(CourseOffering courseOffering) {
        return new CourseOfferingResponse(
                courseOffering.getId(),
                courseOffering.getCourse().getId(),
                courseOffering.getCourse().getTitle(),
                courseOffering.getCourse().getCourseCode(),
                courseOffering.getProfessor().getId(),
                courseOffering.getProfessor().getFullName(),
                courseOffering.getProfessor().getProfessorCode(),
                courseOffering.getTerm(),
                courseOffering.getCapacity(),
                courseOffering.getStatus()
        );
    }

}
