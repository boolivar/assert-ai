package org.bool.assertai;

import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Answers.RETURNS_DEEP_STUBS;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class OpenAiAssertionEvaluatorTest {

    @Mock
    ChatCompletion response;

    @Mock(answer = RETURNS_DEEP_STUBS)
    ChatCompletion.Choice choice;

    @Mock(answer = RETURNS_DEEP_STUBS)
    OpenAIClient client;

    @Test
    void testOpenAiRequest() {
        var request = ChatCompletionCreateParams.builder()
            .addSystemMessage("Give a verdict.")
            .addUserMessage("Check Rain")
            .model("test-model")
            .temperature(0)
            .build();

        given(choice.message().content())
            .willReturn(Optional.of("Yes"));
        given(response.choices())
            .willReturn(List.of(choice));
        given(client.chat().completions().create(request))
            .willReturn(response);

        assertThat(new OpenAiAssertionEvaluator(" test-model ", client, "Give a verdict.").evaluate("Check Rain"))
            .isTrue();
    }
}
