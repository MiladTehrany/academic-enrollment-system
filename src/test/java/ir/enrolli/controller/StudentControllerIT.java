package ir.enrolli.controller;


import ir.enrolli.model.dto.StudentResponse;
import ir.enrolli.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 3:35 PM
 */

@WebMvcTest(StudentController.class)
public class StudentControllerIT {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    StudentService studentService;

    @Test
    void create_shouldReturn201_andBody() throws Exception {
        when(studentService.create(any()))
                .thenReturn(new StudentResponse(
                        1L, "Milad Tehrany", "S-100"
                ));

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "fullName": "Milad Tehrany",
                                    "studentNumber": "S-100"
                                }
                                """)
                )
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.fullName").value("Milad Tehrany"))
                .andExpect(jsonPath("$.studentNumber").value("S-100"));

    }

    @Test
    void getById_shouldReturn200() throws Exception {
        when(studentService.getById(1L))
                .thenReturn(new StudentResponse(
                        1L, "Milad Tehrany", "S-100"
                ));
    }

    @Test
    void list_shouldReturn200_andArray() throws Exception {
        when(studentService.getAll())
        .thenReturn(List.of(
                new StudentResponse(1L, "Milad Tehrany", "S-100"),
                new StudentResponse(2L, "Javad Azimi", "S-101")
        ));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));
    }
}
