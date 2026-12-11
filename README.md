# GPU Watch - Catálogo y Seguimiento de Precios de GPUs

Aplicación móvil nativa desarrollada en **Kotlin** y **Jetpack Compose** (Material Design 3) para consultar, comparar y rastrear precios de GPUs para computación en la nube en tiempo real.

---

## 📱 Capturas de Pantalla

| Catálogo Inicial | Catálogo con Favoritas | Mis Favoritas |
| :---: | :---: | :---: |
| ![Catálogo Inicial](screenshots/catalogo_sin_archivos_marcados_como_favoritos.jpeg) | ![Catálogo con Favoritas](screenshots/catalogo_con_favoritos.jpeg) | ![Mis Favoritas](screenshots/Mis_favoritos.jpeg) |

| Detalle de GPU Seleccionada | Seguimiento de Precio Activo |
| :---: | :---: |
| ![Detalle de GPU](screenshots/vista_de_la_vram_selecionada.jpeg) | ![Seguimiento de Precio](screenshots/vista_de_Vram_con_seguimiento_de_precio.jpeg) |

---

## 🚀 Características Principales

1. **Catálogo de GPUs en Tiempo Real**:
   - Consulta las especificaciones de VRAM y el rango de precios bajo demanda (mínimo, mediana, máximo) por GPU-hora.
   - Consumo de API REST remota mediante **Retrofit** y **Gson**.

2. **Gestión de Favoritas con Almacenamiento Local**:
   - Guarda GPUs como favoritas para acceso en modo sin conexión (offline).
   - Persistencia local robusta implementada con **Room Database** y **KSP**.

3. **Detalle Completo por Proveedor**:
   - Desglose de ofertas por proveedor con la opción más barata disponible.
   - Carga dinámica de precios por proveedor bajo demanda.

4. **Seguimiento de Precios y Reglas de Negocio**:
   - Interruptor (Switch) para activar/desactivar el seguimiento de precios por GPU.
   - Validación mediante reglas de negocio (`TrackingRules`): el seguimiento solo puede habilitarse si la GPU ha sido guardada previamente en favoritas.

---

## 🛠️ Arquitectura y Tecnologías

- **Lenguaje**: Kotlin 2.1.10
- **UI Toolkit**: Jetpack Compose con **Material Design 3**
- **Navegación**: Jetpack Navigation Compose (`NavHost`, `composable`, `NavController`)
- **Persistencia Local**: Room Database 2.7.2 (`Entity`, `Dao`, `AppDatabase`) procesado con KSP
- **Conexión a Red**: Retrofit 2.11.0 + OkHttp3 + Converter Gson
- **Patrón de Arquitectura**: MVVM (Model-View-ViewModel) + Repository Pattern + Clean Architecture (Data, Domain, UI)
- **Concurrencia & Reactividad**: Kotlin Coroutines + `Flow` / `StateFlow` + Compose State (`mutableStateOf`)

---

## 📖 Guía de Uso

1. **Navegar por el Catálogo**:
   - Al abrir la aplicación, se cargará la lista de GPUs disponibles desde la API.
   - Toca el ícono del corazón (❤️) en cualquier GPU para agregarla o quitarla de tus favoritas.

2. **Ver Mis Favoritas**:
   - Presiona el botón **"Favoritas"** en la barra superior del catálogo para ir a la vista de GPUs guardadas localmente en el dispositivo.

3. **Consultar Detalles y Ofertas**:
   - Haz clic sobre cualquier tarjeta de GPU para abrir su pantalla de detalle.
   - Verás el desglose de precios bajo demanda, la opción más barata y las ofertas específicas por proveedor.

4. **Activar Seguimiento de Precio**:
   - En la pantalla de detalle, activa el switch **"Seguimiento de precio activo"**.
   - Si la GPU no está marcada como favorita, la regla de negocio bloqueará la acción y mostrará un mensaje descriptivo en pantalla.

---

## 🔒 Notas de Seguridad

- **Sin Claves Sensibles**: El proyecto consulta una API pública y abierta; no contiene contraseñas, tokens de autenticación ni claves API expuestas en el código fuente.
- **Manejo de Errores**: Implementa captura de excepciones (`IOException`, `HttpException`) para mostrar mensajes claros en la interfaz en lugar de fallos inesperados.
