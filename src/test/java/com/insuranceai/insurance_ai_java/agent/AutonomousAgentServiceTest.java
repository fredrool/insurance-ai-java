package com.insuranceai.insurance_ai_java.agent;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.chat.client.ChatClient;

import com.insuranceai.insurance_ai_java.claim.ClaimTools;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AutonomousAgentServiceTest {

	@Mock
	private ChatClient.Builder chatClientBuilder;

	@Mock
	private ChatClient chatClient;

	@Mock
	private ChatClient.ChatClientRequestSpec requestSpec;

	@Mock
	private ChatClient.CallResponseSpec callResponseSpec;

	@Mock
	private ClaimTools claimTools;

	private AutonomousAgentService autonomousAgentService;

	@BeforeEach
	void setUp() {
		given(chatClientBuilder.defaultSystem(AutonomousAgentService.SYSTEM_PROMPT)).willReturn(chatClientBuilder);
		given(chatClientBuilder.defaultTools(same(claimTools))).willReturn(chatClientBuilder);
		given(chatClientBuilder.build()).willReturn(chatClient);
		autonomousAgentService = new AutonomousAgentService(chatClientBuilder, claimTools);
	}

	@Test
	void askRegistersClaimToolsAndReturnsModelContent() {
		given(chatClient.prompt()).willReturn(requestSpec);
		given(requestSpec.user("What is the status of claim CLM-001?")).willReturn(requestSpec);
		given(requestSpec.call()).willReturn(callResponseSpec);
		given(callResponseSpec.content()).willReturn("Claim CLM-001 is under review for water damage.");

		String answer = autonomousAgentService.ask("What is the status of claim CLM-001?");

		assertThat(answer).isEqualTo("Claim CLM-001 is under review for water damage.");
		verify(chatClientBuilder).defaultTools(same(claimTools));
		verify(requestSpec).user(eq("What is the status of claim CLM-001?"));
	}

}