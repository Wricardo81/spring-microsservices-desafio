package com.example.storefront.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@RestController
public class CatalogController {

    private final RestTemplate restTemplate;
    private final String warehouseBaseUrl;

    public CatalogController(
            RestTemplateBuilder builder,
            @Value("${warehouse.base-url:http://localhost:8081}")
            String warehouseBaseUrl) {

        this.restTemplate = builder
                .setConnectTimeout(Duration.ofSeconds(3))
                .setReadTimeout(Duration.ofSeconds(5))
                .build();

        this.warehouseBaseUrl =
                warehouseBaseUrl.replaceAll("/+$", "");
    }

    @GetMapping("/catalog")
    public List<Map> getCatalog() {
        return restTemplate.getForObject(
                warehouseBaseUrl + "/products", List.class);
    }
}
