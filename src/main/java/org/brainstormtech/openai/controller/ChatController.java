package org.brainstormtech.openai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class ChatController {

  private final ChatClient chatClient;

  public ChatController(ChatClient.Builder chatClientBuilder) {
    chatClient = chatClientBuilder.build();
  }

  @GetMapping("/chat")
  public ResponseEntity<String> chat(@RequestParam("message") String message) {
    String content = chatClient
      .prompt(message)
      .call()
      .content();
    return ResponseEntity.status(200).body(content);
  }

}
