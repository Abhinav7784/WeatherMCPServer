package com.AI_Agent.WeatherMCPServer.tool;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WeatherMcpTool {

    private final RestClient restClient;
    private final String baseUrl;
    private final String apiKey;

    public WeatherMcpTool(
            RestClient restClient,
            @Value("${weather.api.base-url}") String baseUrl,
            @Value("${weather.api.key}") String apiKey) {

        this.restClient = restClient;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    @McpTool(
            name = "getCurrentWeather",
            description = "Gets the current weather for a city"
    )
    public String getCurrentWeather(
            @McpToolParam(
                    description = "City name",
                    required = true
            )
            String city) {

        System.out.println("🔥 MCP SERVER TOOL CALLED: " + city);

        String response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.openweathermap.org")
                        .path("/data/2.5/weather")
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .queryParam("units", "metric")
                        .build())
                .retrieve()
                .body(String.class);

        System.out.println("MCP SERVER RESPONSE -- "+response);
        return response;
    }
}