package sauceDemo.assertion;

import base.AbstractAssertion;
import sauceDemo.objectRepository.FooterComponent;

import static org.assertj.core.api.Assertions.assertThat;

public class FooterAssertion extends AbstractAssertion<FooterComponent> {

    public FooterAssertion assertFooterContainsYearAndTerms() {
        String footerText = page.getFooterText();
        logger.info("Footer text captured: {}", footerText);
        assertThat(footerText)
                .as("Footer should mention the year 2025")
                .contains("2025");
        assertThat(footerText)
                .as("Footer should mention 'Terms of Service'")
                .contains("Terms of Service");
        return this;
    }
}
