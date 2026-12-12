# GPU Watch - Catálogo y Seguimiento de Precios de GPUs

Aplicación móvil nativa desarrollada en **Kotlin** y **Jetpack Compose** (Material Design 3) para consultar, comparar y rastrear precios de alquiler de GPUs para computación en la nube en tiempo real.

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

- **Problema**: Los precios de GPUs en la nube varían frecuentemente entre distintos proveedores, lo que dificulta encontrar la opción más económica sin revisar manualmente múltiples sitios web.
- **Usuario Objetivo**: Estudiantes, desarrolladores independientes e investigadores que alquilan GPUs por horas para entrenar modelos de Inteligencia Artificial o ejecutar cargas de cómputo intensivo.
- **Objetivo**: Proveer una herramienta ligera que centralice los precios actuales, permita guardar opciones favoritas para uso sin conexión y notifique al usuario de cambios significativos de precio mediante tareas en segundo plano.

---

## 🚀 Funcionalidades Principales

1. **Catálogo de GPUs**: Consulta especificaciones de VRAM y rango de precios bajo demanda (mínimo, mediana, máximo) por GPU-hora.
2. **Detalle con Ofertas por Proveedor**: Muestra el desglose por proveedor y la opción más barata disponible.
3. **Gestión de Favoritas**: Permite marcar GPUs para persistencia local en Room Database y acceso sin conexión a internet.
4. **Seguimiento de Precio**: Interruptor (Switch) en el detalle para rastrear cambios en el precio mínimo de cada GPU.
5. **Verificación Periódica en Segundo Plano**: Uso de **WorkManager** para revisar precios cada 24 horas.
6. **Notificaciones Locales**: Genera alertas visuales cuando el precio de una GPU en seguimiento varía un 5% o más.

---

## ⚖️ Reglas de Negocio

- **Regla de Habilitación de Seguimiento**: El seguimiento de precio **solo se puede activar si la GPU está previamente guardada en favoritas**. Si se intenta activar en una GPU no favorita, la acción se bloquea (`TrackingRules.canEnableTracking()`) y se muestra un mensaje informativo en pantalla.
- **Regla de Desactivación**: Si el usuario quita una GPU de sus favoritas cuando tenía el seguimiento activo, el seguimiento se desactiva automáticamente y se notifica al usuario.
- **Umbral de Cambio**: Se considera relevante una variación de precio mayor o igual al **5.0%** respecto al precio base de referencia (`PriceChangeDetector.THRESHOLD_PERCENT`).

---

## 🌐 Fuente de Datos y Atribución

