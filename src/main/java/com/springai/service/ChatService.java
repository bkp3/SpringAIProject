package com.springai.service;

import com.springai.entity.Tut;
import reactor.core.publisher.Flux;

public interface ChatService {
    public Tut chat(String query);
    String chatTemplate(String query);

    Flux<String> streamChat(String prompt);
}
