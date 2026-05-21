package sauceDemo.objectRepository;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckoutOverviewPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutOverviewPage.class);

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutCompletePage clickFinish() {
        logger.info("Clicking finish");
        scrollIntoView(finishButton);
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }
}
