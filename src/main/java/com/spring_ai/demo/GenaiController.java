package com.spring_ai.demo;


import org.springframework.ai.image.ImageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping
@AllArgsConstructor
public class GenaiController {

    private final ChatService chatService;
    private final ImageService imageService;

    @GetMapping("/chat")
    public String getResponse(@RequestParam String prompt){
        return chatService.getResponse(prompt);
    }

    @GetMapping("/image")
    public void getImageResponse(HttpServletResponse response ,@RequestParam String prompt) throws Exception{
        ImageResponse imageResponse =imageService.genratImageResponse(prompt);

        String imageUrl = imageResponse.getResult().getOutput().getUrl();

        response.sendRedirect(imageUrl);
    }


    
}
