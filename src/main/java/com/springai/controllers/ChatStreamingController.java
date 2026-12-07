package com.springai.controllers;


import com.springai.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping
public class ChatStreamingController {

    private ChatService chatService;

    public ChatStreamingController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> streamChat(@RequestParam("q") String prompt) {
        Flux<String> chatStream = chatService.streamChat(prompt);
        return ResponseEntity.ok(chatStream);
    }

}
