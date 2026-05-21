package richEditor.assertion;

import base.AbstractAssertion;
import richEditor.objectRepository.RichTextEditorPage;

import static org.assertj.core.api.Assertions.assertThat;

public class RichTextEditorAssertion extends AbstractAssertion<RichTextEditorPage> {

    public RichTextEditorAssertion assertEditorContainsFormattedText() {
        String html = page.getEditorHtml();
        String text = page.getEditorText();
        logger.info("Editor HTML: {}", html);
        logger.info("Editor TEXT: {}", text);

        assertThat(text)
                .as("Editor visible text should equal 'Automation Test Example'")
                .contains("Automation Test Example");

        assertThat(html)
                .as("Editor html should contain bold tag around 'Automation'")
                .containsPattern("(?i)<(b|strong)[^>]*>\\s*Automation");

        assertThat(html)
                .as("Editor html should contain underline tag around 'Test'")
                .containsPattern("(?i)<u[^>]*>\\s*Test");

        return this;
    }
}
