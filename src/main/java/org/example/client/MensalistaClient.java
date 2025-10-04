package org.example.client;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class MensalistaClient {
    private final String baseUrl;

    public MensalistaClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String criarMensalista(String matricula, String nome, String cargo, Double salario) throws IOException {
        String json = String.format(
            "{\"matricula\":\"%s\",\"nome\":\"%s\",\"cargo\":\"%s\",\"salario\":%s}",
            matricula, nome, cargo, salario
        );
        URL url = new URL(baseUrl + "/mensalistas");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }
        return readResponse(conn);
    }

    public String listarMensalistas() throws IOException {
        URL url = new URL(baseUrl + "/mensalistas");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        return readResponse(conn);
    }

    public String buscarMensalistaPorMatricula(String matricula) throws IOException {
        URL url = new URL(baseUrl + "/mensalistas/" + matricula);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        return readResponse(conn);
    }

    private String readResponse(HttpURLConnection conn) throws IOException {
        int status = conn.getResponseCode();
        InputStream is = (status >= 200 && status < 400) ? conn.getInputStream() : conn.getErrorStream();
        try (Scanner scanner = new Scanner(is, StandardCharsets.UTF_8)) {
            scanner.useDelimiter("\\A");
            return scanner.hasNext() ? scanner.next() : "";
        }
    }
}
