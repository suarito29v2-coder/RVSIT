# 📚 AppRevistasCientificas - UTEQ

Aplicación móvil nativa en **Android (Kotlin)** diseñada para la consulta, exploración y lectura de las revistas científicas, ediciones y publicaciones académicas de la **Universidad Técnica Estatal de Quevedo (UTEQ)**.

---

## 🎨 Capturas de Pantalla

La aplicación cuenta con una interfaz adaptada a la identidad académica de la **UTEQ**, utilizando tonos **Verde Institucional (`#005F27`)** y **Dorado (`#D4A017`)**, esquinas redondeadas en tarjetas (`16dp`) e insignias distintivas.

|               📖 Listado de Revistas               |              📑 Ediciones de Revista               |                 🔬 Artículos Científicos                  |
|:--------------------------------------------------:|:--------------------------------------------------:|:---------------------------------------------------------:|
| ![Listado de Revistas](app/captures/Listarevistas.png) | ![Ediciones de la Revista](app/captures/ListaVols.png) | ![Artículos Científicos](app/captures/ListaPublicaciones.png) |

---

## 🚀 Características Principales

- **Listado de Revistas Científicas**: Consulta todas las revistas publicadas por la UTEQ con su portada oficial, sigla, nombre y descripción HTML decodificada.
- **Ediciones por Revista**: Visualización de volúmenes y números disponibles para cada revista seleccionada, con un encabezado dinámico que muestra la portada de la revista y su título pequeño y centrado.
- **Artículos Científicos**: Consulta de publicaciones pertenecientes a un volumen/edición específico, mostrando autores, fecha de publicación, sección de investigación y enlace DOI interactivo.
- **Visualización HTML Integrada**: Lectura de artículos científicos en formato HTML directamente dentro de la aplicación mediante `WebView`.
- **Descarga de PDF en Segundo Plano**: Descarga segura de los artículos en formato PDF oficial mediante el `DownloadManager` de Android.
- **Resumen Completo**: Al presionar sobre un artículo, se despliega un diálogo emergente (`AlertDialog`) con el resumen completo (*Abstract*).
- **Navegación Intuitiva**: Botón de regreso (*Atrás*) contextual en las pantallas secundarias para una navegación limpia y fluida.

---

## 🛠️ Tecnologías y Librerías Utilizadas

- **Lenguaje**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: Android XML con [Material Design 3](https://m3.material.io/) (`MaterialCardView`, `MaterialButton`, `RecyclerView`)
- **Peticiones HTTP**: [Volley](https://developer.android.com/training/volley) para el consumo asíncrono de servicios web JSON REST.
- **Carga de Imágenes**: [Glide](https://github.com/bumptech/glide) para el procesamiento, renderizado y caché de portadas.
- **Descargas**: `DownloadManager` nativo de Android.
- **Navegación y Vistas**: `AppCompatActivity`, `RecyclerView`, `WebView`, `ViewCompat` / `WindowInsetsCompat` para soporte Edge-to-Edge.

---

## 🏗️ Arquitectura del Proyecto

```
AppRevistasCientificas/
├── app/
│   ├── src/main/
│   │   ├── java/com/uteq/software/apprevistascientifica/
│   │   │   ├── adapters/
│   │   │   │   ├── RevistaAdapter.kt       # Adaptador para el listado de revistas
│   │   │   │   ├── IssueAdapter.kt         # Adaptador para las ediciones/volúmenes
│   │   │   │   └── PublicacionAdapter.kt   # Adaptador para artículos científicos y sus acciones
│   │   │   ├── api/
│   │   │   │   └── Api.kt                  # Cliente HTTP Volley centralizado
│   │   │   ├── models/
│   │   │   │   ├── Revista.kt              # Modelo de datos de Revista
│   │   │   │   ├── Issue.kt                # Modelo de datos de Edición/Volumen
│   │   │   │   └── Publicacion.kt          # Modelo de datos de Publicación/Artículo
│   │   │   ├── utils/
│   │   │   │   └── Enlaces.kt              # Validación de enlaces y gestor de descargas PDF
│   │   │   ├── MainActivity.kt             # Pantalla principal (Revistas UTEQ)
│   │   │   ├── IssuesActivity.kt           # Pantalla de Ediciones de la revista seleccionada
│   │   │   ├── PubsActivity.kt             # Pantalla de Artículos del volumen seleccionado
│   │   │   ├── HtmlActivity.kt             # Visor interno WebView para publicaciones HTML
│   │   │   └── Pantalla.kt                 # Funciones de extensión utilitarias para vistas
│   │   └── res/
│   │       ├── drawable/                   # Iconos vectoriales y backgrounds UTEQ
│   │       ├── layout/                     # Diseños XML de actividades e ítems
│   │       └── values/                     # Colores, temas y estilos institucional UTEQ
└── captures/                               # Capturas de pantalla de la aplicación
```

---

## 🌐 Servicios Web API Consumidos

La aplicación consume la API de servicios web oficial de las revistas de la UTEQ:

1. **Obtener Revistas**: `GET https://revistas.uteq.edu.ec/ws/journals.php`
2. **Obtener Ediciones/Números**: `GET https://revistas.uteq.edu.ec/ws/issues.php?j_id={journal_id}`
3. **Obtener Artículos Científicos**: `GET https://revistas.uteq.edu.ec/ws/pubs.php?i_id={issue_id}`

---

## ⚙️ Requisitos e Instalación

1. **Requisitos previos**:
   - [Android Studio](https://developer.android.com/studio) (versión Ladybug o superior).
   - JDK 11 o superior.
   - Dispositivo o emulador con **Android 14 (API level 34)** o superior.

2. **Pasos para ejecutar el proyecto**:
   ```bash
   # 1. Clonar el repositorio
   git clone https://github.com/tu-usuario/AppRevistasCientificas.git

   # 2. Abrir la carpeta del proyecto en Android Studio
   cd AppRevistasCientificas

   # 3. Sincronizar Gradle y ejecutar en tu dispositivo/emulador
   ./gradlew assembleDebug
   ```

---

## 👨‍💻 Autor

Desarrollado para la **Universidad Técnica Estatal de Quevedo (UTEQ)**.
