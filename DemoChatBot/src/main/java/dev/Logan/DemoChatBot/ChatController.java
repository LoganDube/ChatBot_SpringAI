package dev.Logan.DemoChatBot;

import java.io.File;
import java.io.IOException;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    // building the chat client with the specified llm
    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/chat")
    public String chat(@RequestParam String message, @RequestParam(required = false) MultipartFile file) throws IOException {
        String fileContent = "";
        if (file != null && !file.isEmpty()) {
            fileContent = new String(file.getBytes()); // read file content as a string
        }

        System.out.println("Received file content: " + fileContent);

        return chatClient.prompt()
            .user(message + "File Content: " + fileContent) // what the user types in, including file content
            .call() // call the llm (openAI)
            .content(); // returns a string content
    }

    // TODO - somehow add a pipeline of a file that the user can upload, and the llm can read the file and answer questions about it 
}