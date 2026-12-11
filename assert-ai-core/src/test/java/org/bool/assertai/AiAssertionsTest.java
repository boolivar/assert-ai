package org.bool.assertai;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class AiAssertionsTest {

    @Test
    void testCustomEvaluator(@Mock AiAssertionEvaluator evaluator) {
        given(evaluator.evaluate(argThat(input -> input.contains("Lieutenant Dan") && input.contains("Forest Gump"))))
            .willReturn(true);
        AiAssertions.withAssertionEvaluator(evaluator)
            .assertAiThat("Lieutenant Dan")
            .isRelevantTo("Forest Gump");
    }

    @Test
    void testCustomConfig(@Mock PromptCompletion completion) {
        AssertAiConfig config = AssertAiConfig.builder().build();
        given(completion.complete(anyString(), argThat(input -> input.contains("OpenAI") && input.contains("assert-ai"))))
            .willReturn("Yes");

        try (var mock = mockStatic(PromptCompletion.class)) {
            mock.when(() -> PromptCompletion.ofConfig(config))
                .thenReturn(completion);
            AiAssertions.withConfig(config)
                .assertAiThat("OpenAI")
                .isSupportedBy("assert-ai");
        }
    }
}