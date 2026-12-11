package org.bool.assertai;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class AiAssertionsTest {

    @Mock
    private AiAssertionEvaluator evaluator;

    @Test
    void testCustomEvaluator() {
        given(evaluator.evaluate(argThat(input -> input.contains("Lieutenant Dan") && input.contains("Forest Gump"))))
            .willReturn(true);
        AiAssertions.withAssertionEvaluator(evaluator)
            .assertAiThat("Lieutenant Dan")
            .isRelevantTo("Forest Gump");
    }
}