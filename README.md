# Trabajo Práctico Final - Registro de Mascotas

Aplicación Android desarrollada en **Kotlin** y **Jetpack Compose** para registrar y eliminar mascotas de una veterinaria o refugio.

> Antes de publicar, reemplazar `singrupo` en el nombre del repositorio por el número real del grupo:
> `intro-prog-disp-mov-oto2026-[nro-grupo]-tp-1-final`

## Funcionalidades

- Formulario para registrar nombre, especie, raza, edad y peso.
- Validación de campos obligatorios y valores numéricos.
- Lista vertical implementada con `LazyColumn`, ubicada debajo del formulario.
- Nombre de cada mascota destacado en la parte superior de su tarjeta.
- Datos restantes presentados horizontalmente con `LazyRow`.
- Botón **Eliminar** en cada mascota.
- Tema Material 3 personalizado con modo claro y oscuro automático.
- Diseño adaptable, accesible y compatible desde Android 7.0 (API 24).

## Tecnologías

- Kotlin 2.2.21
- Jetpack Compose + Material 3
- Android Gradle Plugin 8.13.2
- Gradle 8.13
- compileSdk / targetSdk 36
- JDK 17 recomendado

## Estructura

```text
app/src/main/java/com/example/registrodemascotas/
├── MainActivity.kt                    # Punto de entrada y conexión con ViewModel
├── data/model/
│   └── Mascota.kt                     # Modelo de dominio
└── ui/
    ├── components/
    │   ├── MascotaForm.kt             # Formulario y campos validados
    │   └── MascotaItem.kt             # Tarjeta con LazyRow y botón eliminar
    ├── screens/
    │   └── MascotasScreen.kt          # Pantalla principal con LazyColumn
    ├── theme/
    │   ├── Color.kt                   # Paletas clara y oscura
    │   ├── Theme.kt                   # Tema Material 3
    │   └── Type.kt                    # Tipografía
    └── viewmodel/
        ├── MascotaValidator.kt        # Reglas de validación
        ├── MascotasUiState.kt         # Estado inmutable de UI
        └── MascotasViewModel.kt       # Lógica de registro y eliminación
```

## Configuración del entorno

1. Instalar Android Studio compatible con AGP 8.13.x.
2. Instalar Android SDK Platform 36 desde **SDK Manager**.
3. Configurar Gradle JDK en versión 17.
4. Clonar el repositorio.
5. Abrir la carpeta raíz en Android Studio.
6. Esperar la sincronización de Gradle.

## Ejecución

1. Crear o iniciar un emulador con API 24 o superior, o conectar un dispositivo Android.
2. Seleccionar la configuración `app`.
3. Presionar **Run**.

Para compilar desde Android Studio, use **Build > Make Project** y para las pruebas **Run > Run Tests**. El Gradle Wrapper puede generarse desde Android Studio antes del primer commit si la institución exige incluirlo.

## Decisiones de implementación

- Se utiliza una única `LazyColumn` para mantener el formulario arriba y la lista debajo, evitando scrolls verticales anidados.
- Cada elemento usa una `LazyRow` para especie, raza, edad y peso, tal como exige la consigna.
- El estado reside en un `ViewModel`, por lo que sobrevive a cambios de configuración.
- Los datos son temporales en memoria porque la consigna no solicita base de datos ni persistencia.
- El tema claro/oscuro sigue la configuración del sistema.
- No se agregaron edición, búsqueda, imágenes ni almacenamiento porque no fueron solicitados.

## Pruebas

`MascotaValidatorTest` cubre:

- formulario válido;
- formulario vacío;
- edad y peso inválidos.

## Commits sugeridos

```text
chore: initialize Android project with Jetpack Compose
feat: add pet model and UI state
feat: implement validated pet registration form
feat: render pets with LazyColumn and LazyRow
feat: add individual pet deletion
feat: implement custom light and dark Material theme
test: add form validation unit tests
docs: complete project README and delivery checklist
```

## Ramas recomendadas

Para un TP pequeño, `main` más ramas breves por funcionalidad es suficiente:

- `main`: versión estable y entregable.
- `feature/registro-mascotas`
- `feature/lista-eliminacion`
- `feature/tema-material`
- `docs/readme`

Cada rama debe integrarse mediante Pull Request antes de la entrega.

## Checklist de la consigna

| Requisito solicitado por el profesor | Estado |
|---|---|
| Registro con nombre, especie, raza, edad y peso | ✅ Cumplido |
| Formulario de ingreso | ✅ Cumplido |
| Lista vertical debajo del formulario | ✅ Cumplido |
| Lista construida con LazyColumn | ✅ Cumplido |
| Nombre destacado en la parte superior | ✅ Cumplido |
| Demás datos mostrados en LazyRow | ✅ Cumplido |
| Botón eliminar en la parte inferior de cada ítem | ✅ Cumplido |
| Eliminación individual | ✅ Cumplido |
| Tema personalizado Material | ✅ Cumplido |
| Tema claro | ✅ Cumplido |
| Tema oscuro | ✅ Cumplido |
| Kotlin | ✅ Cumplido |
| Jetpack Compose | ✅ Cumplido |
| Código limpio y organizado | ✅ Cumplido |
| Documentación de estructura y ejecución | ✅ Cumplido |

## Entrega

La plataforma solicita responder únicamente con la URL del repositorio. Luego de subir el proyecto, entregar una URL con este formato:

```text
https://github.com/USUARIO/intro-prog-disp-mov-oto2026-singrupo-tp-1-final
```
