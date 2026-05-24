package ru.omstu.lab3;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class DataExtractorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testJsonRequest() throws Exception {

        String requestBody = """
        {
          "type": "json",
          "data": "{ \\"user\\": { \\"name\\": \\"Alex\\" } }",
          "path": "user/name"
        }
        """;

        mockMvc.perform(post("/api/data/extract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.value").value("Alex"));
    }
}
