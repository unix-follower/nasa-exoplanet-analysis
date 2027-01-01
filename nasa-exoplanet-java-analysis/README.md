# NASA exoplanet Java analysis
## Commands cheat-sheet
```bash
./gradlew dependencies --configuration runtimeClasspath
./gradlew clean build copyDependencies
ls ~/.gradle/caches/modules-2/files-2.1/
```

## LLM
### MCP
#### Inspector
Server ID=nasaExoplanetAnalysis

Transport=streamable-http

URL=http://localhost:8080/mcp

#### Qwen
_Add manually_:
```shell
qwen mcp add --transport http nasaExoplanetAnalysis http://localhost:8080/mcp
```
