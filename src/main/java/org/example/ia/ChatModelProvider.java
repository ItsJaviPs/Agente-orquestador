package org.example.ia;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.time.Duration;

public class ChatModelProvider {

    private ChatModelProvider() {
    }

    public static ChatModel getChatModel() {
        return crearOllama();
    }

    private static ChatModel crearOllama() {
        return OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2")
                .temperature(0.2)
                .timeout(Duration.ofMinutes(2))
                .build();
    }

    private static ChatModel crearGroq() {
        return OpenAiChatModel.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .apiKey(System.getenv("GROQ_API_KEY"))
                .modelName("openai/gpt-oss-20b")
                .temperature(0.2)
                .timeout(Duration.ofSeconds(60))
                .build();
    }
}
