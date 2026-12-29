package br.com.lucasribeiro.mentor.service;

import br.com.lucasribeiro.mentor.model.MaterialEstudo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class ResumoGeminiService implements ResumoService {
    private static final String MODELO = "gemini-3.5-flash-lite";
    private final HttpClient cliente = HttpClient.newHttpClient();

    @Override
    public String gerarResumo(MaterialEstudo material) {
        String chave = System.getenv("GEMINI_API_KEY");
        if (chave == null || chave.isBlank()) {
            throw new IllegalStateException(
                    "Variável GEMINI_API_KEY não encontrada. Feche e reabra o VS Code.");
        }
        String prompt = "Resuma o texto da aula abaixo em português, em no máximo "
                + "5 linhas, destacando os pontos principais.\n\n"
                + "Título: " + material.getTitulo() + "\n"
                + "Texto: " + material.getTexto();
        String corpo = "{\"contents\":[{\"parts\":[{\"text\":\""
                + escaparJson(prompt) + "\"}]}]}";
        HttpRequest pedido = HttpRequest.newBuilder()
                .uri(URI.create("https://generativelanguage.googleapis.com/v1beta/models/"
                        + MODELO + ":generateContent"))
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", chave)
                .POST(HttpRequest.BodyPublishers.ofString(corpo, StandardCharsets.UTF_8))
                .build();
        try {
            HttpResponse<String> resposta = cliente.send(
                    pedido, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (resposta.statusCode() != 200) {
                throw new IllegalStateException(
                        "Gemini respondeu " + resposta.statusCode() + ": " + resposta.body());
            }
            return extrairTexto(resposta.body());
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Chamada ao Gemini interrompida.", erro);
        } catch (java.io.IOException erro) {
            throw new IllegalStateException("Falha de rede ao chamar o Gemini.", erro);
        }
    }

    private String escaparJson(String texto) {
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    private String extrairTexto(String json) {
        String marcador = "\"text\": \"";
        int inicio = json.indexOf(marcador);
        if (inicio < 0) {
            throw new IllegalStateException("Resposta do Gemini sem texto: " + json);
        }
        inicio += marcador.length();
        StringBuilder texto = new StringBuilder();
        for (int i = inicio; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '\\' && i + 1 < json.length()) {
                char proximo = json.charAt(++i);
                switch (proximo) {
                    case 'n' -> texto.append('\n');
                    case 't' -> texto.append('\t');
                    case 'r' -> texto.append('\r');
                    default -> texto.append(proximo);
                }
            } else if (c == '"') {
                break;
            } else {
                texto.append(c);
            }
        }
        return texto.toString();
    }
}