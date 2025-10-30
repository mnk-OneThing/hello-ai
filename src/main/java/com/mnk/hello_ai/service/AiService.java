package com.mnk.hello_ai.service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.errors.RateLimitException;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final OpenAIClient client;
    private final String model;

    public AiService(@Value("${openai.api.key}") String apiKey, @Value("${openai.model:gpt-4o-mini}") String model) {
        this.client = OpenAIOkHttpClient.builder().apiKey(apiKey).build();
        this.model = model;
    }

    public String getCompletion(String prompt) {
        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .model(model)
                .addUserMessage(prompt)
                .maxCompletionTokens(150)
                .temperature(0.7)
                .build();

        int retries = 3;

        while (retries-- > 0) {
            try {
                ChatCompletion response = client.chat().completions().create(params);
                return response.choices().get(0).message().content().get();
            } catch (RateLimitException e) {
                System.err.println("Rate limit hit, retrying... (" + retries + " left)");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException ignored) {
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "⚠️ Error: " + e.getMessage();
            }
        }
        return "⏳ Service busy or quota exceeded. Please try again later.";
    }

}
