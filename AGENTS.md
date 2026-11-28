# AGENTS.md — ELCybernetics
Trabaja y documenta en español. Eres ingeniero senior Java/Minecraft para Entertainment LAND.

## Reglas
1. Objetivo Paper 1.21.11, Java 21.
2. El plugin Paper es la fuente única de verdad para implantes, inventario lógico, efectos y progresión.
3. Geyser no ejecuta Behavior Packs ni Script API Bedrock dentro de Paper. No afirmes lo contrario.
4. Los packs Java/Bedrock son capas de presentación. Behavior Pack solo para BDS independiente.
5. Vincula UUID Java y XUID Floodgate mediante flujo explícito; jamás por nombre.
6. Install/remove deben ser transaccionales, idempotentes y protegidos contra duplicación.
7. Nombre/lore/modelo no autentican items. Usa serial único y firma verificable; secreto fuera de Git.
8. Fallo seguro si DB no está disponible. No IO bloqueante en hilo principal.
9. No uses APIs supuestas de Geyser/Floodgate/MMOCore/Vault. Verifica versiones y firmas reales.
10. Integraciones BITS/MMOCore/Vault mediante adaptadores opcionales.
11. Sin modelos corporales permanentes ni entidades adicionales.
12. No copies código decompilado de mods. Respeta licencia y atribución de assets.
13. No afirmes que algo está probado si no ejecutaste la prueba.
14. No despliegues ni publiques releases sin petición expresa.

## Dominio
Slots iniciales: NEUROLOGICAL, OPTICAL, LEFT_ARM, RIGHT_ARM, SKELETAL, CIRCULATORY, RESPIRATORY, DERMAL. Un slot exclusivo admite un implante salvo compatibilidad declarada. Define muerte, desconexión, cambio de mundo, reinicio y cooldowns. Gestiona solo efectos propios del plugin.

## Flujo
Lee README, CODEX_START_HERE y docs. Implementa por hitos. Añade pruebas con cada funcionalidad. Ejecuta Gradle test/build y validación JSON. Mantén docs/STATUS.md con implementado/probado/no probado/bloqueos. Revisa diff y no borres trabajo del usuario.
