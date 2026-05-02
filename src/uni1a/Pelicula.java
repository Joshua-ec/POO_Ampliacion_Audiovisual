package uni1a;
import java.util.ArrayList; // Necesario para la lista de actores

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private ArrayList<Actor> actores; // Relación de Agregación

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
        this.actores = new ArrayList<>();
    }

    public void agregarActor(Actor actor) {
        this.actores.add(actor);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Película:");
        System.out.println("ID: " + getId() + " | Título: " + getTitulo());
        System.out.println("Estudio: " + estudio);
        System.out.print("Actores: ");
        for (Actor a : actores) {
            System.out.print(a.getNombre() + " ");
        }
        System.out.println("\n");
    }
}