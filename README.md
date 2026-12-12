# GPU Watch - Catálogo y Seguimiento de Precios de GPUs

Aplicación móvil nativa desarrollada en **Kotlin** y **Jetpack Compose** (Material Design 3) para consultar los precios de alquiler de GPUs para computación en la nube, guardar las favoritas y marcar cuáles se quieren seguir.

---

## 👨‍💻 Datos del Proyecto y Autoría

- **Asignatura**: Aplicaciones Móviles
- **Institución**: Universidad del Valle (2026-2)
- **Docente**: Luz Carime Lucumí Hernández
- **Autor / Estudiante**: [completar nombre]
- **Enlace de Entrega / APK**: `proyecto_desarrollo_movil.zip` (APK generado en la raíz / carpeta release)

---

## 📱 Capturas de Pantalla

| Catálogo Inicial | Catálogo con Favoritas | Mis Favoritas |
| :---: | :---: | :---: |
| ![Catálogo Inicial](screenshots/catalogo_sin_archivos_marcados_como_favoritos.jpeg) | ![Catálogo con Favoritas](screenshots/catalogo_con_favoritos.jpeg) | ![Mis Favoritas](screenshots/Mis_favoritos.jpeg) |

| Detalle de GPU Seleccionada | Seguimiento de Precio Activo |
| :---: | :---: |
| ![Detalle de GPU](screenshots/vista_de_la_vram_selecionada.jpeg) | ![Seguimiento de Precio](screenshots/vista_de_Vram_con_seguimiento_de_precio.jpeg) |

---

## 🎯 Problema, Usuario y Objetivo

- **Problema**: Los precios de GPUs en la nube varían mucho entre proveedores, lo que dificulta encontrar la opción más económica sin revisar manualmente múltiples sitios web.
- **Usuario Objetivo**: Estudiantes, desarrolladores independientes e investigadores que alquilan GPUs por horas para entrenar modelos de Inteligencia Artificial o ejecutar cargas de cómputo intensivo.
- **Objetivo**: Proveer una herramienta ligera que centralice los precios publicados, permita guardar opciones favoritas para consultarlas sin conexión y registrar cuáles GPU se quieren seguir.

---

## 🚀 Funcionalidades Principales

1. **Catálogo de GPUs**: Consulta especificaciones de VRAM y rango de precios bajo demanda (mínimo, mediana, máximo) por GPU-hora, con estados de carga, vacío y error con reintento.
2. **Detalle con Ofertas por Proveedor**: Muestra el desglose de precios, la opción más barata y las ofertas de varios proveedores.
3. **Gestión de Favoritas**: Permite marcar GPUs, que se guardan en Room Database y se pueden consultar sin conexión a internet.
4. **Seguimiento de Precio**: Interruptor (Switch) en el detalle que registra qué GPU quiere seguir el usuario. La decisión se valida con una regla de negocio y se conserva al cerrar y reabrir la app.

---

## ⚖️ Reglas de Negocio

- **Regla de Habilitación de Seguimiento**: El seguimiento de precio **solo se puede activar si la GPU está previamente guardada en favoritas**. Si se intenta activar en una GPU no favorita, la acción se bloquea (`TrackingRules.canEnableTracking()`) y se muestra un mensaje informativo en pantalla.
- **Regla de Desactivación**: Si el usuario quita una GPU de sus favoritas cuando tenía el seguimiento activo, el seguimiento se desactiva automáticamente y se avisa al usuario.

---

## 🌐 Fuente de Datos y Atribución

