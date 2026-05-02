package uni1a;
import java.util.ArrayList;

public class SerieDeTV extends ContenidoAudiovisual {
    private ArrayList<Temporada> listaTemporadas; // Relación de Composición

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.listaTemporadas = new ArrayList<>();
    }

    public void añadirTemporada(int numero, int episodios) {
        // La serie crea la temporada internamente
        Temporada nuevaTemporada = new Temporada(numero, episodios);
        this.listaTemporadas.add(nuevaTemporada);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Serie:");
        System.out.println("ID: " + getId() + " | Título: " + getTitulo());
        System.out.println("Total Temporadas: " + listaTemporadas.size());
        for (Temporada t : listaTemporadas) {
            System.out.println("- Temporada " + t.getNumero() + " (" + t.getEpisodios() + " episodios)");
        }
        System.out.println();
    }
}