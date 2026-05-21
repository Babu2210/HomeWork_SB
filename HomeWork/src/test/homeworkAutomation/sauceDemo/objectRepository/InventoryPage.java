package sauceDemo.objectRepository;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InventoryPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(InventoryPage.class);

    private static final String ADD_TO_CART_BTN_XPATH =
            "//div[@class='inventory_item' and .//div[normalize-space()='%s']]//button[contains(@id,'add-to-cart')]";

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public InventoryPage addItemToCart(String itemName) {
        logger.info("Adding item to cart: {}", itemName);
        WebElement btn = driver.findElement(By.xpath(String.format(ADD_TO_CART_BTN_XPATH, itemName)));
        click(btn);
        return this;
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public boolean isCartBadgeDisplayed() {
        return isElementDisplayed(cartBadge);
    }

    public CartPage openCart() {
        logger.info("Opening cart");
        click(cartLink);
        return new CartPage(driver);
    }
}
