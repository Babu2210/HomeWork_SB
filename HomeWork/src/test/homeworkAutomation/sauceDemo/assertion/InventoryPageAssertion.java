package sauceDemo.assertion;

import base.AbstractAssertion;
import sauceDemo.objectRepository.InventoryPage;

import static org.assertj.core.api.Assertions.assertThat;

public class InventoryPageAssertion extends AbstractAssertion<InventoryPage> {

    public InventoryPageAssertion assertCartBadgeCount(String expected) {
        assertThat(page.isCartBadgeDisplayed())
                .as("Cart badge must be visible")
                .isTrue();
        assertThat(page.getCartBadgeCount())
                .as("Cart badge count should equal %s", expected)
                .isEqualTo(expected);
        return this;
    }
}
