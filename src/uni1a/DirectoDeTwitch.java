package uni1a;

public class DirectoDeTwitch extends ContenidoAudiovisual {
    private String plataforma; // Twitch, Kick, etc.
    private int espectadoresActuales;

    public DirectoDeTwitch(String titulo, int duracionEnMinutos, String genero, String plataforma) {
        super(titulo, duracionEnMinutos, genero);
        this.plataforma = plataforma;
        this.espectadoresActuales = 0;
    }

    public void actualizarEspectadores(int nuevosEspectadores) {
        this.espectadoresActuales = nuevosEspectadores;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Streaming en Vivo:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Espectadores en vivo: " + espectadoresActuales);
        System.out.println();
    }
}