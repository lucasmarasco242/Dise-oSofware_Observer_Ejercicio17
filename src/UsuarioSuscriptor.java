public class UsuarioSuscriptor implements ObservadorVideo {
    private String nombre;

    public UsuarioSuscriptor(String nombre) {
        this.nombre = nombre;
    }

    public void alSubirVideo(Video video) {
        System.out.println("[ALERTA -> " + nombre + "] Nuevo video en " + video.getCanalId() + ": " + video.getTitulo());
    }
}