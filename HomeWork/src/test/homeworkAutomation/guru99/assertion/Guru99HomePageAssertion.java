package guru99.assertion;

import base.AbstractAssertion;
import guru99.objectRepository.Guru99HomePage;

import static org.assertj.core.api.Assertions.assertThat;

public class Guru99HomePageAssertion extends AbstractAssertion<Guru99HomePage> {

    public Guru99HomePageAssertion assertAlertContainsSuccess() {
        String alertText = page.getAlertTextAndAccept();
        assertThat(alertText)
                .as("Email submission popup should contain 'Successfully'")
                .containsIgnoringCase("Successfully");
        return this;
    }
}
