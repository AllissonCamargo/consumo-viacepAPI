package service;

import com.google.gson.Gson;
import exceptions.ApiException;
import model.Adress;
import utils.ConfigLoader;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {
    Adress adress;
    private final HttpClient httpClient;
    private final ConfigLoader configLoader;

    public ApiService() {
        this.configLoader = new ConfigLoader();
        this.httpClient = HttpClient.newHttpClient();
    }

    public Adress getResponse(String cep) {
        String url = configLoader.get("base_url") + cep + "/json";
        System.out.println(url);

        if (cep == null || cep.isBlank()) {
            throw new ApiException("CEP inválido.");
        }

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            int statusCode = response.statusCode();
            if (statusCode < 200 || statusCode >= 300) {
                throw new ApiException("Erro na requisição HTTP. Código: " + statusCode +
                        " | Corpo: " + response.body());
            }

            // converte o JSON em objeto Adress
            return new Gson().fromJson(response.body(), Adress.class);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException("Requisição interrompida: " + e.getMessage());
        } catch (IOException e) {
            throw new ApiException("Erro de I/O: " + e.getMessage());
        }
    }


}
