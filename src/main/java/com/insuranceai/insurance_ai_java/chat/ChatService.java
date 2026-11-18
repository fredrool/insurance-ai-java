package com.insuranceai.insurance_ai_java.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	static final String SYSTEM_PROMPT =
			"You are an insurance support assistant. Answer questions about insurance clearly and concisely. Do not invent policy or claim details.";

	private final ChatClient chatClient;

	public ChatService(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.defaultSystem(SYSTEM_PROMPT).build();
	}

	public String chat(String message) {
		return chatClient.prompt().user(message).call().content();
	}

}