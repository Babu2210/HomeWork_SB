package utils;

import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class ApacheHttpRestClient implements RestClient {

    private static final Logger logger = LoggerFactory.getLogger(ApacheHttpRestClient.class);

    @Override
    public RestResponse get(String url) {
        logger.info("[ApacheHttp] GET {}", url);
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            request.addHeader("Accept", "application/json");
            HttpResponse response = client.execute(request);
            int status = response.getStatusLine().getStatusCode();
            String body = EntityUtils.toString(response.getEntity());
            logger.info("[ApacheHttp] response status: {}", status);
            return new RestResponse(status, body);
        } catch (IOException e) {
            logger.error("[ApacheHttp] request failed", e);
            throw new RuntimeException(e);
        }
    }
}
