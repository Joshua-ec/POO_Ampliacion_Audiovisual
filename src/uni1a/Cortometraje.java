package uni1a;

public class Cortometraje extends ContenidoAudiovisual {
    private String director;
    private String tecnica; // Ejemplo: Animación, Live Action, Stop Motion

    public Cortometraje(String titulo, int duracionEnMinutos, String genero, String director, String tecnica) {
        super(titulo, duracionEnMinutos, genero);
        this.director = director;
        this.tecnica = tecnica;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Cortometraje:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Director: " + director);
        System.out.println("Técnica: " + tecnica);
        System.out.println("Duración: " + getDuracionEnMinutos() + " min");
        System.out.println();
    }
}
