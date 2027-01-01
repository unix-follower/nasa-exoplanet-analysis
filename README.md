# NASA exoplanet analysis

## Setup
⚠️ Execute at repo root location.

Delete symlink.
```bash
ls -ld data
unlink data
```
⚠️ Assume the data is in the separate git repo.
```bash
ln -s $HOME/experiments-data data
```

## Data source
[Data downloaded from NASA exoplanet archive website](http://exoplanetarchive.ipac.caltech.edu)

## LLM
### MCP
[Inspector quickstart](https://modelcontextprotocol.io/docs/2026-07-28/tools/inspector#quickstart)
```bash
npx @modelcontextprotocol/inspector
```