- **API REST Externa**: [Hundredth Run Compute Buyer Desk](https://hundredthrun-compute-desk.pages.dev/api/v1/)
  - Base URL: `https://hundredthrun-compute-desk.pages.dev/api/v1/`
  - Endpoints: `gpus.json` (catálogo general) y `prices.json` (ofertas por proveedor).
  - Autenticación: Sin API Key.
  - Licencia: Creative Commons Attribution 4.0 International (CC BY 4.0).
  - Atribución: *"Hundredth Run Compute Buyer Desk, https://hundredthrun-compute-desk.pages.dev/"*.
  - **Aviso importante**: Los precios son informativos y no constituyen cotizaciones garantizadas. La fuente se actualiza aproximadamente una vez por semana.

---

## 🛠️ Arquitectura y Tecnologías

La aplicación sigue Clean Architecture + MVVM + Repository Pattern:
- **Capa UI**: Jetpack Compose (Material Design 3) + ViewModels (`CatalogViewModel`, `DetailViewModel`).
- **Capa Dominio**: Modelos puros (`Gpu`, `PriceRow`, `PriceChange`) y reglas de negocio (`TrackingRules`, `PriceChangeDetector`).
- **Capa Datos**: Repositorio híbrido (`GpuRepository`).
  - **Remoto**: API REST consumida con Retrofit 2.11.0 + Gson.
  - **Local**: Room Database 2.7.2 (`AppDatabase` singleton, `FavoriteGpuDao`, `FavoriteGpuEntity`) procesado con KSP.
- **¿Por qué Room en lugar de DataStore?**: Se utiliza Room porque la información guardada consiste en entidades estructuradas e interrelacionadas asociadas a cada GPU (slug, precios de referencia, estado de seguimiento) que requieren consultas SQL ordenadas.

---

## 📂 Estructura de Archivos del Proyecto

| Archivo | Responsabilidad |
| :--- | :--- |
| `MainActivity.kt` | Punto de entrada. Inicializa canal de notificaciones, programa WorkManager y monta Compose UI. |
| `domain/model/Gpu.kt` | Modelo de dominio para GPUs y ofertas bajo demanda. |
| `domain/model/PriceRow.kt` | Modelo de dominio para filas de precios por proveedor. |
| `domain/model/SampleGpus.kt` | Datos de ejemplo para Previews de Compose. |
| `domain/rules/TrackingRules.kt` | Regla de negocio pura para validar activación de seguimiento. |
| `domain/rules/PriceChangeDetector.kt` | Algoritmo de detección de variaciones de precio mayores al umbral (5%). |
| `data/remote/GpuApi.kt` | Interfaz Retrofit para endpoints `gpus.json` y `prices.json`. |
| `data/remote/NetworkModule.kt` | Singleton cliente Retrofit y OkHttpClient. |
| `data/remote/dto/Dtos.kt` | Data Transfer Objects y mappers `toDomain()`. |
| `data/local/FavoriteGpuEntity.kt` | Entidad Room (`favorite_gpu`) y mappers `toEntity()`/`toGpu()`. |
| `data/local/FavoriteGpuDao.kt` | DAO de Room con Flow observables y consultas. |
| `data/local/AppDatabase.kt` | Base de datos Room singleton (`gpuwatch.db`). |
| `data/repository/GpuRepository.kt` | Repositorio híbrido. Fuente de verdad única y comprobación de precios. |
| `data/repository/ErrorMessages.kt` | Traducción de excepciones (`IOException`, `HttpException`) a mensajes legibles. |
| `notifications/NotificationHelper.kt` | Creación de canal de notificaciones y lanzamiento de alertas locales. |
| `work/PriceCheckWorker.kt` | CoroutineWorker para verificación en segundo plano de cambios de precio. |
| `work/PriceCheckScheduler.kt` | Programador de tareas periódicas (24h) y ejecución manual inmediata. |
| `ui/AppViewModelProvider.kt` | Factory para instanciar ViewModels inyectando el repositorio. |
| `ui/catalog/CatalogScreen.kt` | Pantalla del catálogo de GPUs con TopAppBar y Pull-to-refresh/retry. |
| `ui/catalog/CatalogUiState.kt` | Estados de la UI del catálogo (Loading, Success, Empty, Error). |
| `ui/catalog/CatalogViewModel.kt` | ViewModel del catálogo y gestión de favoritas/seguimiento. |
| `ui/detail/DetailScreen.kt` | Pantalla de detalle de GPU, opciones por proveedor y switch de seguimiento. |
| `ui/detail/DetailUiState.kt` | Estados de la UI de ofertas de precios por proveedor. |
| `ui/detail/DetailViewModel.kt` | ViewModel para carga de precios por proveedor. |
| `ui/favorites/FavoritesScreen.kt` | Pantalla de GPUs favoritas con botones de prueba manual/demo. |
| `ui/navigation/Routes.kt` | Definición de rutas del NavHost. |
| `ui/navigation/AppNavHost.kt` | Grafo de navegación Compose y solicitud modal del permiso `POST_NOTIFICATIONS`. |
| `ui/components/GpuCard.kt` | Tarjeta Compose reutilizable para GPUs. |
| `ui/components/LoadingView.kt` | Vista indicadora de carga. |
| `ui/components/EmptyView.kt` | Vista para catálogo o favoritas vacías. |
| `ui/components/ErrorView.kt` | Vista de errores con botón de reintento. |
| `ui/components/AttributionFooter.kt` | Pie de página con atribución de licencia CC BY 4.0. |

---

## 🔔 Capacidad del Dispositivo y Permisos

- **Notificaciones Locales**: Utiliza `NotificationManagerCompat` en el canal `price_alerts`.
- **Permiso `POST_NOTIFICATIONS`**: En Android 13+ (API 33+), se solicita dinámicamente al activar el seguimiento por primera vez, precedido de un diálogo explicativo (`AlertDialog`).
- **Comportamiento ante rechazo**: Si el usuario deniega el permiso, el seguimiento se guarda en Room de todos modos, pero la app notifica amigablemente que no se enviarán avisos visuales.

---

## ⏱️ Trabajo Diferido con WorkManager

- **`PriceCheckWorker`**: Tarea ejecutada en segundo plano que consulta `gpus.json`, compara los precios actuales con la línea base guardada en Room utilizando `PriceChangeDetector` y genera notificaciones si el cambio supera el 5%.
- **Programación (`PriceCheckScheduler`)**:
  - Tarea periódica cada 24 horas con restricción de red conectada (`NetworkType.CONNECTED`) y política `ExistingPeriodicWorkPolicy.KEEP` para evitar duplicaciones.
  - No realiza monitoreo en tiempo real ni genera consumo excesivo de batería.

---

## 💻 Requisitos y Ejecución

- **Herramienta**: Android Studio (Ladybug o posterior).
- **Entorno**: JDK 17 o JDK 21 (incluido en Android Studio).
- **SDK**: `minSdk = 26`, `targetSdk = 35`, `compileSdk = release(37)`.
- **Pasos para ejecutar**:
  1. Abrir la carpeta raíz del proyecto en Android Studio.
  2. Esperar a que el **Sync de Gradle** finalice.
  3. Seleccionar el módulo `app` y un emulador/dispositivo físico con Android 8.0+ (API 26+).
  4. Hacer clic en **Run (▶)**. No requiere claves de API ni credenciales.

---

## 🧪 Pasos para Probar el Recorrido Completo

1. **Abrir la app**: Se observa el catálogo cargado con datos reales de la API.
2. **Probar Regla de Negocio (Bloqueo)**: Entrar a una GPU no favorita y activar el switch de seguimiento. Se mostrará un Snackbar indicando que debe ser favorita primero.
3. **Marcar Favorita y Activar Seguimiento**: Tocar el corazón para marcar como favorita y luego activar el switch. Aparecerá la explicación del permiso de notificaciones; presionar "Permitir".
4. **Desactivación Automática**: Quitar la GPU de favoritas mientras tenía seguimiento activo; la app desactivará el seguimiento y avisará al usuario.
5. **Persistencia (Cerrar y Reabrir)**: Cerrar la app por completo y reabrirla; las favoritas y el seguimiento se conservan intactos.
6. **Modo Avión (Sin Conexión)**: Activar el Modo Avión. El catálogo mostrará una pantalla de error con botón "Reintentar", pero la pantalla "Mis Favoritas" seguirá funcionando perfectamente con los datos guardados en Room.
7. **Probar Notificación (Demostración y Manual)**:
   - Ir a "Mis Favoritas" con al menos un seguimiento activo.
   - Presionar **"Simular cambio de precio (demo)"**: reduce la línea base un 20% y ejecuta la verificación inmediatamente. Aparecerá la notificación local de cambio de precio.
   - Presionar **"Verificar precios ahora"**: ejecuta la verificación real mediante WorkManager.
8. **Pruebas Unitarias**:
   - Abrir la carpeta `app/src/test/java/.../domain/rules/`.
   - Ejecutar `TrackingRulesTest` (2 pruebas) y `PriceChangeDetectorTest` (6 pruebas). Todas pasarán en verde. También se pueden ejecutar en terminal con `./gradlew test`.

---

## ⛔ Límites del Alcance

- Sin tiempo real en vivo (la fuente de datos se actualiza ~1 vez por semana).
- Sin historial gráfico de precios anteriores.
- Sin inicio de sesión, cuentas de usuario ni sincronización en la nube.
- Sin notificaciones push remotas (Firebase FCM).
- Sin reservas ni compra de GPUs dentro de la app.
- La estimación de VRAM sugerida por `models.json` queda como funcionalidad opcional no implementada.
