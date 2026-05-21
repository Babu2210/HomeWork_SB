package richEditor.stepDefinitions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import richEditor.assertion.RichTextEditorAssertion;
import richEditor.objectRepository.RichTextEditorPage;
import stepDefinitions.AbstractTest;

public class RichTextEditorTest extends AbstractTest {

    private RichTextEditorPage richTextEditorPage;

    @BeforeEach
    void initialize() {
        setUp();
        openUrl(configuration.getRichEditorUrl());
        richTextEditorPage = new RichTextEditorPage(driver);
    }

    @Test
    @DisplayName("Case 3 - Type bold + underline text in Rich Text Editor")
    void shouldTypeFormattedTextInEditor() {
        richTextEditorPage.enterFormattedSentence();

        new RichTextEditorAssertion() {{
            setPage(richTextEditorPage);
        }}.assertEditorContainsFormattedText();
    }
}
