package ir.enrolli.controller;


import ir.enrolli.model.dto.CourseResponse;
import ir.enrolli.model.dto.EnrollmentResponse;
import ir.enrolli.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 5:24 PM
 */

@WebMvcTest(controllers = CourseController.class)
public class CourseControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CourseService courseService;

    @Test
    void create_shouldReturn201_andBody() throws Exception {
        when(courseService.create(any()))
                .thenReturn(new CourseResponse(1L, "Java", "C-100", 3));

        mockMvc.perform(post("/api/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Java",
                                    "courseCode": "C-100",
                                    "credits": 3
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java"))
                .andExpect(jsonPath("$.courseCode").value("C-100"))
                .andExpect(jsonPath("$.credits").value(3));
    }

    @Test
    void getById_shouldReturn200_andBody() throws Exception {
        when(courseService.getById(1L))
                .thenReturn(new CourseResponse(1L, "Java", "C-100", 3));

        mockMvc.perform(get("/api/courses/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java"))
                .andExpect(jsonPath("$.courseCode").value("C-100"))
                .andExpect(jsonPath("$.credits").value(3));
    }

    @Test
    void getAll_shouldReturn200_andArray() throws Exception {
        when(courseService.getAll())
                .thenReturn(List.of(
                        new CourseResponse(1L, "Java", "C-100", 3),
                        new CourseResponse(2L, "Database", "C-200", 3)
                ));
        mockMvc.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Java"))
                .andExpect(jsonPath("$[0].courseCode").value("C-100"));
    }
}
