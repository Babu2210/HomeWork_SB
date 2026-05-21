package guru99.objectRepository;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Guru99HomePage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(Guru99HomePage.class);

    @FindBy(xpath = "//iframe[@id='a077aa5e' or contains(@src,'webcode')]")
    private WebElement adIframe;

    @FindBy(xpath = "//input[@id='philadelphia-field-email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='philadelphia-field-submit']")
    private WebElement emailSubmitButton;

    @FindBy(xpath = "//a[normalize-space()='Selenium']")
    private WebElement seleniumMenu;

    @FindBy(xpath = "//a[normalize-space()='Tooltip']")
    private WebElement tooltipMenuItem;

    public Guru99HomePage(WebDriver driver) {
        super(driver);
    }

    public Guru99HomePage clickIframeImageAndCloseNewTab() {
        logger.info("Switching to ad iframe and clicking the image inside");
        switchToFrame(adIframe);
        WebElement imageInside = driver.findElement(By.tagName("a"));
        click(imageInside);
        switchToDefaultContent();

        waitInSec(3);
        if (driver.getWindowHandles().size() > 1) {
            String original = driver.getWindowHandle();
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(original)) {
                    driver.switchTo().window(handle);
                    logger.info("Closing tab: {}", driver.getCurrentUrl());
                    driver.close();
                }
            }
            driver.switchTo().window(original);
        }
        return this;
    }

    public Guru99HomePage submitEmail(String email) {
        logger.info("Submitting email {}", email);
        scrollIntoView(emailField);
        sendKeys(emailField, email);
        click(emailSubmitButton);
        return this;
    }

    public String getAlertTextAndAccept() {
        Alert alert = driver.switchTo().alert();
        String text = alert.getText();
        logger.info("Alert text: {}", text);
        alert.accept();
        return text;
    }

    public Guru99TooltipPage goToTooltipPage() {
        logger.info("Hovering Selenium menu");
        action.moveToElement(seleniumMenu).perform();
        waitInSec(1);
        click(tooltipMenuItem);
        return new Guru99TooltipPage(driver);
    }
}
