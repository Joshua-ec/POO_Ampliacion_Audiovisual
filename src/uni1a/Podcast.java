package uni1a;

public class Podcast extends ContenidoAudiovisual {
    private String anfitrion;
    private int numeroEpisodio;

    public Podcast(String titulo, int duracionEnMinutos, String genero, String anfitrion, int numeroEpisodio) {
        super(titulo, duracionEnMinutos, genero);
        this.anfitrion = anfitrion;
        this.numeroEpisodio = numeroEpisodio;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Podcast:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Host: " + anfitrion);
        System.out.println("Episodio Nro: " + numeroEpisodio);
        System.out.println("Duración: " + getDuracionEnMinutos() + " min");
        System.out.println();
    }
}