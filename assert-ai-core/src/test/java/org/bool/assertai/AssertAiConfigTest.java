package org.bool.assertai;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AssertAiConfigTest {

    private final AssertAiConfig.Builder builder = AssertAiConfig.builder();

    @Test
    void testConfig() {
        var config = builder.url("localhost")
            .apiKey("apikey")
            .model("qwen")
            .systemPrompt("prompt")
            .maxCompletionTokens(1024L)
            .build();
        assertThat(config)
            .usingRecursiveComparison()
            .isNotSameAs(builder.build())
            .isEqualTo(builder.build())
            .isEqualTo(builder.build().configure().build())
            .isNotEqualTo(AssertAiConfig.builder().build())
            ;
    }
}