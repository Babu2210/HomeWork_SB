package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.time.Duration;
import java.util.List;

public interface SeleniumUtils {

    String getPageUrl();

    By getByForLocator(String locator);

    void waitUntil(ExpectedCondition<?> expectedCondition);

    void waitUntil(ExpectedCondition<?> expectedCondition, Duration timeoutSeconds);

    WebElement fluentWait(WebElement element);

    WebElement fluentWait(By by);

    void waitInSec(Integer sec);

    void scrollIntoView(WebElement element);

    void scrollToTheBottom();

    void scrollToTheTop();

    BasePage click(WebElement element);

    BasePage jsClickElement(WebElement element);

    BasePage sendKeys(WebElement element, String text);

    String getText(WebElement element);

    String getAttributeValue(WebElement element, String attribute);

    List<WebElement> getElementsByLocator(String locator);

    void switchToFrame(WebElement frame);

    void switchToDefaultContent();

    BasePage switchToTab(int windowNumber);

    void closeCurrentTabAndSwitchBack();

    boolean isElementDisplayed(WebElement element);

    void refresh();
}
