package org.bool.assertai;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import java.util.NoSuchElementException;

public class OpenAiPromptCompletion implements PromptCompletion {

    private static final int DEFAULT_MAX_COMPLETION_TOKENS = 4096;

    private final OpenAIClient client;

    private final String model;

    private final long maxCompletionTokens;

    public static OpenAiPromptCompletion ofConfig(AssertAiConfig config) {
        OpenAIOkHttpClient.Builder builder = OpenAIOkHttpClient.builder().fromEnv();
        if (config.getUrl() != null) {
            builder.baseUrl(config.getUrl());
        }
        if (config.getApiKey() != null) {
            builder.apiKey(config.getApiKey());
        }
        String model = config.getModel().trim();
        return config.getMaxCompletionTokens() != null && config.getMaxCompletionTokens() > 0
            ? new OpenAiPromptCompletion(builder.build(), model, config.getMaxCompletionTokens())
            : new OpenAiPromptCompletion(builder.build(), model);
    }

    public OpenAiPromptCompletion(OpenAIClient client, String model) {
        this(client, model, DEFAULT_MAX_COMPLETION_TOKENS);
    }

    public OpenAiPromptCompletion(OpenAIClient client, String model, long maxCompletionTokens) {
        this.client = client;
        this.model = model;
        this.maxCompletionTokens = maxCompletionTokens;
    }

    @Override
    public String complete(String systemPrompt, String input) {
        ChatCompletionCreateParams request = ChatCompletionCreateParams.builder()
            .addSystemMessage(systemPrompt)
            .addUserMessage(input)
            .model(model)
            .maxCompletionTokens(maxCompletionTokens)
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
