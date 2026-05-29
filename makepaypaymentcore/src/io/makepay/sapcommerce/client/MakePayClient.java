package io.makepay.sapcommerce.client;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

public class MakePayClient {
    private String baseUrl = "https://www.makecrypto.io";
    private String keyId;
    private String keySecret;
    private RestTemplate restTemplate = new RestTemplate();

    public PaymentLinkResult createPaymentLink(final Map<String, Object> payload) {
        final Map<String, Object> body = new HashMap<>();
        body.put("status", "active");
        body.put("sendPaymentRequestEmail", Boolean.FALSE);
        body.put("payload", payload);

        final HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("accept", "application/json");
        headers.set("X-MakeCrypto-Key-Id", keyId);
        headers.set("X-MakeCrypto-Key-Secret", keySecret);

        return restTemplate.postForObject(
            trimTrailingSlash(baseUrl) + "/api/partner/v1/makepay/payment-links",
            new HttpEntity<>(body, headers),
            PaymentLinkResult.class
        );
    }

    private String trimTrailingSlash(final String value) {
        return value == null ? "" : value.replaceAll("/+$", "");
    }

    public void setBaseUrl(final String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void setKeyId(final String keyId) {
        this.keyId = keyId;
    }

    public void setKeySecret(final String keySecret) {
        this.keySecret = keySecret;
    }
}

