package com.SpringAIDemo.SpringAIDemo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OpenAIController {
    /*
   private OpenAiChatModel openAiChatModel;

   public OpenAIController(OpenAiChatModel openAiChatModel) {
       this.openAiChatModel = openAiChatModel;
   }
     */

    private ChatClient chatClient;
    /*
    Chat client  is not directly injected by spring
    It is done with the help of Chatmodel(like below)
     */
    public OpenAIController(OpenAiChatModel openAiChatModel) {
        this.chatClient = ChatClient.create(openAiChatModel);
    }

    /*
     The below code we have added the Memory chat advisor to remember the context
     */
//    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();
//    public OpenAIController(ChatClient.Builder builder) {
//
//        this.chatClient = builder
//                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory)
//                        .build())
//                .build();
//    }
    /*
    ChatClient Builder is only used for single model in the application
 */

    @GetMapping("/api/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message) {
        /*

              @GetMapping("/api/{message}")
              public String getAnswer(@PathVariable String message) {
                  String response = chatModel.call(message);

                  return response;
              }
        * Step 1 : creating the prompt
        * Step 2 : Calling the LLM
        * Step 3 : Getting the content out of the CallResponse spec which is the return type of call()
         */
//        return ResponseEntity.ok(chatClient.prompt(message).call().content());
        ChatResponse chatResponse = chatClient.prompt(message).call().chatResponse();

        System.out.println(chatResponse.getMetadata().getModel());

        String response = chatResponse.getResult().getOutput().getText();
        return ResponseEntity.ok(response);
    }
}
