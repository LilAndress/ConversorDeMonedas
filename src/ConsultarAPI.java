import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ConsultarAPI {


    private static final String API_KEY = "75b1e28169678e2839f98c67";
    private static final String URL_BASE = "https://v6.exchangerate-api.com/v6/";

    public ExchangeRateResponse obtenerTasas(String base) throws IOException, InterruptedException {


        String urlFinal = URL_BASE + API_KEY + "/latest/" + base;


        HttpClient client = HttpClient.newHttpClient();


        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlFinal))
                .GET()
                .build();


        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        Gson gson = new Gson();
        return gson.fromJson(response.body(), ExchangeRateResponse.class);
    }
}