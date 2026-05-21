package sauceDemo.objectRepository;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckoutInformationPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutInformationPage.class);

    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutInformationPage typeFirstName(String firstName) {
        sendKeys(firstNameInput, firstName);
        return this;
    }

    public CheckoutInformationPage typeLastName(String lastName) {
        sendKeys(lastNameInput, lastName);
        return this;
    }

    public CheckoutInformationPage typePostalCode(String code) {
        sendKeys(postalCodeInput, code);
        return this;
    }

    public CheckoutOverviewPage clickContinue() {
        logger.info("Clicking continue");
        click(continueButton);
        return new CheckoutOverviewPage(driver);
    }

    public CheckoutOverviewPage fillInformation(String first, String last, String zip) {
        return typeFirstName(first)
                .typeLastName(last)
                .typePostalCode(zip)
                .clickContinue();
    }
}