- **API REST Externa**: [Hundredth Run Compute Buyer Desk](https://hundredthrun-compute-desk.pages.dev/api/v1/)
  - Base URL: `https://hundredthrun-compute-desk.pages.dev/api/v1/`
  - Endpoints: `gpus.json` (catálogo general) y `prices.json` (ofertas por proveedor).
  - Autenticación: Sin API Key.
  - Licencia: Creative Commons Attribution 4.0 International (CC BY 4.0).
  - Atribución: *"Hundredth Run Compute Buyer Desk, https://hundredthrun-compute-desk.pages.dev/"*.
  - **Aviso importante**: Los precios son informativos y no constituyen cotizaciones garantizadas. La fuente se actualiza aproximadamente una vez por semana. La app muestra la fecha de la última consulta.

---

## 🛠️ Arquitectura y Tecnologías

La aplicación sigue una arquitectura por capas con MVVM y el patrón Repository:
- **Capa UI**: Jetpack Compose (Material Design 3) + ViewModels (`CatalogViewModel`, `DetailViewModel`) + Navigation Compose.
- **Capa Dominio**: Modelos puros (`Gpu`, `PriceRow`) y la regla de negocio (`TrackingRules`).
- **Capa Datos**: Repositorio híbrido (`GpuRepository`).
  - **Remoto**: API REST consumida con Retrofit 2.11.0 + Gson.
  - **Local**: Room Database 2.7.2 (`AppDatabase` singleton, `FavoriteGpuDao`, `FavoriteGpuEntity`) procesado con KSP.
- **¿Qué viene de cada fuente?**: El catálogo y los precios vienen de la API (el catálogo completo no se guarda). Las favoritas, el estado de seguimiento y una copia de los datos de esas GPU se guardan en Room, por eso la pantalla de favoritas funciona sin conexión.
- **¿Por qué Room en lugar de DataStore?**: Porque la información guardada consiste en entidades estructuradas asociadas a cada GPU (slug, precios, estado de seguimiento) y no en simples preferencias clave-valor.

---

## 📂 Estructura de Archivos del Proyecto

| Archivo | Responsabilidad |
| :--- | :--- |
| `MainActivity.kt` | Punto de entrada. Aplica el tema y monta la navegación Compose. |
| `domain/model/Gpu.kt` | Modelo de dominio para GPUs y ofertas bajo demanda. |
| `domain/model/PriceRow.kt` | Modelo de dominio para filas de precios por proveedor. |
| `domain/model/SampleGpus.kt` | Datos de ejemplo para Previews de Compose. |
| `domain/rules/TrackingRules.kt` | Regla de negocio pura para validar la activación del seguimiento. |
| `data/remote/GpuApi.kt` | Interfaz Retrofit para los endpoints `gpus.json` y `prices.json`. |
| `data/remote/NetworkModule.kt` | Instancia única de Retrofit y OkHttpClient. |
| `data/remote/dto/Dtos.kt` | Data Transfer Objects y mapeadores `toDomain()`. |
| `data/local/FavoriteGpuEntity.kt` | Entidad Room (`favorite_gpu`) y conversiones `toEntity()` / `toGpu()`. |
| `data/local/FavoriteGpuDao.kt` | DAO de Room con `Flow` observable y consultas. |
| `data/local/AppDatabase.kt` | Base de datos Room con patrón singleton (`gpuwatch.db`). |
| `data/repository/GpuRepository.kt` | Repositorio híbrido: coordina la API y Room. |
| `data/repository/ErrorMessages.kt` | Traducción de excepciones (`IOException`, `HttpException`) a mensajes legibles. |
| `ui/AppViewModelProvider.kt` | Fábrica para crear los ViewModels inyectando el repositorio. |
| `ui/catalog/CatalogScreen.kt` | Pantalla del catálogo de GPUs. |
| `ui/catalog/CatalogUiState.kt` | Estados de la UI del catálogo (Loading, Success, Empty, Error). |
| `ui/catalog/CatalogViewModel.kt` | Estado del catálogo, favoritas y seguimiento; aplica la regla de negocio. |
| `ui/detail/DetailScreen.kt` | Pantalla de detalle: precios, ofertas por proveedor, favorita y seguimiento. |
| `ui/detail/DetailUiState.kt` | Estados de las ofertas por proveedor (`PricesUiState`). |
| `ui/detail/DetailViewModel.kt` | Carga las ofertas por proveedor de la GPU abierta. |
| `ui/favorites/FavoritesScreen.kt` | Pantalla de GPU favoritas guardadas, disponible sin conexión. |
| `ui/navigation/Routes.kt` | Definición de rutas y del patrón `detail/{slug}`. |
| `ui/navigation/AppNavHost.kt` | Grafo de navegación Compose y mensajes (Snackbar). |
| `ui/components/GpuCard.kt` | Tarjeta reutilizable para una GPU. |
| `ui/components/LoadingView.kt` | Vista de carga. |
| `ui/components/EmptyView.kt` | Vista para listas vacías. |
| `ui/components/ErrorView.kt` | Vista de error con botón de reintento. |
| `ui/components/AttributionFooter.kt` | Fecha de consulta, aviso de precios y atribución CC BY 4.0. |

---

## 📲 Capacidad del Dispositivo y Trabajo Diferido

Estos dos requisitos **no están integrados en la versión entregada**.

- **Qué se planteó**: notificaciones locales para avisar cuando cambie el precio de una GPU en seguimiento (solicitando el permiso `POST_NOTIFICATIONS` en Android 13+ con una explicación previa) y una tarea periódica de WorkManager, cada 24 horas y con red conectada, que compararía el precio actual con el guardado. La fuente se actualiza cerca de una vez por semana, por lo que no se planteó monitoreo en tiempo real.
- **Por qué no está**: al integrarlas el proyecto dejó de compilar, así que se entrega la versión estable anterior, sin esos componentes.
- **Qué quedó preparado**: la app ya guarda en Room qué GPU están en seguimiento y su precio de referencia, que es la base sobre la que se construiría esa verificación.

---

## 💻 Requisitos y Ejecución

- **Herramienta**: Android Studio (Ladybug o posterior).
- **Entorno**: JDK 17 o JDK 21 (incluido en Android Studio).
- **SDK**: `minSdk = 26`, `targetSdk = 35`, `compileSdk = release(37)`.
- **Pasos para ejecutar**:
  1. Abrir la carpeta raíz del proyecto en Android Studio.
  2. Esperar a que el **Sync de Gradle** finalice.
  3. Seleccionar el módulo `app` y un emulador/dispositivo físico con Android 8.0+ (API 26+) con internet.
  4. Hacer clic en **Run (▶)**. No requiere claves de API ni credenciales.

---

## 🧪 Pasos para Probar el Recorrido Completo

1. **Abrir la app**: se observa el catálogo cargado con datos reales de la API.
2. **Probar la regla de negocio (bloqueo)**: entrar a una GPU no favorita y activar el switch de seguimiento. Se muestra un mensaje indicando que debe ser favorita primero y el switch no cambia.
3. **Marcar favorita y activar seguimiento**: tocar el corazón (o "Marcar como favorita") y luego activar el switch. El texto cambia a "Seguimiento de precio activo".
4. **Desactivación automática**: quitar la GPU de favoritas mientras tenía el seguimiento activo; el seguimiento se desactiva y la app avisa.
5. **Persistencia**: cerrar la app por completo y reabrirla; las favoritas y el seguimiento se conservan.
6. **Modo avión (sin conexión)**: el catálogo muestra una pantalla de error con botón "Reintentar", pero "Favoritas" sigue funcionando con los datos guardados en Room. Al volver la conexión, "Reintentar" recarga el catálogo.
7. **Pruebas unitarias**: abrir `app/src/test/java/.../domain/rules/`, ejecutar `TrackingRulesTest` (2 pruebas). También con `./gradlew test`.

---

## ⛔ Límites del Alcance

- Sin notificaciones locales ni verificación periódica con WorkManager en esta versión.
- Sin datos en tiempo real (la fuente se actualiza ~1 vez por semana).
- Sin historial gráfico de precios anteriores.
- Sin inicio de sesión, cuentas de usuario ni sincronización en la nube.
- Sin notificaciones push remotas (Firebase FCM).
- Sin reservas ni compra de GPUs dentro de la app.
- El catálogo completo no se guarda sin conexión; solo las favoritas.
- La estimación de VRAM de `models.json` queda como funcionalidad opcional no implementada.
