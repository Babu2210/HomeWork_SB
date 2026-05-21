package utils;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class OkHttpRestClient implements RestClient {

    private static final Logger logger = LoggerFactory.getLogger(OkHttpRestClient.class);

    private final OkHttpClient client;

    public OkHttpRestClient() {
        this.client = new OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();
    }

    @Override
    public RestResponse get(String url) {
        logger.info("[OkHttp3] GET {}", url);
        Request request = new Request.Builder()
                .url(url)
                .get()
                .header("Accept", "application/json")
                .build();
        try (Response response = client.newCall(request).execute()) {
            ResponseBody body = response.body();
            String content = body != null ? body.string() : "";
            logger.info("[OkHttp3] response status: {}", response.code());
            return new RestResponse(response.code(), content);
        } catch (IOException e) {
            logger.error("[OkHttp3] request failed", e);
            throw new RuntimeException(e);
        }
    }
}
