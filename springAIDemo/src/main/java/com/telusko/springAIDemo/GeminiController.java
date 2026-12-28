package com.telusko.springAIDemo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gemini")
@CrossOrigin("*")
public class GeminiController {
	
//	private GoogleGenAiChatModel chatModel;
//	
//	public GeminiController(GoogleGenAiChatModel chatModel) {
//		this.chatModel = chatModel;
//	}
	
	private ChatClient chatClient;
	
	public GeminiController(GoogleGenAiChatModel chatModel) {
		this.chatClient = ChatClient.create(chatModel);
	}
	
	@GetMapping("/{message}")
	public ResponseEntity<String> getAnswer(@PathVariable String message) {
		String response = chatClient
				.prompt(message)
				.call()
				.content();
		
		return ResponseEntity.ok(response);
	}
}
