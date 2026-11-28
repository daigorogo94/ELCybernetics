# Arquitectura

El plugin Paper es fuente de verdad. Los paquetes Java y Bedrock son capas de presentación. Geyser traduce protocolo Bedrock pero no ejecuta Behavior Packs/Script API en Paper.

La identidad se gestiona con UUID Java y XUID Floodgate enlazados explícitamente. No enlazar por nombre.

Comenzar con SQLite tras interfaces que permitan MariaDB. Operaciones de instalación y retirada atómicas e idempotentes.

Los objetos requieren serial único y firma; secreto HMAC no se guarda en Git.

BITS, MMOCore y Vault mediante adaptadores opcionales con APIs verificadas.

No renderizar prótesis permanentemente sobre jugadores.
