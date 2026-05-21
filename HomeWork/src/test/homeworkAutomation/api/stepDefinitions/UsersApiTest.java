package api.stepDefinitions;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.ApacheHttpRestClient;
import utils.OkHttpRestClient;
import utils.RestClient;
import utilsBrowser.configuration.Configuration;
import utilsBrowser.configuration.ConfigurationProvider;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class UsersApiTest {

    private static final Logger logger = LoggerFactory.getLogger(UsersApiTest.class);

    private final Configuration configuration =
            new ConfigurationProvider().getConfiguration(System.getProperty("environment", "qa"));

    @Test
    @DisplayName("Case 5 - GET /users via OkHttp3, log name|email and verify first email contains '@'")
    void shouldGetUsersWithOkHttp() throws IOException {
        executeGetUsersAndVerify(new OkHttpRestClient());
    }

    @Test
    @DisplayName("Case 5 (Apache Http variant) - GET /users via Apache HttpClient")
    void shouldGetUsersWithApacheHttp() throws IOException {
        executeGetUsersAndVerify(new ApacheHttpRestClient());
    }

    private void executeGetUsersAndVerify(RestClient client) throws IOException {
        String url = configuration.getApiBaseUrl() + configuration.getApiUsersEndpoint();

        RestClient.RestResponse response = client.get(url);
        assertThat(response.getStatusCode())
                .as("HTTP status should be 200")
                .isEqualTo(200);

        ObjectMapper mapper = new ObjectMapper();
        List<User> users = mapper.readValue(response.getBody(), new TypeReference<List<User>>() {});

        assertThat(users)
                .as("Response should contain at least one user")
                .isNotEmpty();

        logger.info("---- Names and Emails ----");
        for (User user : users) {
            logger.info("{} | {}", user.getName(), user.getEmail());
        }

        String firstEmail = users.get(0).getEmail();
        assertThat(firstEmail)
                .as("First email address should contain '@'")
                .contains("@");
    }
}
