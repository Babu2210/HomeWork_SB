package guru99.assertion;

import base.AbstractAssertion;
import guru99.objectRepository.Guru99TooltipPage;

import static org.assertj.core.api.Assertions.assertThat;

public class Guru99TooltipPageAssertion extends AbstractAssertion<Guru99TooltipPage> {

    public Guru99TooltipPageAssertion assertDownloadNowButtonDisplayed() {
        assertThat(page.isDownloadNowButtonDisplayed())
                .as("Tooltip page should display the 'Download now' button")
                .isTrue();
        return this;
    }
}
