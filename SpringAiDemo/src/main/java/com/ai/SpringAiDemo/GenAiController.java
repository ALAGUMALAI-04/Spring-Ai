package com.ai.SpringAiDemo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


@RestController
public class GenAiController {

    private final ChatService chatService;
    private final ImageServices imageServices;

    public GenAiController(ChatService chatService, ImageServices imageServices){
        this.chatService = chatService;
        this.imageServices = imageServices;
    }

    @GetMapping("/ask-ai")
    public String getReponse(@RequestParam String prompt){
        return chatService.getResponse(prompt);
    }
    @GetMapping("/ask-ai-options")
    public String getResponseOptions(@RequestParam String prompt){
        return chatService.getResponseOptions(prompt);
    }
    @GetMapping("/generate-image")
    public ResponseEntity<byte[]> generateImage(@RequestParam String prompt) {
        byte[] imageBytes = imageServices.generateImage(prompt);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageBytes);
    }

}