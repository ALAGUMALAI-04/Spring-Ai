package com.ai.SpringAiDemo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Base64;
import java.util.Map;

@Service
public class ImageServices {

    private final RestClient restClient;
    private final String accountId;
    private final String apiToken;

    public ImageServices(
            @Value("${cloudflare.account-id}") String accountId,
            @Value("${cloudflare.api-token}") String apiToken) {
        this.accountId = accountId;
        this.apiToken = apiToken;
        this.restClient = RestClient.create();
    }

    @SuppressWarnings("unchecked")
    public byte[] generateImage(String prompt) {
        String url = "https://api.cloudflare.com/client/v4/accounts/"
                + accountId
                + "/ai/run/@cf/black-forest-labs/flux-1-schnell";

        Map<String, Object> response = restClient.post()
                .uri(url)
                .header("Authorization", "Bearer " + apiToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("prompt", prompt))
                .retrieve()
                .body(Map.class);

        Map<String, Object> result = (Map<String, Object>) response.get("result");
        String base64Image = (String) result.get("image");
        return Base64.getDecoder().decode(base64Image);
    }
}
