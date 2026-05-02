package poo;
import uni1a.*;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Gestión Audiovisual UPS - Josh ---");

        // 1. Crear una Película con Actores (Agregación)
        Pelicula peli = new Pelicula("Interstellar", 169, "Sci-Fi", "Paramount Pictures");
        peli.agregarActor(new Actor("Matthew McConaughey", "Estadounidense"));
        peli.agregarActor(new Actor("Anne Hathaway", "Estadounidense"));

        // 2. Crear una Serie con Temporadas (Composición)
        SerieDeTV serie = new SerieDeTV("Succession", 60, "Drama");
        serie.añadirTemporada(1, 10);
        serie.añadirTemporada(2, 10);
        serie.añadirTemporada(3, 9);

        // 3. Crear un Documental con Investigador (Asociación)
        Documental doc = new Documental("Free Solo", 100, "Deporte", "Escalada en roca");
        doc.setInvestigador(new Investigador("Elizabeth Chai", "Documentalista Cinematográfica"));

        // 4. Crear las nuevas subclases originales (Herencia)
        DirectoDeTwitch directo = new DirectoDeTwitch("Torneo de Ajedrez Online", 120, "E-sports", "Twitch");
        directo.actualizarEspectadores(15400);
        
        // Usamos Podcast 
        Podcast episodioPod = new Podcast("Hablemos de Código", 45, "Tecnología", "Marcos Pérez", 102);

        // Almacenar todo en un arreglo polimórfico
        // Nota: El arreglo es de tipo ContenidoAudiovisual, lo que permite guardar cualquier hijo
        ContenidoAudiovisual[] inventario = {peli, serie, doc, directo, episodioPod};

        // Mostrar detalles de todo el sistema aplicando Polimorfismo
        for (ContenidoAudiovisual item : inventario) {
            item.mostrarDetalles();
        }
    }
}