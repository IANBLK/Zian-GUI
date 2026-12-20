# Zian GUI 0.2.0 — 2026-12-19

Menus now carry a `formatVersion`; menu files from a future version are rejected without being overwritten. `zian.gui.edit` and reload require OP level 4 (LuckPerms wildcards no longer grant them), and holders of reload are warned on login if menus failed to load. The example menu requires `ziangts.use`, and the public-permission warning names the real roots. All client, server and network texts are translatable; editor layout fixes. Network protocol 5: update both sides. Review fixes included.

Requires **Zian Core** (`ziancore`) on client and server: it provides the SQLite driver, so the jar is much smaller. Built for NeoForge 21.1.268 with updated dependencies.

## Español

Los menús llevan `formatVersion` y los archivos de una versión futura se rechazan sin pisarlos. `zian.gui.edit` y reload exigen OP 4 (los comodines de LuckPerms ya no los conceden) y quien tenga reload recibe un aviso al entrar si algún menú falló al cargar. El menú de ejemplo pide `ziangts.use` y el aviso de permisos públicos nombra las raíces reales. Todos los textos de cliente, servidor y red son traducibles; correcciones del editor. Protocolo de red 5: actualiza cliente y servidor. Incluye las correcciones de la revisión.

Requiere **Zian Core** (`ziancore`) en cliente y servidor: aporta el driver SQLite y el jar pesa mucho menos. Compilado para NeoForge 21.1.268 con dependencias actualizadas.

## Installation / Instalación

Minecraft 1.21.1 · NeoForge 21.1.268 · Java 21. Install the same mod version on client and server, together with Zian Core (required on both sides). Back up your world before upgrading; replace the old JAR instead of keeping both copies.

Instala la misma versión en cliente y servidor, junto con Zian Core (obligatorio en ambos). Haz copia del mundo antes de actualizar; sustituye el JAR antiguo en vez de conservar ambos.

---

# Zian GUI 0.1.1 — 2026-10-19

Buttons now include their borders in the clickable area, use a 150 ms action delay and protect actions with one-use sessions. The editor explains requirements, generates identifiers automatically and preserves navigation. Added /zgui. Update both sides: network protocol 4.

## Español

Los bordes de los botones ya responden al clic, con espera de 150 ms y sesiones de un solo uso. El editor explica requisitos y genera identificadores. Conserva página y navegación; nuevo alias /zgui. Actualiza cliente y servidor juntos.

## Installation / Instalación

Minecraft 1.21.1 · NeoForge · Java 21. Install the same mod version on client and server. Back up your world before upgrading; replace the old JAR instead of keeping both copies.
