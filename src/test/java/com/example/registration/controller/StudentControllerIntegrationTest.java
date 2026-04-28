package com.example.registration.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void registersStudentAndReturnsDsaFields() throws Exception {
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Aarav Mehta",
                                  "dob": "2004-07-18",
                                  "gender": "MALE",
                                  "course": "B.Tech CSE",
                                  "email": "aarav@example.com",
                                  "favoriteDsaTopic": "GRAPHS",
                                  "problemsSolved": 48
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.favoriteDsaTopic").value("GRAPHS"))
                .andExpect(jsonPath("$.problemsSolved").value(48))
                .andExpect(jsonPath("$.email").value("aarav@example.com"));
    }

    @Test
    void returnsStudentListAndDsaDashboardSummary() throws Exception {
        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Ishita Nair",
                          "dob": "2005-02-09",
                          "gender": "FEMALE",
                          "course": "BCA",
                          "email": "ishita@example.com",
                          "favoriteDsaTopic": "TREES",
                          "problemsSolved": 63
                        }
                        """)).andExpect(status().isCreated());

        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Rohan Verma",
                          "dob": "2003-11-24",
                          "gender": "MALE",
                          "course": "B.Tech IT",
                          "email": "rohan@example.com",
                          "favoriteDsaTopic": "TREES",
                          "problemsSolved": 31
                        }
                        """)).andExpect(status().isCreated());

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Rohan Verma"))
                .andExpect(jsonPath("$[1].name").value("Ishita Nair"));

        mockMvc.perform(get("/api/students/dsa-dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudents").value(2))
                .andExpect(jsonPath("$.totalProblemsSolved").value(94))
                .andExpect(jsonPath("$.averageProblemsSolved").value(47.0))
                .andExpect(jsonPath("$.mostPopularTopic").value("TREES"))
                .andExpect(jsonPath("$.topProblemSolvers[0].name").value("Ishita Nair"))
                .andExpect(jsonPath("$.topicDistribution.TREES").value(2));
    }
}
