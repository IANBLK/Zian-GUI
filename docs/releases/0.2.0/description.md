# Zian GUI

Your server's most-used commands in one configurable in-game menu. / Los comandos más usados del servidor en un menú configurable dentro del juego.

## 📖 Guide / Guía

**Full guide with installation, commands, permissions and configuration:** [English](https://ianblk.github.io/Zian-Docs/en/gui/) · [Español](https://ianblk.github.io/Zian-Docs/gui/)

All Zian mods: [ianblk.github.io/Zian-Docs/en](https://ianblk.github.io/Zian-Docs/en/) · [ianblk.github.io/Zian-Docs](https://ianblk.github.io/Zian-Docs/)

## What it does

- Open the menu with the configurable **Z** key or `/ZianGui`. Each button has a name, an item icon, a command and the permissions needed to use it.
- When a button is pressed, the server runs the command **as if the player had typed it**, so each command's own permissions still apply.
- Administrators edit menus **in game** with `/ZianGui edit` (add, rename, reorder or remove buttons) or by hand in JSON files. Menu files from a future version are rejected without being overwritten.
- Buttons without permission appear locked and say which requirement is missing. Pages and layouts adapt to different GUI scales.
- Zian GUI does not ship the features it links to: buttons can point to other Zian mods, to plugins or to vanilla commands.
- Editing and reloading menus require OP level 4; LuckPerms wildcards do not grant them.

## Requirements

Install the **same version on client and server** (they use network messages that must match):

| | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.268 (21.1.228 or newer 21.1, not 21.2) |
| Java | 21 |

Zian GUI does **not** need Zian Core. Other Zian mods and plugins are optional targets for your buttons.

**Language notice:** client, server and network texts are translatable; button names written by the administrator are never translated.

## Español

- Abre el menú con la tecla **Z** (configurable) o `/ZianGui`. Cada botón tiene nombre, icono, comando y permisos; al pulsarlo, el servidor ejecuta el comando **como si lo escribiera el jugador**.
- Los administradores editan los menús **en el juego** con `/ZianGui edit`. Los botones sin permiso salen bloqueados y dicen qué falta.
- Editar y recargar menús exige OP 4; los comodines de LuckPerms no lo conceden.
- Requisitos: Minecraft 1.21.1, NeoForge 21.1.268 y Java 21, **la misma versión en cliente y servidor**. No necesita Zian Core.
- **Guía completa:** [ianblk.github.io/Zian-Docs/gui](https://ianblk.github.io/Zian-Docs/gui/)

Minecraft 1.21.1 · NeoForge · Java 21. Install the same mod version on client and server. Back up your world before upgrading; replace the old JAR instead of keeping both copies.
