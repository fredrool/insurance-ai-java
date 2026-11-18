package com.insuranceai.insurance_ai_java.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.insuranceai.insurance_ai_java.claim.ClaimTools;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.core.Ordered;

@Service
public class AutonomousAgentService {

	static final String SYSTEM_PROMPT = """
			You are an insurance support assistant.

			Use the available tools whenever factual information
			about an insurance claim is required.

			Never invent claim information.
			If information cannot be retrieved, say so clearly.
			Answer concisely in plain language.""";

	private final ChatClient chatClient;

	public AutonomousAgentService(ChatClient.Builder chatClientBuilder, ClaimTools claimTools) {
		this.chatClient = chatClientBuilder.defaultSystem(SYSTEM_PROMPT)
				.defaultTools(claimTools)
				.defaultAdvisors(
					new SimpleLoggerAdvisor(
						request -> "LLM REQUEST: "
							+ request.prompt().getInstructions(),
						response -> "LLM RESPONSE: "
							+ response,
						Ordered.HIGHEST_PRECEDENCE + 400
					)
				)
				.build();
	}

	public String ask(String message) {
		return chatClient.prompt().user(message).call().content();
	}

}