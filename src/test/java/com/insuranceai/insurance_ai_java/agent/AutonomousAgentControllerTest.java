package com.insuranceai.insurance_ai_java.agent;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AutonomousAgentController.class)
class AutonomousAgentControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private AutonomousAgentService autonomousAgentService;

	@Test
	void postAskReturnsAgentResponse() throws Exception {
		given(autonomousAgentService.ask("What is the status of claim CLM-001?"))
				.willReturn("CLM-001 is under review (water damage).");

		mockMvc.perform(post("/agents/autonomous/ask")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"message":"What is the status of claim CLM-001?"}
						"""))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.response").value("CLM-001 is under review (water damage)."));
	}

	@Test
	void postAskRejectsBlankMessage() throws Exception {
		mockMvc.perform(post("/agents/autonomous/ask")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"message":"  "}
						"""))
				.andExpect(status().isBadRequest());
	}

}