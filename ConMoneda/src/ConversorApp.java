import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ConversorApp {
    private static final String API_KEY = "TU_API_KEY"; // ← Obtén gratis en https://www.exchangerate-api.com/
    private static final String URL_BASE = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n✅ Conversor de Monedas Alura");
            System.out.println("1) USD → ARS (Peso Argentino)");
            System.out.println("2) ARS → USD");
            System.out.println("3) USD → BRL (Real Brasileño)");
            System.out.println("4) BRL → USD");
            System.out.println("5) USD → COP (Peso Colombiano)");
            System.out.println("6) Salir");
            System.out.print("Elija una opción: ");
            
            opcion = scanner.nextInt();
            if (opcion >= 1 && opcion <= 5) convertirMoneda(opcion, scanner);
        } while (opcion != 6);
        
        scanner.close();
    }

    private static void convertirMoneda(int opcion, Scanner scanner) {
        String[][] pares = {{"USD", "ARS"}, {"ARS", "USD"}, {"USD", "BRL"}, {"BRL", "USD"}, {"USD", "COP"}};
        String from = pares[opcion-1][0], to = pares[opcion-1][1];
        
        System.out.print("Ingrese cantidad a convertir: ");
        double cantidad = scanner.nextDouble();
        
        try {
            double tasa = obtenerTasa(from, to);
            System.out.printf("🔸 %.2f %s = %.2f %s%n", cantidad, from, cantidad * tasa, to);
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static double obtenerTasa(String from, String to) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(java.net.URI.create(URL_BASE + from + "/" + to))
            .build();
            
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) 
            throw new Exception("API no disponible");
            
        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        return json.get("conversion_rate").getAsDouble();
    }
}