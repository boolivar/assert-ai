package org.bool.assertai;

import com.openai.client.OpenAIClient;

import java.util.regex.Pattern;

import static java.util.Objects.requireNonNull;

public class OpenAiAssertionEvaluator implements AiAssertionEvaluator {

    private static final ResourceLoader LOCAL_RESOURCE_LOADER = new ResourceLoader(OpenAiAssertionEvaluator.class);

    private static final Pattern YES = Pattern.compile("\\W*yes\\W*", Pattern.CASE_INSENSITIVE);

    private static final Pattern NO = Pattern.compile("\\W*no\\W*", Pattern.CASE_INSENSITIVE);

    private final PromptCompletion completion;

    private final String systemPrompt;

    public OpenAiAssertionEvaluator(String model, OpenAIClient client) {
        this(model, client, LOCAL_RESOURCE_LOADER.loadResource("system.prompt"));
    }

    public OpenAiAssertionEvaluator(String model, OpenAIClient client, String systemPrompt) {
        this(new OpenAiPromptCompletion(client, model), requireNonNull(systemPrompt, "systemPrompt"));
    }

    private OpenAiAssertionEvaluator(PromptCompletion completion, String systemPrompt) {
        this.completion = completion;
        this.systemPrompt = systemPrompt;
    }

    public static OpenAiAssertionEvaluator ofConfig(AssertAiConfig config) {
        PromptCompletion completion = new OpenAiPromptCompletion(config);
        String systemPrompt = config.getSystemPrompt();
        return new OpenAiAssertionEvaluator(completion,
            systemPrompt == null ? LOCAL_RESOURCE_LOADER.loadResource("system.prompt") : systemPrompt);
    }

    @Override
    public boolean evaluate(String input) {
        String result = completion.complete(systemPrompt, input);
        if (YES.matcher(result).matches()) {
            return true;
        } else if (NO.matcher(result).matches()) {
            return false;
        } else {
            throw new IllegalStateException("Expected model response 'yes' or 'no' but received: '" + result + "'");
        }
    }
}
