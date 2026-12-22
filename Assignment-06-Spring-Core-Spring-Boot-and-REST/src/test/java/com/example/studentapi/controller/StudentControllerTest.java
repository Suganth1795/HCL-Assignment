package com.example.studentapi.controller;

import com.example.studentapi.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void crudLifecycleWorks() throws Exception {
        String createBody = """
            {
              "name": "Arjun Kumar",
              "email": "arjun@college.edu",
              "department": "CSE",
              "semester": 6,
              "gpa": 8.75
            }
            """;

        // POST -> 201
        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(createBody))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("Arjun Kumar"))
            .andExpect(jsonPath("$.department").value("CSE"));

        Long id = repository.findAll().get(0).getId();

        // GET all -> 200
        mockMvc.perform(get("/api/students"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(1)));

        // GET by ID -> 200
        mockMvc.perform(get("/api/students/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value("arjun@college.edu"));

        // PUT -> 200
        String putBody = """
            {
              "name": "Arjun Kumar R",
              "email": "arjun@college.edu",
              "department": "IT",
              "semester": 7,
              "gpa": 8.90
            }
            """;
        mockMvc.perform(put("/api/students/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(putBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.department").value("IT"))
            .andExpect(jsonPath("$.semester").value(7));

        // PATCH -> 200
        String patchBody = """
            {
              "gpa": 9.15
            }
            """;
        mockMvc.perform(patch("/api/students/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(patchBody))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.gpa").value(9.15))
            .andExpect(jsonPath("$.name").value("Arjun Kumar R"));

        // DELETE -> 204
        mockMvc.perform(delete("/api/students/{id}", id))
            .andExpect(status().isNoContent());

        // GET deleted -> 404
        mockMvc.perform(get("/api/students/{id}", id))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void validationReturnsBadRequest() throws Exception {
        String invalidBody = """
            {
              "name": "",
              "email": "not-an-email",
              "department": "CSE",
              "semester": 12,
              "gpa": 11.5
            }
            """;

        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidBody))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.name").exists())
            .andExpect(jsonPath("$.fieldErrors.email").exists())
            .andExpect(jsonPath("$.fieldErrors.semester").exists())
            .andExpect(jsonPath("$.fieldErrors.gpa").exists());
    }

    @Test
    void openApiDocsAreAvailable() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.paths['/api/students']").exists())
            .andExpect(jsonPath("$.info.title", containsString("Student Records API")));
    }
}
