package org.example.Service;

import com.google.gson.Gson;
import org.example.Model.Monedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class MonedasService {

    public static void conversion(String monedaDestino, String monedaACambio, double valor_importe) throws IOException, InterruptedException {


        double resultado= 0;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/b9725304943861573b5e2125/pair/" +monedaDestino + "/"+ monedaACambio))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        Gson gson = new Gson();

        Monedas moneda = gson.fromJson(response.body(), Monedas.class);


        resultado =  valor_importe *moneda.getConversion_rate() ;
        System.out.println(
                "El valor de " + valor_importe + " [" + monedaDestino + "] corresponde al valor final de ===> "
                        + String.format("%.0f", resultado)
        );
    }
}
