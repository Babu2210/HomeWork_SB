package sauceDemo.objectRepository;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FooterComponent extends BasePage {

    @FindBy(css = ".footer_copy")
    private WebElement footerCopy;

    public FooterComponent(WebDriver driver) {
        super(driver);
    }

    public String getFooterText() {
        scrollToTheBottom();
        return getText(footerCopy);
    }
}
