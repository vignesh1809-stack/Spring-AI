package com.spring_ai.demo;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ImageService {

    private final OpenAiImageModel openAiImageModel;


    public ImageResponse genratImageResponse(String Prompt){
        ImageResponse imageResponse = openAiImageModel.call(
            new ImagePrompt(Prompt)
        );
        return imageResponse;
    }

    
}
