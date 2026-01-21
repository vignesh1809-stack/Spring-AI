package com.example.spring_ai;


import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final OpenAiChatModel chatModel;


    public String getResponse(String prompt){
        return chatModel.call(prompt);

    }
    
}
