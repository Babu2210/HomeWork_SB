package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static java.time.Duration.ofSeconds;

public class BasePage implements SeleniumUtils {

    private static final Logger logger = LoggerFactory.getLogger(BasePage.class);
    private static final Duration WAIT_UNTIL_TIMEOUT = Duration.ofSeconds(25);

    protected WebDriver driver;
    protected Actions action;
    protected JavascriptExecutor jsExecutor;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.action = new Actions(driver);
        this.jsExecutor = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public WebDriver getDriver() {
        return driver;
    }

    @Override
    public String getPageUrl() {
        return driver.getCurrentUrl();
    }

    @Override
    public By getByForLocator(String locator) {
        return locator.startsWith("//") ? By.xpath(locator) : By.cssSelector(locator);
    }

    @Override
    public void waitUntil(ExpectedCondition<?> expectedCondition) {
        waitUntil(expectedCondition, WAIT_UNTIL_TIMEOUT);
    }

    @Override
    public void waitUntil(ExpectedCondition<?> expectedCondition, Duration timeoutSeconds) {
        logger.debug("Waiting {}s until: {}", timeoutSeconds.getSeconds(), expectedCondition);
        new WebDriverWait(driver, timeoutSeconds).until(expectedCondition);
    }

    @Override
    public WebElement fluentWait(WebElement element) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(ofSeconds(30))
                .pollingEvery(ofSeconds(1))
                .ignoring(NoSuchElementException.class);
        return wait.until(d -> element);
    }

    @Override
    public WebElement fluentWait(By by) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(ofSeconds(30))
                .pollingEvery(ofSeconds(1))
                .ignoring(NoSuchElementException.class);
        return wait.until(d -> d.findElement(by));
    }

    @Override
    public void waitInSec(Integer sec) {
        try {
            Thread.sleep(sec.longValue() * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void scrollIntoView(WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    @Override
    public void scrollToTheBottom() {
        jsExecutor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    @Override
    public void scrollToTheTop() {
        jsExecutor.executeScript("window.scrollTo(0, 0);");
    }

    @Override
    public BasePage click(WebElement element) {
        fluentWait(element);
        waitUntil(ExpectedConditions.elementToBeClickable(element));
        element.click();
        return this;
    }

    @Override
    public BasePage jsClickElement(WebElement element) {
        jsExecutor.executeScript("arguments[0].click();", element);
        return this;
    }

    @Override
    public BasePage sendKeys(WebElement element, String text) {
        fluentWait(element);
        element.clear();
        element.sendKeys(text);
        return this;
    }

    @Override
    public String getText(WebElement element) {
        fluentWait(element);
        return element.getText();
    }

    @Override
    public String getAttributeValue(WebElement element, String attribute) {
        fluentWait(element);
        return element.getAttribute(attribute);
    }

    @Override
    public List<WebElement> getElementsByLocator(String locator) {
        By by = getByForLocator(locator);
        fluentWait(by);
        return driver.findElements(by);
    }

    @Override
    public void switchToFrame(WebElement frame) {
        waitUntil(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
    }

    @Override
    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    @Override
    public BasePage switchToTab(int windowNumber) {
        waitInSec(2);
        List<String> handles;
        int i = 0;
        do {
            i++;
            handles = new ArrayList<>(driver.getWindowHandles());
        } while (handles.size() < windowNumber && i < 10);
        driver.switchTo().window(handles.get(windowNumber - 1));
        return this;
    }

    @Override
    public void closeCurrentTabAndSwitchBack() {
        String current = driver.getWindowHandle();
        driver.close();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(current)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    @Override
    public boolean isElementDisplayed(WebElement element) {
        try {
            fluentWait(element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void refresh() {
        driver.navigate().refresh();
    }
}
