# Registro de Propiedades

Trabajo Práctico 1 - Final — 232 Introducción a la Programación para Dispositivos Móviles.

Aplicación Android para registrar propiedades inmobiliarias (venta o alquiler): dirección, tipo,
precio, superficie y número de habitaciones. Permite listar y eliminar las propiedades cargadas.

## Tecnologías

- Kotlin
- Jetpack Compose (Material 3)
- Tema personalizado con soporte de modo claro y oscuro

## Estructura del proyecto

```
app/src/main/java/com/registropropiedades/
├── MainActivity.kt              # Punto de entrada, aplica el tema y monta la pantalla principal
├── model/
│   └── Propiedad.kt             # Modelo de datos de una propiedad
├── ui/
│   ├── PropiedadesScreen.kt     # Pantalla principal: formulario + lista
│   ├── PropiedadesViewModel.kt  # Estado de la lista de propiedades (agregar / eliminar)
│   ├── components/
│   │   ├── FormularioPropiedad.kt  # Formulario de ingreso de datos
│   │   ├── ListaPropiedades.kt     # LazyColumn con las propiedades registradas
│   │   └── PropiedadItem.kt        # Ítem de la lista: dirección + LazyRow de datos + botón eliminar
│   └── theme/
│       ├── Color.kt   # Paleta de colores del tema personalizado (light y dark)
│       ├── Theme.kt   # Definición de los ColorScheme claro/oscuro y del tema de la app
│       └── Type.kt    # Tipografía
```

### Flujo de datos

`PropiedadesViewModel` guarda la lista de propiedades en memoria (`SnapshotStateList`). El
formulario (`FormularioPropiedad`) valida los campos y, al confirmar, llama a
`viewModel.agregarPropiedad(...)`. La lista (`ListaPropiedades`) se recompone automáticamente y
cada `PropiedadItem` puede eliminarse con su propio botón, que llama a
`viewModel.eliminarPropiedad(id)`.

### Tema personalizado

`Color.kt` y `Theme.kt` definen un `ColorScheme` de Material 3 completo (roles primary, secondary,
tertiary, error, surface, etc.) para modo claro y oscuro, generado a partir de una semilla azul.
Para usar otra paleta: generarla en [Material Theme Builder](https://m3.material.io/theme-builder)
y reemplazar los valores hexadecimales en `Color.kt`.

## Cómo ejecutar la aplicación

1. Abrir la carpeta del proyecto con **Android Studio** (Meerkat o superior).
2. Esperar a que sincronice Gradle (usa el wrapper incluido, no requiere instalar Gradle aparte).
3. Conectar un dispositivo Android o iniciar un emulador (API 24+).
4. Ejecutar la configuración `app` (▶️ Run).

También se puede compilar desde la terminal, dentro de la carpeta del proyecto:

```bash
./gradlew assembleDebug
```

El APK resultante queda en `app/build/outputs/apk/debug/`.
