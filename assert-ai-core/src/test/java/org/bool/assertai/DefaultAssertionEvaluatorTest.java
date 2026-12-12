package org.bool.assertai;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;

class DefaultAssertionEvaluatorTest {

    private final PromptCompletion completion = mock(PromptCompletion.class);

    private final DefaultAssertionEvaluator evaluator = new DefaultAssertionEvaluator(completion, "Give a verdict");

    @CsvSource({
        "yes,true",
        "no,false",
        "YES ,true",
        "  No,false",
    })
    @ParameterizedTest
    void testEvaluate(String result, boolean evaluation) {
        given(completion.complete("Give a verdict", "Check Rain"))
            .willReturn(result);
        assertThat(evaluator.evaluate("Check Rain"))
            .isEqualTo(evaluation);
    }
}
