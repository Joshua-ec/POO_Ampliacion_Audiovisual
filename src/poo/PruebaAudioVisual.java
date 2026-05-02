package poo;
import uni1a.*;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Gestión Audiovisual ---");

        // 1. crear una Película con Actores (Agregación)
        Pelicula peli = new Pelicula("Inception", 148, "Sci-Fi", "Warner Bros");
        peli.agregarActor(new Actor("Leonardo DiCaprio", "Estadounidense"));
        peli.agregarActor(new Actor("Cillian Murphy", "Irlandés"));

        // 2. Crear una Serie con Temporadas (Composición)
        SerieDeTV serie = new SerieDeTV("The Bear", 30, "Drama");
        serie.añadirTemporada(1, 8);
        serie.añadirTemporada(2, 10);

        // 3. Crear un Documental con Investigador (Asociación)
        Documental doc = new Documental("Our Planet", 50, "Naturaleza", "Biodiversidad");
        doc.setInvestigador(new Investigador("David Attenborough", "Biología"));

        // 4. Crear las nuevas subclases (Herencia)
        VideoYouTube video = new VideoYouTube("Tutorial Java POO", 15, "Educación", "Programación TV");
        video.darLike();
        
        Cortometraje corto = new Cortometraje("Piper", 6, "Animación", "Alan Barillaro", "CGI");

        // Almacenar todo en un arreglo polimórfico
        ContenidoAudiovisual[] inventario = {peli, serie, doc, video, corto};

        // Mostrar detalles de todo el sistema
        for (ContenidoAudiovisual item : inventario) {
            item.mostrarDetalles();
        }
    }
}