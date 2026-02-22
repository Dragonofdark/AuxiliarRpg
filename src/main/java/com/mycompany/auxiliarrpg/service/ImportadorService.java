package com.mycompany.auxiliarrpg.service;

import com.google.gson.Gson;
import com.mycompany.auxiliarrpg.model.Monstro;
import com.mycompany.auxiliarrpg.model.Npc;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class ImportadorService {
    private static final String PASTA_IMAGENS = "meus_saves" + File.separator + "imagens";
    private final Gson gson = new Gson();

    public ImportadorService() {
        criarDiretoriosNecessarios();
    }

    public String importarImagem(File arquivoOrigem) throws IOException {
        if (arquivoOrigem == null || !arquivoOrigem.exists()) {
            return null;
        }

        String extensao = pegarExtensao(arquivoOrigem.getName());
        String novoNome = UUID.randomUUID().toString() + "." + extensao;

        Path destino = Paths.get(PASTA_IMAGENS, novoNome);

        Files.copy(arquivoOrigem.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);

        return destino.toAbsolutePath().toString();
    }

    public String importarTexto(File arquivo) throws IOException {
        return Files.readString(arquivo.toPath());
    }

    public Monstro importarMonstroJson(File arquivoJson) throws IOException {
        String json = Files.readString(arquivoJson.toPath());
        return gson.fromJson(json, Monstro.class);
    }

    public Npc importarNpcJson(File arquivoJson) throws IOException {
        String json = Files.readString(arquivoJson.toPath());
        return gson.fromJson(json, Npc.class);
    }

    private void criarDiretoriosNecessarios() {
        File diretorio = new File(PASTA_IMAGENS);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }
    }

    private String pegarExtensao(String nomeArquivo) {
        int i = nomeArquivo.lastIndexOf('.');
        if (i > 0) {
            return nomeArquivo.substring(i + 1);
        }
        return "png";
    }
}
