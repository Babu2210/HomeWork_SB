package sauceDemo.assertion;

import base.AbstractAssertion;
import sauceDemo.objectRepository.SauceLoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class SauceLoginPageAssertion extends AbstractAssertion<SauceLoginPage> {

    public SauceLoginPageAssertion assertUsernameRequiredErrorDisplayed() {
        assertThat(page.isErrorMessageDisplayed())
                .as("Login error message should be displayed")
                .isTrue();
        assertThat(page.getErrorMessage())
                .as("Error should mention Username is required")
                .containsIgnoringCase("Username is required");
        return this;
    }
}
