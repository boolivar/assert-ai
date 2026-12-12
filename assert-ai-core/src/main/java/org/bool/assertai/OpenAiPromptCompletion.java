package org.bool.assertai;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import java.util.NoSuchElementException;

public class OpenAiPromptCompletion implements PromptCompletion {

    private final OpenAIClient client;

    private final String model;

    public static OpenAiPromptCompletion ofConfig(AssertAiConfig config) {
        OpenAIOkHttpClient.Builder builder = OpenAIOkHttpClient.builder().fromEnv();
        if (config.getUrl() != null) {
            builder.baseUrl(config.getUrl());
        }
        if (config.getApiKey() != null) {
            builder.apiKey(config.getApiKey());
        }
        return new OpenAiPromptCompletion(builder.build(), config.getModel().trim());
    }

    public OpenAiPromptCompletion(OpenAIClient client, String model) {
        this.client = client;
        this.model = model;
    }

    @Override
    public String complete(String systemPrompt, String input) {
        ChatCompletionCreateParams request = ChatCompletionCreateParams.builder()
            .addSystemMessage(systemPrompt)
            .addUserMessage(input)
            .model(model)
            .temperature(0)
            .build();

        ChatCompletion response = client.chat()
            .completions()
            .create(request);

        return response.choices().get(0)
            .message()
            .content()
            .orElseThrow(() -> new NoSuchElementException("No response from the model"));
    }
}
