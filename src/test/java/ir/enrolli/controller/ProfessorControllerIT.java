package ir.enrolli.controller;


import ir.enrolli.model.dto.CreateProfessorRequest;
import ir.enrolli.model.dto.ProfessorResponse;
import ir.enrolli.service.ProfessorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 4:38 PM
 */

@WebMvcTest(ProfessorController.class)
public class ProfessorControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProfessorService professorService;


    @Test
    void create_shouldReturn201_andBody() throws Exception {
        when(professorService.create(any(CreateProfessorRequest.class)))
                .thenReturn(new ProfessorResponse(1L, "Dr X", "P-100"));

        mockMvc.perform(post("/api/professors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "fullName":"Dr X",
                                    "professorCode":"P-100"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.fullName").value("Dr X"))
                .andExpect(jsonPath("$.professorCode").value("P-100"));

    }

    @Test
    void create_shouldReturn200_andBody() throws Exception {
        when(professorService.getById(1L))
                .thenReturn(new ProfessorResponse(1L, "Dr X", "P-100"));

        mockMvc.perform(get("/api/professors/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.fullName").value("Dr X"))
                .andExpect(jsonPath("$.professorCode").value("P-100"));
    }

    @Test
    void getAll_shouldReturn200_andList() throws Exception {
        when(professorService.getAll())
                .thenReturn(List.of(
                        new ProfessorResponse(1L, "Dr X", "P-100"),
                        new ProfessorResponse(2L, "Dr Y", "P-101")
                ));
        mockMvc.perform(get("/api/professors"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[1].id").value(2L));
    }
}
