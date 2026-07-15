package com.odyssey.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.odyssey.assistant.AiAssistant;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

@Configuration
public class AiConfig {


  private String apiKey = "";

//  @Configuration
//  public class AiConfig {

  //   private String apiKey= "laxman";

    private String model = "gpt-4.1";

    
    private Double temperature = 0.2; 

    @Bean
    public ChatModel chatLanguageModel() {

        return OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(model)
                .temperature(temperature)
                .build();
    }

    @Bean
    public AiAssistant aiAssistant(ChatModel chatLanguageModel) {

        return AiServices.create(
                AiAssistant.class,
                chatLanguageModel
        );
    }
}
