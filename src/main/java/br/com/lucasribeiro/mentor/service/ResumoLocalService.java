package br.com.lucasribeiro.mentor.service;

import br.com.lucasribeiro.mentor.model.MaterialEstudo;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ResumoLocalService implements ResumoService {

    @Override
    public String gerarResumo(MaterialEstudo material) {
        String[] frases = material.getTexto().split("(?<=[.!?])\\s+");
        String primeiras = Arrays.stream(frases)
                .limit(3)
                .collect(Collectors.joining(" "));
        return "Resumo de \"" + material.getTitulo() + "\": " + primeiras;
    }
}