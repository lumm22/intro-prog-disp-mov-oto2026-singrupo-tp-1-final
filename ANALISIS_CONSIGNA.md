# Análisis de la consigna

## Interpretación requisito por requisito

1. **Registro de mascotas:** formulario con exactamente los cinco datos indicados. Edad y peso se validan como números.
2. **Formulario de ingreso:** visible al inicio de la pantalla.
3. **Lista debajo del formulario:** se integra en la misma `LazyColumn` para garantizar el orden y un desplazamiento fluido.
4. **LazyColumn:** contenedor vertical obligatorio para mascotas.
5. **Nombre destacado:** se muestra con tipografía `titleLarge` y negrita.
6. **LazyRow:** muestra especie, raza, edad y peso como chips horizontales.
7. **Eliminar:** cada tarjeta tiene un botón inferior que elimina solamente ese registro.
8. **Tema Material Theme Builder:** se implementa una paleta Material 3 personalizada equivalente a una exportación de Theme Builder.
9. **Claro y oscuro:** se eligen automáticamente según el modo del sistema.
10. **Kotlin y Compose:** toda la UI y lógica están escritas en Kotlin con Jetpack Compose.
11. **Documentación:** README con estructura, entorno, ejecución, dependencias y checklist.

## Ambigüedades detectadas

- El encabezado dice “Registro de Productos”, pero el objetivo y todos los requisitos describen mascotas. Se toma **mascotas** como alcance correcto.
- No se especifica persistencia. Se conserva la lista en memoria durante la ejecución; no se agrega Room ni almacenamiento.
- No se definen límites para edad y peso. Se aplican validaciones razonables: edad 0–100 y peso mayor que 0 hasta 1000 kg.
- No se solicita selector manual de tema. La app respeta el modo claro/oscuro del sistema.
- No se proporciona número de grupo ni usuario de GitHub; quedan marcadores para reemplazar antes de publicar.

## Criterios de evaluación cubiertos

- Funcionalidad completa, `LazyColumn` y `LazyRow`.
- Diseño atractivo y responsivo con Material 3.
- Tema claro y oscuro.
- Eliminación por mascota.
- Separación de modelo, estado, validación, ViewModel, pantalla, componentes y tema.
