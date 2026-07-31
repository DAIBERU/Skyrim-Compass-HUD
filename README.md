# Skyrim Compass HUD — Forge 1.20.1

Mod de cliente que añade una brújula horizontal en la parte superior de la pantalla, inspirada en la presentación general de las brújulas de RPG como Skyrim, pero dibujada desde cero y sin usar recursos del juego original.

## Funciones

- Barra horizontal superior.
- N, NE, E, SE, S, SO, O y NO.
- Marcas cada 15 grados.
- Desplazamiento suave al girar la cámara.
- Dirección actual en grados.
- Tecla **H** para mostrar u ocultar.
- Solo cliente: se puede usar en servidores sin instalarlo en el servidor.

## Requisitos

- Minecraft 1.20.1
- Forge 47.x
- Java 17 para compilar

## Compilar

Este proyecto está preparado para ForgeGradle. Descarga el MDK oficial de Forge 1.20.1 o usa Gradle 8.x y ejecuta:

```bash
gradle build
```

El JAR aparecerá en:

```text
build/libs/skyrimcompasshud-1.0.0.jar
```

## Desarrollo en IntelliJ

1. Abre esta carpeta como proyecto Gradle.
2. Espera la descarga de dependencias.
3. Ejecuta `genIntellijRuns` si tu IDE no genera las configuraciones automáticamente.
4. Usa la configuración `runClient`.

## Personalización rápida

En `CompassOverlay.java` puedes cambiar:

- `barWidth`: ancho máximo de la brújula.
- `top` y `bottom`: posición y altura.
- `visibleDegrees`: campo angular visible.
- Colores ARGB de fondo, marcas y puntero.
