# 🏈 NFL Stadiums Explorer - Android App

Aplicación nativa para Android desarrollada en **Java** que permite consultar y explorar información sobre los estadios de la NFL. La aplicación consume un **Web Service mediante Retrofit**, almacena datos localmente e implementa navegación dinámica entre múltiples pantallas.

---

## 🚀 Características Principales

* **Consumo de API REST:** Integración de peticiones HTTP asíncronas para obtener datos dinámicos en formato JSON.
* **Listado Eficiente (RecyclerView):** Renderizado optimizado de estadios utilizando `RecyclerView` y un `Adapter` personalizado.
* **Base de Datos Local:** Implementación de persistencia de datos para almacenamiento y consulta local.
* **Flujo Multipantalla:** Navegación entre 3 `Activities` principales con paso de parámetros mediante `Intents`.
* **Manejo de Permisos:** Solicitud y validación de permisos en tiempo de ejecución (Runtime Permissions).

---

## 🛠️ Tecnologías y Librerías

* **Lenguaje:** Java
* **Plataforma:** Android SDK
* **Red / Consumo API:** Retrofit 2 + Gson Converter
* **Componentes de Interfaz:** `RecyclerView`, `CardView`, `Adapters`
* **Persistencia:** Base de Datos Local (SQLite)
* **Backend de Pruebas:** Web Service local (Apache / PHP)

---

## 📱 Capturas de Pantalla

![Pantallas de la App](app/Prueba.png)
---

## 🔧 Configuración del Web Service Local

La aplicación utiliza la clase `ClienteRetrofit.java` para conectarse al backend local.

1. Asegúrate de tener tu servidor local (ej. XAMPP) ejecutando el servicio `WebServiceEstadios/`.
2. Para pruebas en emulador, utiliza la IP de loopback de Android:
   ```java
   private static final String URL_BASE = "[http://10.0.2.2:8888/WebServiceEstadios/](http://10.0.2.2:8888/WebServiceEstadios/)";![img.png](img.png)