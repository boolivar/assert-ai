package org.bool.assertai;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import java.util.NoSuchElementException;
import java.util.Optional;

import static java.util.Objects.requireNonNull;

final class OpenAiPromptCompletion implements PromptCompletion {

    private final OpenAIClient client;

    private final String model;

    OpenAiPromptCompletion(OpenAIClient client, String model) {
        this.client = requireNonNull(client, "OpenAIClient");
        this.model = requireNonNull(model, "model").trim();
    }

    OpenAiPromptCompletion(AssertAiConfig config) {
        this(OpenAIOkHttpClient.builder().fromEnv()
            .baseUrl(Optional.ofNullable(config.getUrl()))
            .apiKey(Optional.ofNullable(config.getApiKey()))
            .build(), config.getModel());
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
