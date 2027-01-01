package org.example.experiments.nasaexoplanet.ai.mcp.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class NasaExoplanetTools {
    @McpTool(description = "Get data")
    public String getData(@McpToolParam(description = "NASA exoplanet ID") int id) {
        return "Info for " + id;
    }
}
