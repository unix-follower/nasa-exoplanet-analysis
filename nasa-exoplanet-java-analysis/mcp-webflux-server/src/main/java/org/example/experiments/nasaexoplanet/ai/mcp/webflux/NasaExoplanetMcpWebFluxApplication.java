package org.example.experiments.nasaexoplanet.ai.mcp.webflux;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NasaExoplanetMcpWebFluxApplication {
    private NasaExoplanetMcpWebFluxApplication() {
    }

    static void main(String[] args) {
        SpringApplication.run(NasaExoplanetMcpWebFluxApplication.class, args);
    }
}
