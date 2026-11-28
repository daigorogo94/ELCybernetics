# ELCybernetics

Sistema de ciberimplantes para Entertainment LAND.

**Estado:** scaffold inicial para Codex, no es release instalable.
Objetivo: Paper 1.21.11, Java 21, clientes Java y Bedrock mediante Geyser/Floodgate.

## Arquitectura
Paper plugin como fuente de verdad. Resource packs Java y Bedrock como presentación nativa. Datapack Java complementario, nunca mantiene un segundo estado. Geyser no ejecuta Behavior Packs ni Script API Bedrock dentro de Paper.

Lee `AGENTS.md` y `CODEX_START_HERE.md` antes de modificar el proyecto.
