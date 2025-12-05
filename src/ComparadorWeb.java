import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import java.time.Duration;


/**
 * Clase principal que compara dos URLs midiendo su tiempo de respuesta y tamaño de contenido.
 */
public class ComparadorWeb {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        // 1. Pedir las dos URLs al usuario
        System.out.print("Introduce la primera URL (ej: https://www.google.com): ");
        String url1 = scanner.nextLine();


        System.out.print("Introduce la segunda URL (ej: https://www.bing.com): ");
        String url2 = scanner.nextLine();


        scanner.close();


        System.out.println("\nIniciando mediciones...");


        // 2. Realizar la medición de cada URL
        ResultadoWeb res1 = medirWeb(url1);
        ResultadoWeb res2 = medirWeb(url2);


        // 3. Comparar y mostrar los resultados finales
        compararResultados(res1, res2);
    }


    /**
     * Realiza una petición HTTP a una URL, midiendo el tiempo que tarda y el tamaño.
     * @param url La dirección web a consultar.
     * @return Un objeto ResultadoWeb con los datos medidos.
     */
    public static ResultadoWeb medirWeb(String url) {
        // Creamos el cliente HTTP
        HttpClient client = HttpClient.newBuilder()
                // Añadimos un tiempo límite de 10 segundos por si la web no responde
                .connectTimeout(Duration.ofSeconds(10))
                .build();


        // Creamos la petición GET a la URL indicada
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET() // Indica que es una petición GET
                .build();


        long inicio = System.currentTimeMillis(); // Tiempo inicial


        try {
            // Enviamos la petición y le decimos que queremos la respuesta como String (texto)
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );


            long fin = System.currentTimeMillis(); // Tiempo final: justo después de recibir la respuesta
            long tiempoTotal = fin - inicio; // Cálculo del tiempo de respuesta


            String cuerpoRespuesta = response.body();
            // Contamos el número de caracteres del cuerpo
            long tamano = cuerpoRespuesta.length();


            System.out.println("  [OK] " + url + " - Completada");


            // Devolvemos el objeto con todos los datos
            return new ResultadoWeb(url, tiempoTotal, tamano);


        } catch (Exception e) {
            System.err.println("No se pudo acceder a " + url + ": " + e.getMessage());
            // Si hay error, devolvemos un tiempo muy alto y tamaño 0 para que no gane la comparación
            return new ResultadoWeb(url, Long.MAX_VALUE, 0);
        }
    }


    /**
     * Compara los resultados de las dos webs e imprime los mensajes del ejercicio
     * @param res1 Resultado de la primera web.
     * @param res2 Resultado de la segunda web.
     */
    public static void compararResultados(ResultadoWeb res1, ResultadoWeb res2) {
        System.out.println("RESULTADOS");


        // Comparación de tiempo (más rápida es la que tiene menos 'ms')
        if (res1.tiempoRespuestaMs < res2.tiempoRespuestaMs) {
            System.out.println("La web más rápida ha sido: " + res1.url + " con " + res1.tiempoRespuestaMs + " ms.");
        } else if (res2.tiempoRespuestaMs < res1.tiempoRespuestaMs) {
            System.out.println("La web más rápida ha sido: " + res2.url + " con " + res2.tiempoRespuestaMs + " ms.");
        } else {
            System.out.println("Ambas webs tuvieron un tiempo de respuesta similar.");
        }


        // Comparación de TAMAÑO (más contenido es la que tiene más 'caracteres')
        if (res1.tamanoCuerpoBytes > res2.tamanoCuerpoBytes) {
            System.out.println("La web con más contenido ha sido: " + res1.url + " con " + res1.tamanoCuerpoBytes + " caracteres.");
        } else if (res2.tamanoCuerpoBytes > res1.tamanoCuerpoBytes) {
            System.out.println("La web con más contenido ha sido: " + res2.url + " con " + res2.tamanoCuerpoBytes + " caracteres.");
        } else {
            System.out.println("Ambas webs tienen un tamaño de contenido similar.");
        }
    }




}
