package com.spring_ai.demo;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ChatService {

    private final ChatModel chatModel;



    public String getResponse(String prompt){
        return chatModel.call(prompt);
    }

   public String  getResponseOptional(String prompt){
    ChatResponse response = chatModel.call(
        new Prompt(
            prompt,
            OpenAiChatOptions.builder()
                .model("gpt-4o")
                .temperature(0.4)
                .build()  
            )
        );
        return response.getResult().getOutput().getText();
    }


    
}
