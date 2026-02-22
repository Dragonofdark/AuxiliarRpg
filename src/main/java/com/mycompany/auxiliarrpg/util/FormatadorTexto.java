package com.mycompany.auxiliarrpg.util;

import java.util.List;

public class FormatadorTexto {
    private FormatadorTexto() {

    }


    public static String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }
        return texto.substring(0, 1).toUpperCase() + texto.substring(1).toLowerCase();
    }

    public static String titulo(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }
        String[] palavras = texto.split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (String palavra : palavras) {
            if (!palavra.isEmpty()) {
                sb.append(Character.toUpperCase(palavra.charAt(0)));
                sb.append(palavra.substring(1).toLowerCase());
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }

    public static String limitarTamanho(String texto, int maximo) {
        if (texto == null) return "";
        if (texto.length() <= maximo) return texto;

        return texto.substring(0, maximo) + "...";
    }

    public static String formatarModificador(String valor) {
        try {
            int numero = Integer.parseInt(valor);
            if (numero > 0) {
                return "+" + numero;
            }
            return String.valueOf(numero);
        } catch (NumberFormatException e) {
            return valor;
        }
    }

    public static String listaParaTexto(List<String> lista) {
        if (lista == null || lista.isEmpty()) {
            return "Nenhum";
        }
        return String.join(", ", lista);
    }

    public static String extrairNomeArquivo(String caminhoCompleto) {
        if (caminhoCompleto == null || caminhoCompleto.isEmpty()) return "Sem Imagem";

        int ultimaBarra = Math.max(caminhoCompleto.lastIndexOf('/'), caminhoCompleto.lastIndexOf('\\'));

        if (ultimaBarra >= 0 && ultimaBarra < caminhoCompleto.length() - 1) {
            return caminhoCompleto.substring(ultimaBarra + 1);
        }
        return caminhoCompleto;
    }
}
