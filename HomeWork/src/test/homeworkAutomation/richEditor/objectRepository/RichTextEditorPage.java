package richEditor.objectRepository;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class RichTextEditorPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(RichTextEditorPage.class);

    @FindBy(css = "iframe.cke_wysiwyg_frame")
    private WebElement editorFrame;

    @FindBy(css = ".cke_button__bold")
    private WebElement boldButton;

    @FindBy(css = ".cke_button__underline")
    private WebElement underlineButton;

    public RichTextEditorPage(WebDriver driver) {
        super(driver);
    }

    private WebElement editorBody() {
        return driver.findElement(By.cssSelector("body.cke_editable"));
    }

    public RichTextEditorPage clickBold() {
        logger.info("Toggling Bold");
        click(boldButton);
        return this;
    }

    public RichTextEditorPage clickUnderline() {
        logger.info("Toggling Underline");
        click(underlineButton);
        return this;
    }

    public RichTextEditorPage typeIntoEditor(String text) {
        WebElement body = editorBody();
        body.sendKeys(text);
        return this;
    }

    public RichTextEditorPage focusEditor() {
        waitUntil(ExpectedConditions.frameToBeAvailableAndSwitchToIt(editorFrame),
                Duration.ofSeconds(20));
        editorBody().click();
        switchToDefaultContent();
        return this;
    }

    public RichTextEditorPage enterFormattedSentence() {
        waitUntil(ExpectedConditions.frameToBeAvailableAndSwitchToIt(editorFrame),
                Duration.ofSeconds(20));
        WebElement body = editorBody();
        body.click();
        body.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        body.sendKeys(Keys.DELETE);
        switchToDefaultContent();

        clickBold();
        switchToFrame(editorFrame);
        editorBody().sendKeys("Automation ");
        switchToDefaultContent();
        clickBold();

        switchToFrame(editorFrame);
        editorBody().sendKeys("");
        switchToDefaultContent();
        clickUnderline();
        switchToFrame(editorFrame);
        editorBody().sendKeys("Test ");
        switchToDefaultContent();
        clickUnderline();

        switchToFrame(editorFrame);
        editorBody().sendKeys("Example");
        switchToDefaultContent();
        return this;
    }

    public String getEditorHtml() {
        switchToFrame(editorFrame);
        String html = editorBody().getAttribute("innerHTML");
        switchToDefaultContent();
        return html;
    }

    public String getEditorText() {
        switchToFrame(editorFrame);
        String text = editorBody().getText();
        switchToDefaultContent();
        return text;
    }
}
