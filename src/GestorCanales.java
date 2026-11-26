public class GestorCanales {
    private String[] canales = new String[20];
    private ObservadorVideo[][] suscriptores = new ObservadorVideo[20][20];
    private int[] cantidades = new int[20];
    private int totalCanales = 0;

    public void suscribir(String canalId, ObservadorVideo observador) {
        if (canalId == null || observador == null) {
            return;
        }
        int indice = obtenerOCrearCanal(canalId);
        if (indice == -1 || cantidades[indice] >= suscriptores[indice].length) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            if (suscriptores[indice][i] == observador) {
                return;
            }
        }
        suscriptores[indice][cantidades[indice]] = observador;
        cantidades[indice]++;
    }

    public void desuscribir(String canalId, ObservadorVideo observador) {
        int indice = buscarCanal(canalId);
        if (indice == -1 || observador == null) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            if (suscriptores[indice][i] == observador) {
                for (int j = i; j < cantidades[indice] - 1; j++) {
                    suscriptores[indice][j] = suscriptores[indice][j + 1];
                }
                suscriptores[indice][cantidades[indice] - 1] = null;
                cantidades[indice]--;
                return;
            }
        }
    }

    public void publicarVideo(Video video) {
        if (video == null) {
            return;
        }
        int indice = buscarCanal(video.getCanalId());
        if (indice == -1) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            suscriptores[indice][i].alSubirVideo(video);
        }
    }

    private int buscarCanal(String canalId) {
        if (canalId == null) {
            return -1;
        }
        for (int i = 0; i < totalCanales; i++) {
            if (canales[i].equals(canalId)) {
                return i;
            }
        }
        return -1;
    }

    private int obtenerOCrearCanal(String canalId) {
        int indice = buscarCanal(canalId);
        if (indice != -1) {
            return indice;
        }
        if (totalCanales >= canales.length) {
            return -1;
        }
        canales[totalCanales] = canalId;
        cantidades[totalCanales] = 0;
        totalCanales++;
        return totalCanales - 1;
    }
}