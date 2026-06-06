package com.SpringAIDemo.SpringAIDemo;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.web.bind.annotation.*;

@RestController
public class ImageGenController {
    private ChatClient chatClient;

    private OpenAiImageModel openAiImageModel;

    public ImageGenController(OpenAiChatModel chatModel, OpenAiImageModel openAiImageModel) {
        this.chatClient = ChatClient.create(chatModel);
        this.openAiImageModel = openAiImageModel;
    }

    @PostMapping(value = "image",produces = "text/html")
    public String generateImage(@RequestParam String query){
        //Step 1 : ImagePrompt
        ImagePrompt imagePrompt = new ImagePrompt(query, OpenAiImageOptions.builder()
                .height(1024)
                .width(1024)
                .N(1)
                .build());

        // Step 2; Call
        ImageResponse imageResponse = openAiImageModel.call(imagePrompt);

        //Step3: reterieve the image
        String base64 = imageResponse.getResult().getOutput().getB64Json();

        return "<img src='data:image/png;base64," + base64 + "' />";
    }
}
