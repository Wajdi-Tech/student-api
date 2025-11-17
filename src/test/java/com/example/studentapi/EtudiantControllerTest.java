package com.example.studentapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EtudiantControllerTest {

    @Autowired MockMvc mvc;

    @Test
    void shouldCreateAndRetrieveStudent() throws Exception {
        String json = """
            {"nom":"Test","prenom":"User","email":"test@example.com","niveau":"M1"}
            """;

        mvc.perform(post("/etudiants").contentType("application/json").content(json))
           .andExpect(status().isCreated());

        mvc.perform(get("/etudiants"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0].nom").value("Test"));
    }
}
