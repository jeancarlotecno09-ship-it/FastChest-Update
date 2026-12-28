# FastChest Update — contexto del proyecto

Port no oficial del mod **FastChest** de Domi (MIT) a versiones recientes de Minecraft.
Publicado en Modrinth como **FastChest Update**. Original: https://github.com/FakeDomi/FastChest

Que hace: reemplaza el renderizador 3D animado de los cofres por modelos de bloque
estaticos, para ganar FPS en salas con muchos cofres. Solo cliente.

## Estado

| Dato | Valor |
|---|---|
| Version en desarrollo | 1.12+26.4.1 |
| Ultima publicada | 1.11+26.4 |
| Rama de trabajo | una por version de MC (ej. `26.4`), luego merge a `main` |
| Licencia | MIT, con credito a Domi en descripcion y README |

## Toolchain

- **Java 25**, Eclipse Adoptium: `C:\Program Files\Eclipse Adoptium\jdk-25.0.2.10-hotspot`
- **Terminal: Git Bash.** Exportar JAVA_HOME en cada sesion:
  `export JAVA_HOME="/c/Program Files/Eclipse Adoptium/jdk-25.0.2.10-hotspot"`
- Gradle wrapper 9.9.3 + Fabric Loom 1.20.0-alpha.37, `loom.officialMojangMappings()`
- Editor: VS Code

## Comandos

```bash
./gradlew build                 # compila y empaqueta en build/libs/
./gradlew runClient             # lanza el cliente para probar
find src -type f | sort         # revisar estructura cuando hay dudas
```

No correr `./gradlew clean` salvo que haga falta de verdad.

## Estructura

```
src/main/java/re/domi/fastchest/
  FastChestClient.java              # ClientModInitializer: keybind F6 que abre la config
  config/Config.java                # lee/escribe config/fast-chest.properties
  config/ConfigScreen.java          # pantalla de ajustes (toggles por tipo de cofre)
  config/ModMenuImpl.java           # integracion opcional con Mod Menu
  mixin/BlockEntityRenderManagerMixin.java  # cancela tryExtractRenderState del cofre
  mixin/ChestBlockMixin.java        # getRenderShape -> INVISIBLE segun config
  mixin/EnderChestBlockMixin.java   # idem para el cofre del Ender
src/main/resources/
  fabric.mod.json                   # version usa ${version}, NO editarla a mano
  fastchest.mixins.json
  assets/fastchest/lang/{en_us,es_es}.json
  assets/minecraft/blockstates|models/   # modelos estaticos que sustituyen a los vanilla
```

Tipos de cofre soportados: normal, trampa, cobre (todas las oxidaciones) y Ender.
Cada uno con su toggle, mas un toggle global.

## Reglas aprendidas (no repetir errores)

1. **Verificar contra el jar de Minecraft antes de tocar un mixin.** El jar remapeado
   esta en `.gradle/loom-cache/minecraftMaven/net/minecraft/minecraft-merged-*/<ver>/`.
   Usar `unzip` + `javap -c -p` para confirmar firmas reales antes de cambiar un target.
2. **Los tipos de parametro del mixin deben ser exactos.** Usar `Object` en vez del tipo
   real provoca `InvalidInjectionException` en runtime, no en compilacion.
3. **No quitar el ticker de los cofres.** Un `getTicker` que devuelve null deja el cofre
   sin animacion de tapa hasta recargar el chunk; el ticker solo se crea al cargar.
4. **Aplicar cambios de config al instante** con `mc.levelExtractor.allChanged()`, llamado
   tanto desde `onClose()` (ESC) como desde el boton Done. Si solo esta en uno de los dos,
   la mitad de los cierres no aplica nada.
5. **Gradle wrapper: editar `gradle/wrapper/gradle-wrapper.properties` a mano.** No usar
   `./gradlew wrapper --gradle-version`, porque el Gradle viejo no resuelve el Loom nuevo.
6. **Loom moderno exige Gradle reciente** (1.20.x pide Gradle >= 9.9). El error lo dice.
7. **Teclas: usar `InputConstants.KEY_*` de Mojang, no GLFW.** `org.lwjgl.glfw` no esta en
   el classpath de compilacion, y desde 26.4 los codigos de Mojang son otros (F6 = 63).
8. Antes de compilar, confirmar que los archivos estan guardados.

### Advertencias "Duplicate sprite" en el log

Al arrancar salen avisos `Duplicate sprite minecraft:entity/chest/... This will be rejected
in a future version`. Son conocidos y hoy no rompen nada:

- El mod mete `entity/chest` en el atlas `blocks` (`assets/minecraft/atlases/blocks.json`)
  porque los modelos estaticos usan esas texturas, mientras vanilla las tiene en el atlas `chest`.
- Es inherente al diseno del mod, tambien al original de Domi. No es un fallo del port.
- Minecraft avisa que lo rechazara en una version futura: revisarlo en cada actualizacion.

### Renombres de API por version

| Antes | Ahora |
|---|---|
| `KeyBindingHelper` | `KeyMappingHelper` |
| `setScreen()` | `setScreenAndShow()` |
| `GuiGraphics` | `GuiGraphicsExtractor` |
| `drawCenteredString` | `centeredText()` |
| `displayClientMessage()` | `sendOverlayMessage()` |
| `Screen.extractRenderState(ctx, mouseX, mouseY, delta)` | `extractRenderState(ctx)` (26.4) |

## Actualizar a una version nueva de Minecraft

1. `git checkout -b <version>`
2. En `gradle.properties`: `minecraft_version`, `loader_version`, `fabric_version`,
   `mod_version` (formato `X.Y+<mcversion>`). Datos reales en meta.fabricmc.net y Modrinth.
3. En `fabric.mod.json`: `fabricloader` y `minecraft` en `depends`. Dejar `minecraft` en la
   menor version compatible (ej. `>=26.4`) para que un solo jar sirva para 26.4 y 26.4.1.
4. `./gradlew build` y arreglar lo que salga, verificando firmas contra el jar de MC.
5. Probar en el juego: F6 abre la config, cambiar toggles, revisar los 4 tipos de cofre y
   que la animacion de tapa vuelva al desactivar la simplificacion.
6. Copiar el jar a `releases/` y a la carpeta de mods de prueba.

## Convenciones de git

- Commits convencionales: `feat:`, `fix:`, `chore:`, `docs:`
- Tags con formato `version+mcversion`, ej. `1.12+26.4.1`
- Un repositorio por mod
- Si la lista de tags sale vacia al crear el release en GitHub, crearlo desde la pagina
  `/tags` con el desplegable "Create release"

## Publicar en Modrinth

- Canal Release, loader Fabric, versiones de juego que soporte el jar
- Dependencias: Fabric API requerida, Mod Menu opcional
- Changelog y descripcion **en ingles** (regla 2.2 de contenido de Modrinth)
- Mantener la atribucion a Domi y la licencia MIT visibles
- Subir solo el jar normal, nunca el `-sources.jar`
