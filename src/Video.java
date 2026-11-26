public class Video {
    private String canalId;
    private String titulo;

    public Video(String canalId, String titulo) {
        this.canalId = canalId;
        this.titulo = titulo;
    }

    public String getCanalId() {
        return canalId;
    }

    public String getTitulo() {
        return titulo;
    }
}