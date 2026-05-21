package sauceDemo.assertion;

import base.AbstractAssertion;
import sauceDemo.objectRepository.CheckoutCompletePage;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutCompletePageAssertion extends AbstractAssertion<CheckoutCompletePage> {

    public CheckoutCompletePageAssertion assertThankYouMessageDisplayed() {
        assertThat(page.getCompleteHeaderText())
                .as("Order completion header should contain 'Thank you for your order'")
                .containsIgnoringCase("Thank you for your order");
        return this;
    }
}
