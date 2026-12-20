package org.bool.assertai;

import java.util.Iterator;
import java.util.ServiceLoader;

public interface PromptCompletion {

    String complete(String systemPrompt, String input);

    static PromptCompletion ofConfig(AssertAiConfig config) {
        Iterator<PromptCompletionProvider> providers = ServiceLoader.load(PromptCompletionProvider.class).iterator();
        if (!providers.hasNext()) {
            throw new IllegalStateException("No PromptCompletionProvider found. Add assert-ai-openai "
                + "or use AiAssertions.withPromptCompletion(...).");
        }
        PromptCompletionProvider provider = providers.next();
        if (providers.hasNext()) {
            throw new IllegalStateException("Multiple PromptCompletionProviders found. "
                + "Use AiAssertions.withPromptCompletion(...) to select one.");
        }
        return provider.create(config);
    }
}
