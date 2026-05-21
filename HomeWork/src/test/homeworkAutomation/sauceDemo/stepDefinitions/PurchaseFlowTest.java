package sauceDemo.stepDefinitions;

import model.Credential;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sauceDemo.assertion.CheckoutCompletePageAssertion;
import sauceDemo.assertion.InventoryPageAssertion;
import sauceDemo.objectRepository.CheckoutCompletePage;
import sauceDemo.objectRepository.InventoryPage;
import sauceDemo.objectRepository.SauceLoginPage;
import stepDefinitions.AbstractTest;
import utils.JsonUtils;

public class PurchaseFlowTest extends AbstractTest {

    private static final Logger logger = LoggerFactory.getLogger(PurchaseFlowTest.class);

    private SauceLoginPage sauceLoginPage;

    @BeforeEach
    void initialize() {
        setUp();
        openUrl(configuration.getSauceDemoUrl());
        sauceLoginPage = new SauceLoginPage(driver);
    }

    @Test
    @DisplayName("Case 1 - Automate Purchase Process on SauceDemo")
    void shouldCompletePurchaseFlow() {
        Credential credential = JsonUtils.readFromClasspath("/credential.json", Credential.class);
        logger.info("Loaded credentials from credential.json: {}", credential);

        InventoryPage inventoryPage = sauceLoginPage.login(credential.getUsername(), credential.getPassword());

        inventoryPage.addItemToCart("Sauce Labs Backpack");
        inventoryPage.addItemToCart("Sauce Labs Fleece Jacket");

        new InventoryPageAssertion() {{
            setPage(inventoryPage);
        }}.assertCartBadgeCount("2");

        CheckoutCompletePage completePage = inventoryPage
                .openCart()
                .clickCheckout()
                .fillInformation("John", "Doe", "12345")
                .clickFinish();

        new CheckoutCompletePageAssertion() {{
            setPage(completePage);
        }}.assertThankYouMessageDisplayed();
    }
}
