package org.bool.assertai;

public interface PromptCompletion {

    String complete(String systemPrompt, String input);

    static PromptCompletion ofConfig(AssertAiConfig config) {
        return OpenAiPromptCompletion.ofConfig(config);
    }
}
