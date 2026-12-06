package com.example.storefront.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CatalogControllerTest {

    private MockMvc mvc;
    private MockRestServiceServer server;

    @BeforeEach
    void setup() {
        RestTemplate client = new RestTemplate();

        RestTemplateBuilder builder =
                mock(RestTemplateBuilder.class);

        when(builder.setConnectTimeout(any(Duration.class)))
                .thenReturn(builder);

        when(builder.setReadTimeout(any(Duration.class)))
                .thenReturn(builder);

        when(builder.build()).thenReturn(client);

        server = MockRestServiceServer.bindTo(client).build();

        CatalogController controller =
                new CatalogController(
                        builder, "http://warehouse.invalid/");

        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void returnsWarehouseCatalog() throws Exception {
        server.expect(requestTo(
                "http://warehouse.invalid/products"))
                .andRespond(withSuccess(
                    "[{\"id\":1,\"name\":\"Notebook\",\"stock\":10}]",
                    MediaType.APPLICATION_JSON));

        mvc.perform(get("/catalog"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].stock").value(10));

        server.verify();
    }

    @Test
    void returnsEmptyCatalog() throws Exception {
        server.expect(requestTo(
                "http://warehouse.invalid/products"))
                .andRespond(withSuccess(
                    "[]", MediaType.APPLICATION_JSON));

        mvc.perform(get("/catalog"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        server.verify();
    }
}
