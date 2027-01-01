package org.example.experiments.nasaexoplanet.ai.mcp.webflux.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class NasaExoplanetTools {
    @McpTool(description = "Get data")
    public Mono<String> getData(@McpToolParam(description = "NASA exoplanet ID") int id) {
        return Mono.just("Info for " + id);
    }
}
