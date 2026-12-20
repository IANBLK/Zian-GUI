# Zian GUI

**Requires Zian Core** (`ziancore`) on client and server. / **Requiere Zian Core** en cliente y servidor.

**Language notice:** The current in-game interface, preset dialogues and administrator messages are primarily Spanish. English localization is incomplete. The English guide explains the controls and includes their Spanish button names. Changing Minecraft to English does not translate administrator-written NPC names, dialogues or configuration text.

[English user and administrator guide](https://github.com/IANBLK/Zian-GUI/blob/main/docs/GUIDE.md) · [Guía en español](https://github.com/IANBLK/Zian-GUI/blob/main/docs/GUIA_ES.md)

Bring server commands together in a compact, configurable native menu.

Open the main menu with the configurable Z shortcut or /ZianGui. Administrators use /ZianGui edit to add, rename, reorder or remove buttons and configure item icons, commands and permissions.

Responsive layouts and pagination adapt the menu to different GUI scales. Actions run through server-side permission checks while preserving the player's identity.

Default shortcuts can open installed Zian features or commands from other mods/plugins. Zian GUI does not supply those features itself: configure or remove unavailable shortcuts.

Install on client and server with Minecraft 1.21.1, Java 21 and NeoForge 21.1.x. Other Zian mods and plugins are optional integrations. Existing key assignments can persist after updates; check Controls if needed.

## Español

Reúna comandos en un menú nativo con botones, iconos y permisos configurables. Abra con Z o /ZianGui y edite con /ZianGui edit. Incluye paginación y adaptación a la escala. Puede cambiar o quitar accesos a mods o plugins.

## Latest update — 0.2.0

Menus now carry a `formatVersion`; menu files from a future version are rejected without being overwritten. `zian.gui.edit` and reload require OP level 4 (LuckPerms wildcards no longer grant them), and holders of reload are warned on login if menus failed to load. The example menu requires `ziangts.use`, and the public-permission warning names the real roots. All client, server and network texts are translatable; editor layout fixes. Network protocol 5: update both sides. Review fixes included.

Requires **Zian Core** (`ziancore`) on client and server: it provides the SQLite driver, so the jar is much smaller. Built for NeoForge 21.1.268 with updated dependencies.

## Novedades — Español

Los menús llevan `formatVersion` y los archivos de una versión futura se rechazan sin pisarlos. `zian.gui.edit` y reload exigen OP 4 (los comodines de LuckPerms ya no los conceden) y quien tenga reload recibe un aviso al entrar si algún menú falló al cargar. El menú de ejemplo pide `ziangts.use` y el aviso de permisos públicos nombra las raíces reales. Todos los textos de cliente, servidor y red son traducibles; correcciones del editor. Protocolo de red 5: actualiza cliente y servidor. Incluye las correcciones de la revisión.

Requiere **Zian Core** (`ziancore`) en cliente y servidor: aporta el driver SQLite y el jar pesa mucho menos. Compilado para NeoForge 21.1.268 con dependencias actualizadas.

Minecraft 1.21.1 · NeoForge · Java 21. Install the same mod version on client and server. Back up your world before upgrading; replace the old JAR instead of keeping both copies.
