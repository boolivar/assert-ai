package org.bool.assertai.openai;

import org.bool.assertai.AssertAiConfig;
import org.bool.assertai.PromptCompletionProvider;

public class OpenAiPromptCompletionProvider implements PromptCompletionProvider {

    @Override
    public OpenAiPromptCompletion create(AssertAiConfig config) {
        return OpenAiPromptCompletion.ofConfig(config);
    }
}
