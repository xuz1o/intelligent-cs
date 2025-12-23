package com.learn.mineai.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    @GetMapping(value = "/chat", produces = "text/event-stream")
    public Flux<String> chat(@RequestParam String prompt, @RequestParam(defaultValue = "default") String conversationId) {
        return chatClient.prompt().user(prompt)
                .advisors(memoryAdvisor -> memoryAdvisor.param(MessageWindowChatMemory.CONVERSATION_ID, conversationId))
                .stream().content();
    }


}
