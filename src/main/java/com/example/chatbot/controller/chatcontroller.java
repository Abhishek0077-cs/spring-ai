package com.example.chatbot.controller;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class chatcontroller {

    private ChatClient chatClient;
    public chatcontroller(ChatClient.Builder builder){
        chatClient=builder.build();
    }



    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q") String query)
    {
       String responseClient=this.chatClient.prompt(query).call().content();

     return ResponseEntity.ok(responseClient);
    }
}
