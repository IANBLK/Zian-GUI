# Zian-GUI

Pantalla GUI propia (no tipo cofre) con botones personalizables que ejecutan comandos de mods, plugins o vanilla según permisos de LuckPerms. Se instala en servidor **y** cliente. Repo público, licencia MIT. Orientado a Youer 1.21.1.

## Reglas fijas (detalle en la skill `zian-mods`)

- Responde y escribe commits y PRs en español. Un hallazgo = un commit con su número; un lote = una rama (`fix/lote-x`) = un PR. Nunca se toca `main`.
- No reformatear líneas que no cambias. No subir jars. No subir dependencias fuera de ramas `chore/*`.
- No cambiar formatos de datos guardados sin migración. Los ids de registro son intocables.
- Todo subcomando admin lleva `.requires` explícito (en Youer olvidarlo lo abre a todos). Lo nuevo no depende de plugins: debe funcionar en NeoForge puro.
- Texto nuevo en `es_es`, `en_us` y `es_mx` con las mismas claves; el `es_es` existente no cambia.
- Toda función nueva trae su configuración editable dentro del juego (por ahora solo OP).
- No des nada por terminado sin compilar y probar; si no puedes, dilo.
- Pruebas completas con el banco (`D:\Claude\zian\banco`, skill `zian-banco`) antes de pedir prueba o fusión.

## Compilar y probar (Windows)

- `.\gradlew.bat build`. Para gastar menos tokens usa el resumen de la skill `zian-mods` (sección "Cómo gastar pocos tokens").

## Este repo

- Permisos: `zian.gui.edit` y `zian.gui.reload`. Raíz `ZianGui` (`ZianGui.COMMAND_ROOT`) y alias `zgui`; también `zian.gui.open`.
- Es la referencia visual de las GUI de los mods: la paleta única es carbón y oro y el diseño compartido se **copia del diseño actual**, no se inventa uno nuevo.
- Los botones, nombres y acciones los configura el admin: ese texto no se traduce.
