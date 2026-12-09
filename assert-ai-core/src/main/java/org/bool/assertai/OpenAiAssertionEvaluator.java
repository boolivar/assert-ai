package org.bool.assertai;

import java.util.regex.Pattern;

public class OpenAiAssertionEvaluator implements AiAssertionEvaluator {

    private static final ResourceLoader LOCAL_RESOURCE_LOADER = new ResourceLoader(OpenAiAssertionEvaluator.class);

    private static final Pattern YES = Pattern.compile("\\W*yes\\W*", Pattern.CASE_INSENSITIVE);

    private static final Pattern NO = Pattern.compile("\\W*no\\W*", Pattern.CASE_INSENSITIVE);

    private final PromptCompletion completion;

    private final String systemPrompt;

    public static OpenAiAssertionEvaluator ofConfig(AssertAiConfig config) {
        PromptCompletion completion = OpenAiPromptCompletion.ofConfig(config);
        return config.getSystemPrompt() != null
            ? new OpenAiAssertionEvaluator(completion, config.getSystemPrompt())
            : new OpenAiAssertionEvaluator(completion);
    }

    public OpenAiAssertionEvaluator(PromptCompletion completion) {
        this(completion, LOCAL_RESOURCE_LOADER.loadResource("system.prompt"));
    }

    public OpenAiAssertionEvaluator(PromptCompletion completion, String systemPrompt) {
        this.completion = completion;
        this.systemPrompt = systemPrompt;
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
