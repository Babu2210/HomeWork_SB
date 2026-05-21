package guru99.objectRepository;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Guru99TooltipPage extends BasePage {

    @FindBy(xpath = "//a[contains(@class,'download_now') or normalize-space()='Download now']")
    private WebElement downloadNowButton;

    public Guru99TooltipPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDownloadNowButtonDisplayed() {
        return isElementDisplayed(downloadNowButton);
    }
}
