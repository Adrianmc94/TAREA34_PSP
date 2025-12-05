public class ResultadoWeb {
    // La URL que medimos
    String url;
    // El tiempo que tardó la petición en milisegundos
    long tiempoRespuestaMs;
    // El tamaño del cuerpo de la respuesta en número de caracteres/bytes
    long tamanoCuerpoBytes;


    /**
     * Constructor para inicializar los resultados de la medición web
     * @param url La dirección web.
     * @param tiempoRespuestaMs El tiempo que tardó la petición.
     * @param tamanoCuerpoBytes El tamaño del cuerpo de la respuesta.
     */
    public ResultadoWeb(String url, long tiempoRespuestaMs, long tamanoCuerpoBytes) {
        this.url = url;
        this.tiempoRespuestaMs = tiempoRespuestaMs;
        this.tamanoCuerpoBytes = tamanoCuerpoBytes;
    }
}
