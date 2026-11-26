public class Main {
    public static void main(String[] args) {
        GestorCanales plataforma = new GestorCanales();

        ObservadorVideo usuario1 = new UsuarioSuscriptor("Sofía");
        ObservadorVideo usuario2 = new UsuarioSuscriptor("Tomás");

        plataforma.suscribir("CANAL_JAVA", usuario1);
        plataforma.suscribir("CANAL_JUEGOS", usuario1);
        plataforma.suscribir("CANAL_JAVA", usuario2);

        plataforma.publicarVideo(new Video("CANAL_JAVA", "Patrón Observer en Java desde cero"));
        plataforma.publicarVideo(new Video("CANAL_JUEGOS", "Gameplay de plataformas"));

        plataforma.desuscribir("CANAL_JAVA", usuario1);
        plataforma.publicarVideo(new Video("CANAL_JAVA", "Colecciones y arreglos en Java"));
    }
}