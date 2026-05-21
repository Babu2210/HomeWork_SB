package sauceDemo.stepDefinitions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sauceDemo.assertion.FooterAssertion;
import sauceDemo.assertion.SauceLoginPageAssertion;
import sauceDemo.objectRepository.FooterComponent;
import sauceDemo.objectRepository.InventoryPage;
import sauceDemo.objectRepository.SauceLoginPage;
import stepDefinitions.AbstractTest;

public class ErrorAndFooterTest extends AbstractTest {

    private SauceLoginPage sauceLoginPage;

    @BeforeEach
    void initialize() {
        setUp();
        openUrl(configuration.getSauceDemoUrl());
        sauceLoginPage = new SauceLoginPage(driver);
    }

    @Test
    @DisplayName("Case 2 - Validate error message for mandatory fields and footer content")
    void shouldValidateErrorMessageAndFooter() {
        sauceLoginPage.clickLoginWithoutNavigation();

        new SauceLoginPageAssertion() {{
            setPage(sauceLoginPage);
        }}.assertUsernameRequiredErrorDisplayed();

        InventoryPage inventoryPage = sauceLoginPage.login("standard_user", "secret_sauce");

        FooterComponent footer = new FooterComponent(driver);
        new FooterAssertion() {{
            setPage(footer);
        }}.assertFooterContainsYearAndTerms();
    }
}
