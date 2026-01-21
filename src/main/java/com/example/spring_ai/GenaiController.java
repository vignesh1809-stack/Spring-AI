package com.example.spring_ai;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class GenaiController {

    private final ChatService chatService;

    @GetMapping("/chat")
    public String getResponse(@RequestParam String prompt){
        return chatService.getResponse(prompt);
    }

    


    
}
