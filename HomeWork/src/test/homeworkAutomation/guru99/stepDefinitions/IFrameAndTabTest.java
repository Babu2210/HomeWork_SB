package guru99.stepDefinitions;

import guru99.assertion.Guru99HomePageAssertion;
import guru99.assertion.Guru99TooltipPageAssertion;
import guru99.objectRepository.Guru99HomePage;
import guru99.objectRepository.Guru99TooltipPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import stepDefinitions.AbstractTest;

public class IFrameAndTabTest extends AbstractTest {

    private Guru99HomePage guru99HomePage;

    @BeforeEach
    void initialize() {
        setUp();
        openUrl(configuration.getGuru99Url());
        guru99HomePage = new Guru99HomePage(driver);
    }

    @Test
    @DisplayName("Case 4 - iFrame click, tab close, email submission popup, tooltip page")
    void shouldHandleIFrameAndTabs() {
        guru99HomePage
                .clickIframeImageAndCloseNewTab()
                .submitEmail("homework.test@example.com");

        new Guru99HomePageAssertion() {{
            setPage(guru99HomePage);
        }}.assertAlertContainsSuccess();

        Guru99TooltipPage tooltipPage = guru99HomePage.goToTooltipPage();

        new Guru99TooltipPageAssertion() {{
            setPage(tooltipPage);
        }}.assertDownloadNowButtonDisplayed();
    }
}
