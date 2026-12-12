package org.bool.assertai;

import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;

class OpenAiPromptCompletionTest {

    private final ChatCompletion response = mock(ChatCompletion.class, RETURNS_DEEP_STUBS);

    private final ChatCompletion.Choice choice = mock(ChatCompletion.Choice.class, RETURNS_DEEP_STUBS);

    private final OpenAIClient client = mock(OpenAIClient.class, RETURNS_DEEP_STUBS);

    @Test
    void testDefault() {
        assertThat(PromptCompletion.ofConfig(AssertAiConfig.builder().model("T-100").apiKey("Connor").build()))
            .isInstanceOf(OpenAiPromptCompletion.class);
    }

    @CsvSource({
        ",4096",
        "4096,4096",
        "8192,8192"
    })
    @ParameterizedTest
    void testCompletion(Long cfg, long expected) {
        var request = ChatCompletionCreateParams.builder()
            .addSystemMessage("You are a helpful assistant")
            .addUserMessage("Is the sky blue?")
            .model("gpt5")
            .maxCompletionTokens(expected)
            .temperature(0)
            .build();

        given(client.chat().completions().create(request))
            .willReturn(response);
        given(response.choices())
            .willReturn(List.of(choice));
        given(choice.message().content())
            .willReturn(Optional.of("Yes"));

        OpenAiPromptCompletion completion = cfg != null
            ? new OpenAiPromptCompletion(client, "gpt5", cfg)
            : new OpenAiPromptCompletion(client, "gpt5");

        assertThat(completion.complete("You are a helpful assistant", "Is the sky blue?"))
            .isEqualTo("Yes");
    }
}