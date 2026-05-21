package sauceDemo.objectRepository;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SauceLoginPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(SauceLoginPage.class);

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    public SauceLoginPage(WebDriver driver) {
        super(driver);
    }

    public SauceLoginPage typeUsername(String username) {
        logger.info("Typing username");
        sendKeys(usernameInput, username);
        return this;
    }

    public SauceLoginPage typePassword(String password) {
        logger.info("Typing password");
        sendKeys(passwordInput, password);
        return this;
    }

    public InventoryPage clickLogin() {
        logger.info("Clicking login button");
        click(loginButton);
        return new InventoryPage(driver);
    }

    public SauceLoginPage clickLoginWithoutNavigation() {
        logger.info("Clicking login button without expecting navigation");
        click(loginButton);
        return this;
    }

    public InventoryPage login(String username, String password) {
        return typeUsername(username)
                .typePassword(password)
                .clickLogin();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }
}
