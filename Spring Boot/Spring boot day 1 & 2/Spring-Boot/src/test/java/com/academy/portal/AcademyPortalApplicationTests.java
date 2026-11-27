package com.academy.portal;

import com.academy.portal.controller.GreetingController;
import com.academy.portal.controller.TraineeApiController;
import com.academy.portal.ioc.ExamCandidate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class AcademyPortalApplicationTests {

    @Autowired
    private ExamCandidate examCandidate;

    @Autowired
    private GreetingController greetingController;

    @Autowired
    private TraineeApiController traineeApiController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUpMockMvc() {
        this.mockMvc = MockMvcBuilders
                .standaloneSetup(greetingController, traineeApiController)
                .build();
    }

    @Test
    void examCandidateUsesFountainPenBean() {
        assertThat(examCandidate.takeExam()).contains("Fountain Pen");
    }

    @Test
    void helloEndpointReturnsServiceMessage() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Academy Portal IoC service is up and running"));
    }

    @Test
    void traineeCrudLifecycleWorks() throws Exception {
        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].rno").value(101))
                .andExpect(jsonPath("$[0].name").value("Ananya Sharma"));

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"rno\":104,\"name\":\"Rohan Verma\",\"tech\":\"Kubernetes\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/students/104"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rohan Verma"));

        mockMvc.perform(put("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"rno\":104,\"name\":\"Rohan Verma\",\"tech\":\"Spring Cloud\"}"))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/students/104"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/students/104"))
                .andExpect(status().isNotFound());
    }
}
