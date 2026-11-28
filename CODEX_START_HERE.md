# Encargo inicial para Codex

Lee AGENTS.md y toda la documentación. Inspecciona scaffold y presenta un plan de commits antes de programar.

## Producto
ELCybernetics para Paper 1.21.11. Clientes Java y Bedrock mediante Geyser/Floodgate. Plugin Paper autoritativo. Packs Java/Bedrock nativos para presentación. Progreso compartido cuando UUID Java y XUID Bedrock se enlacen explícitamente. Nunca vincular por nombre.

## Primer hito
1. Catálogo tipado desde shared/catalog/implants.json.
2. Modelo de slots y estado instalado.
3. SQLite con migraciones.
4. Servicio transaccional install/remove.
5. Serial único y firma segura; secreto externo a Git.
6. Pruebas: duplicación, objeto falsificado, slot ocupado, retirada inexistente, doble operación, reinicio, rollback y DB caída.
7. Comandos de diagnóstico; no conceder implantes sin autorización.
8. Documentar instalación en staging y actualizar STATUS.

No implementar todavía efectos de combate. No declarar Bedrock-compatible sin prueba con cliente real a través de la versión fijada de Geyser. No integrar MMOCore/BITS sin verificar las APIs instaladas. No redistribuir assets antes de verificar licencia y avisos.
