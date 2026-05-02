package uni1a;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private Investigador investigador; // Relación de Asociación

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public void setInvestigador(Investigador investigador) {
        this.investigador = investigador;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Documental:");
        System.out.println("ID: " + getId() + " | Título: " + getTitulo());
        System.out.println("Tema: " + tema);
        if (investigador != null) {
            System.out.println("Investigador: " + investigador.getNombre() + " (" + investigador.getEspecialidad() + ")");
        }
        System.out.println();
    }
}