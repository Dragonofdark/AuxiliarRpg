package com.mycompany.auxiliarrpg.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mycompany.auxiliarrpg.model.Campanha;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ArquivoService {
    private static final String DIRETORIO_SAVES = "meus_saves";

    private final Gson gson;

    public ArquivoService() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        criarDiretorioSeNaoExistir();
    }

    public void salvarCampanha(Campanha campanha) throws IOException {
        if (campanha == null || campanha.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("A campanha precisa ter um título para ser salva.");
        }

        String json = gson.toJson(campanha);

        String nomeArquivoSeguro = sanitizarNomeArquivo(campanha.getTitulo()) + ".json";

        Path caminho = Paths.get(DIRETORIO_SAVES, nomeArquivoSeguro);

        Files.writeString(caminho, json);
        System.out.println("Campanha salva em: " + caminho.toAbsolutePath());
    }

    public void excluirCampanha(Campanha campanha) {
        if (campanha == null || campanha.getTitulo().isEmpty()) return;

        String nomeArquivoSeguro = sanitizarNomeArquivo(campanha.getTitulo()) + ".json";
        Path caminho = Paths.get(DIRETORIO_SAVES, nomeArquivoSeguro);

        try {
            Files.deleteIfExists(caminho);
            System.out.println("Arquivo de campanha apagado: " + caminho.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Erro ao tentar excluir o arquivo da campanha: " + e.getMessage());
        }
    }

    public Campanha carregarCampanha(File arquivo) throws IOException {
        String conteudoJson = Files.readString(arquivo.toPath());

        return gson.fromJson(conteudoJson, Campanha.class);
    }

    public List<Campanha> listarTodasCampanhas() {
        List<Campanha> lista = new ArrayList<>();

        File pasta = new File(DIRETORIO_SAVES);
        File[] arquivos = pasta.listFiles((dir, nome) -> nome.endsWith(".json"));

        if (arquivos != null) {
            for (File arquivo : arquivos) {
                try {
                    Campanha c = carregarCampanha(arquivo);
                    lista.add(c);
                } catch (Exception e) {
                    System.err.println("Erro ao ler arquivo: " + arquivo.getName());
                    e.printStackTrace();
                }
            }
        }
        return lista;
    }

    private void criarDiretorioSeNaoExistir() {
        File diretorio = new File(DIRETORIO_SAVES);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }
    }

    private String sanitizarNomeArquivo(String nomeOriginal) {
        return nomeOriginal.replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
    }
}
