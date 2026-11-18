package com.insuranceai.insurance_ai_java.chat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.chat.client.ChatClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {

	@Mock
	private ChatClient.Builder chatClientBuilder;

	@Mock
	private ChatClient chatClient;

	@Mock
	private ChatClient.ChatClientRequestSpec requestSpec;

	@Mock
	private ChatClient.CallResponseSpec callResponseSpec;

	private ChatService chatService;

	@BeforeEach
	void setUp() {
		given(chatClientBuilder.defaultSystem(ChatService.SYSTEM_PROMPT)).willReturn(chatClientBuilder);
		given(chatClientBuilder.build()).willReturn(chatClient);
		chatService = new ChatService(chatClientBuilder);
	}

	@Test
	void chatSendsUserMessageAndReturnsModelContent() {
		given(chatClient.prompt()).willReturn(requestSpec);
		given(requestSpec.user("What is a deductible?")).willReturn(requestSpec);
		given(requestSpec.call()).willReturn(callResponseSpec);
		given(callResponseSpec.content()).willReturn("A deductible is the amount you pay before coverage applies.");

		String answer = chatService.chat("What is a deductible?");

		assertThat(answer).isEqualTo("A deductible is the amount you pay before coverage applies.");
		verify(chatClientBuilder).defaultSystem(ChatService.SYSTEM_PROMPT);
		verify(requestSpec).user(eq("What is a deductible?"));
	}

}