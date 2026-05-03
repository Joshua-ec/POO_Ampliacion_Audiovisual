# Sistema de Gestión de Contenido Audiovisual

**Institución:** Universidad Politécnica Salesiana  
**Asignatura:** Programación Orientada a Objetos  
**Estudiante:** Joselin Valentina Chamba Ordoñez

---

## Descripción del Proyecto
Este proyecto es una aplicación desarrollada en **Java** que tiene como propósito gestionar un catálogo de contenido audiovisual de manera eficiente. La aplicación resuelve el problema de organizar diferentes tipos de producciones (Películas, Series, Documentales, Streams y Podcasts) centralizando su información técnica y sus relaciones con otros elementos del sistema.

### Objetivos:
*   Aplicar los pilares de la Programación Orientada a Objetos: **Herencia, Polimorfismo y Encapsulamiento**.
*   Implementar relaciones complejas entre clases (**Agregación, Composición y Asociación**).
*   Demostrar iniciativa propia mediante la creación de subclases originales que expandan la funcionalidad base.

## Funcionalidades y Clases Nuevas
Además de la estructura base, se han implementado las siguientes clases originales para aportar creatividad al proyecto:

1.  **`DirectoDeTwitch`**: Modela transmisiones en vivo, permitiendo gestionar la plataforma y el conteo dinámico de espectadores en tiempo real.
2.  **`Podcast`**: Gestiona contenido episódico, incluyendo el nombre del anfitrión (host) y el número específico del episodio.
3.  **Relaciones Avanzadas**:
    *   **Agregación**: Relación entre `Pelicula` y `Actor`.
    *   **Composición**: Relación entre `SerieDeTV` y `Temporada`.
    *   **Asociación**: Relación entre `Documental` e `Investigador`.

## Mejoras Adicionales Implementadas
*   **Optimización de Código:** Se utilizó la clase `ArrayList` para manejar colecciones dinámicas de actores y temporadas, evitando las limitaciones de los arreglos fijos.
*   **Polimorfismo:** El sistema utiliza un arreglo de tipo `ContenidoAudiovisual[]` para procesar diferentes tipos de objetos con un solo ciclo, optimizando la impresión de datos.
*   **Identificadores Automáticos:** Se implementó un contador estático en la clase base para asignar IDs únicos a cada contenido de forma automática

## Instrucciones de Instalación y Uso

### Requisitos previos:
*   Java JDK 17 o superior
*   IDE Eclipse o uso de GitHub Codespaces

### Paso a paso:
1.  **Clonar el repositorio:**
    
```bash
    git clone [https://github.com/Joshua-ec/POO_Ampliacion_Audiovisual/tree/main](https://github.com/Joshua-ec/POO_Ampliacion_Audiovisual/tree/main)

2.  **Importar el proyecto:**
    *   En Eclipse: `File > Import... > General > Existing Projects into Workspace`.
    *   Seleccionar la carpeta del proyecto clonado
3.  **Ejecutar la aplicación:**
    *   Navegar al paquete `poo`.
    *   Ejecutar la clase `PruebaAudioVisual.java` como *Java Application*.

---
*Este proyecto forma parte de la evaluación práctica de la asignatura POO.*

## Estructura del Proyecto
```text
src/
|-- poo/
|   |-- PruebaAudioVisual.java  # Clase principal (Main)
|-- uni1a/
    |-- ContenidoAudiovisual.java # Clase base abstracta
    |-- Pelicula.java
    |-- SerieDeTV.java
    |-- Documental.java
    |-- DirectoDeTwitch.java --->        # Nueva subclase
    |-- Podcast.java  --->      # Nueva subclase
    |-- Actor.java --->              # Clase de apoyo
    |-- Temporada.java --->          # Clase de apoyo
    |-- Investigador.java --->       # Clase de apoyo