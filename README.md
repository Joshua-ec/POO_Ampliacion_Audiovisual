# POO_Ampliacion_Audiovisual
# Sistema de Contenido Audiovisual 

## Descripción del Proyecto
Este proyecto es una aplicación desarrollada en **Java** para la asignatura de **Programación Orientada a Objetos**, este sistema permite gestionar diversos tipos de contenidos audiovisuales, aplicando conceptos avanzados de POO como herencia, polimorfismo, asociación, agregación y composición

El objetivo principal es modelar la relación entre producciones (películas, series, documentales) y sus componentes (actores, temporadas, investigadores).

## Características y Funcionalidades
Se han implementado las siguientes mejoras y nuevas clases sobre la base original:

*   **Herencia y Polimorfismo:** Todas las clases derivan de la clase abstracta `ContenidoAudiovisual`.
*   **Relaciones Complejas:**
    *   **Agregación:** `Pelicula` gestiona una lista de objetos `Actor`
    *   **Composición:** `SerieDeTV` contiene objetos `Temporada` (su existencia depende de la serie)
    *   **Asociación:** `Documental` está vinculado a un `Investigador`
*   **Nuevas Subclases:**
    *   `VideoYouTube`: Gestion de contenido con métricas de "likes"
    *   `Cortometraje`: Gestión de producciones breves con enfoque en técnica y dirección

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
    |-- VideoYouTube.java --->        # Nueva subclase
    |-- Cortometraje.java  --->      # Nueva subclase
    |-- Actor.java --->              # Clase de apoyo
    |-- Temporada.java --->          # Clase de apoyo
    |-- Investigador.java --->       # Clase de apoyo