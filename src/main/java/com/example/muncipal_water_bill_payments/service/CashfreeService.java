package com.example.muncipal_water_bill_payments.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class CashfreeService {

    private final RestTemplate restTemplate;

    @Value("${cashfree.client.id}")
    private String clientId;

    @Value("${cashfree.client.secret}")
    private String clientSecret;

    @Value("${cashfree.base.url}")
    private String baseUrl;

    public CashfreeService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String createPaymentLink(String orderId,
                                    Double amount,
                                    String customerName,
                                    String customerEmail,
                                    String customerPhone) {

        String url = baseUrl + "/links";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-client-id", clientId);
        headers.set("x-client-secret", clientSecret);
        headers.set("x-api-version", "2023-08-01");

        Map<String, Object> body = new HashMap<>();
        body.put("customer_details", Map.of(
                "customer_name", customerName,
                "customer_email", customerEmail,
                "customer_phone", customerPhone
        ));

        body.put("link_id", orderId);
        body.put("link_amount", amount);
        body.put("link_currency", "INR");
        body.put("link_purpose", "Municipal Water Bill Payment");

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                request,
                Map.class
        );

        Map responseBody = response.getBody();

        if (responseBody != null && responseBody.containsKey("link_url")) {
            return responseBody.get("link_url").toString();
        }

        return null;
    }
}