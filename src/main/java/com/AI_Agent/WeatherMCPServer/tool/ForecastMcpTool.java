package com.AI_Agent.WeatherMCPServer.tool;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ForecastMcpTool {

    private final RestClient restClient;
    private final String baseUrl;
    private final String apiKey;

    public ForecastMcpTool(
            RestClient restClient,
            @Value("${weather.api.base-url}") String baseUrl,
            @Value("${weather.api.key}") String apiKey) {

        this.restClient = restClient;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    @McpTool(
            name = "getWeatherForecast",
            description = "Gets the weather forecast for a city"
    )
    public String getWeatherForecast(
            @McpToolParam(
                    description = "City name",
                    required = true
            )
            String city) {

        System.out.println("🔮 MCP FORECAST TOOL CALLED: " + city);

        try {

            String response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .scheme("https")
                            .host("api.openweathermap.org")
                            .path("/data/2.5/forecast")
                            .queryParam("q", city)
                            .queryParam("appid", apiKey)
                            .queryParam("units", "metric")
                            .build())
                    .retrieve()
                    .body(String.class);

            System.out.println("🌦️ OPENWEATHER FORECAST RESPONSE:");
            System.out.println(response);

            return response;

        } catch (Exception e) {

            System.out.println("❌ OPENWEATHER FORECAST ERROR:");
            e.printStackTrace();

            return "Unable to retrieve forecast for "
                    + city
                    + ". Error: "
                    + e.getMessage();
        }
    }
}