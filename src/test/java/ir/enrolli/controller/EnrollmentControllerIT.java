package ir.enrolli.controller;


import ir.enrolli.model.dto.EnrollmentResponse;
import ir.enrolli.model.enumeration.EnrollmentStatus;
import ir.enrolli.service.EnrollmentService;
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
 * Time: 12:27 PM
 */

@WebMvcTest(controllers = EnrollmentController.class)
public class EnrollmentControllerIT {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    EnrollmentService enrollmentService;

    @Test
    void enroll_shouldReturn201_andResponseBody() throws Exception {
        when(enrollmentService.create(any()))
                .thenReturn(new EnrollmentResponse(
                        100L, 1L, 10L, EnrollmentStatus.ENROLLED, Instant.parse("2026-02-13T00:00:00.000Z")
                ));

        mockMvc.perform(post("/api/enrollments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId":1,"courseOfferingId":10}
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.courseOfferingId").value(10))
                .andExpect(jsonPath("$.status").value("ENROLLED"))
                .andExpect(jsonPath("$.createAt").value("2026-02-13T00:00:00Z"));
    }

    @Test
    void enroll_shouldReturn400_whenBodyInvalid() throws Exception {
        mockMvc.perform(post("/api/enrollments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"studentId":null,"courseOfferingId":null}
                                """))
                .andExpect(status().isBadRequest());
    }


    @Test
    void getStudentEnrollmentsForTerm_shouldReturn200_andList() throws Exception {
        when(enrollmentService.getStudentEnrollmentsForTerm(1L, "2026-Spring"))
                .thenReturn(List.of(
                        new EnrollmentResponse(100L, 1L, 10L, EnrollmentStatus.ENROLLED, Instant.parse("2026-02-13T00:00:00.000Z")),
                        new EnrollmentResponse(101L, 1L, 11L, EnrollmentStatus.ENROLLED, Instant.parse("2026-02-13T00:10:00.000Z"))
                ));

        mockMvc.perform(get("/api/enrollments")
                        .param("studentId", "1")
                        .param("term", "2026-Spring"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(100))
                .andExpect(jsonPath("$[1].id").value(101));
    }

    @Test
    void getStudentEnrollmentsForTerm_shouldReturn400_whenMissingParams() throws Exception {
        mockMvc.perform(get("/api/enrollments")
                        .param("studentId", "1"))
                .andExpect(status().isBadRequest());
    }
}
