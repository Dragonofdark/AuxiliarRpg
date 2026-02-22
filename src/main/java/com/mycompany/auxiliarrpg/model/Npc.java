package com.mycompany.auxiliarrpg.model;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Npc {
    private String nome;
    private String descricao;
    private String funcao;
    private String localizacao;
    private String personalidade;
    private String segredos;
    private String caminhoImagem;

    private Map<String, String> status = new HashMap();
    private List<String> tags = new ArrayList<>();
    private List<String> inventario = new ArrayList<>();

    public Npc(){

    }

    public Npc(String nome, String funcao){
        this.nome = nome;
        this.funcao = funcao;
    }

    public void adicionarStatus(String chave, String valor) {
        status.put(chave, valor);
    }

    public String getStatus(String chave) {
        return status.getOrDefault(chave, "N/A");
    }

    public void adicionarTag(String tag) {
        if (!tags.contains(tag)) {
            tags.add(tag);
        }
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getFuncao() { return funcao; }
    public void setFuncao(String funcao) { this.funcao = funcao; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getPersonalidade() { return personalidade; }
    public void setPersonalidade(String personalidade) { this.personalidade = personalidade; }

    public String getSegredos() { return segredos; }
    public void setSegredos(String segredos) { this.segredos = segredos; }

    public String getCaminhoImagem() { return caminhoImagem; }
    public void setCaminhoImagem(String caminhoImagem) { this.caminhoImagem = caminhoImagem; }

    public Map<String, String> getStatus() { return status; }
    public void setStatus(Map<String, String> status) { this.status = status; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public List<String> getInventario() { return inventario; }
    public void setInventario(List<String> inventario) { this.inventario = inventario; }

    @Override
    public String toString() {
        return this.nome + " (" + this.funcao + ")";
    }
}
