package ir.enrolli.controller;


import ir.enrolli.model.dto.CourseOfferingResponse;
import ir.enrolli.model.dto.CreateCourseOfferingRequest;
import ir.enrolli.model.enumeration.OfferingStatus;
import ir.enrolli.service.CourseOfferingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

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
 * Time: 7:03 PM
 */

@WebMvcTest(controllers = CourseOfferingController.class)
public class CourseOfferingControllerIT {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CourseOfferingService courseOfferingService;

    @Test
    void create_shouldReturn201_andBody() throws Exception {
        when(courseOfferingService.create(any(CreateCourseOfferingRequest.class)))
                .thenReturn(new CourseOfferingResponse(
                        10L,
                        1L,
                        "Java",
                        "C-100",
                        2L,
                        "Dr X",
                        "P-100",
                        "2026-Spring",
                        30,
                        OfferingStatus.OPEN
                ));

        mockMvc.perform(post("/api/offering")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "professorId": 2,
                                    "term": "2026-Spring",
                                    "capacity": 30
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))

                .andExpect(jsonPath("$.id").value(10L))

                .andExpect(jsonPath("$.professorId").value(2L))
                .andExpect(jsonPath("$.professorFullName").value("Dr X"))
                .andExpect(jsonPath("$.professorCode").value("P-100"))

                .andExpect(jsonPath("$.courseId").value(1L))
                .andExpect(jsonPath("$.courseTitle").value("Java"))
                .andExpect(jsonPath("$.courseCode").value("C-100"))

                .andExpect(jsonPath("$.term").value("2026-Spring"))
                .andExpect(jsonPath("$.capacity").value(30))
                .andExpect(jsonPath("$.status").value("OPEN"));

    }

    @Test
    void getById_shouldReturn200_andBody() throws Exception {
        when(courseOfferingService.getById(10L))
                .thenReturn(new CourseOfferingResponse(
                        10L,
                        1L,
                        "Java",
                        "C-100", 2L,
                        "Dr X",
                        "P-100",
                        "2026-Spring",
                        30,
                        OfferingStatus.OPEN
                ));

        mockMvc.perform(get("/api/offering/10"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(10L))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }

    @Test
    void getAllByTerm_shouldReturn200_andList() throws Exception {
        when(courseOfferingService.getAllByTerm("2026-Spring"))
                .thenReturn(List.of(
                        new CourseOfferingResponse(
                                10L, 1L, "Java", "C-100",
                                2L, "Dr X", "P-100",
                                "2026-Spring", 30, OfferingStatus.OPEN
                        ),
                        new CourseOfferingResponse(
                                11L, 2L, "Spring", "C-200",
                                3L, "Dr Y", "P-200",
                                "2026-Spring", 25, OfferingStatus.CLOSED
                        )
                ));

        mockMvc.perform(get("/api/offering")
                        .queryParam("term", "2026-Spring"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$",  hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(10L))
                .andExpect(jsonPath("$[0].status").value("OPEN"))
                .andExpect(jsonPath("$[1].id").value(11L))
                .andExpect(jsonPath("$[1].status").value("CLOSED"));

    }
}
