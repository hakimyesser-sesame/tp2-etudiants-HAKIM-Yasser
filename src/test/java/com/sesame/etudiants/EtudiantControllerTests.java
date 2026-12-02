package com.sesame.etudiants;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class EtudiantControllerTests {

	@Test
	void huitTestsDuTp(@Autowired WebApplicationContext context) throws Exception {
		MockMvc mvc = MockMvcBuilders.webAppContextSetup(context).build();

		mvc.perform(get("/api/etudiants")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(3));
		mvc.perform(get("/api/etudiants?filiere=Informatique")).andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2));
		mvc.perform(get("/api/etudiants?filiere=Droit")).andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(0));
		mvc.perform(get("/api/etudiants/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
		mvc.perform(get("/api/etudiants/99")).andExpect(status().isNotFound());
		mvc.perform(post("/api/etudiants").contentType(MediaType.APPLICATION_JSON)
				.content("{\"nom\":\"Salma\",\"email\":\"salma@sesame.tn\",\"filiere\":\"Gestion\"}"))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(4));
		mvc.perform(post("/api/etudiants").contentType(MediaType.APPLICATION_JSON)
				.content("{\"nom\":\"\",\"email\":\"x@sesame.tn\",\"filiere\":\"Gestion\"}"))
				.andExpect(status().isBadRequest());
		mvc.perform(delete("/api/etudiants/4")).andExpect(status().isNoContent());
	}
}
