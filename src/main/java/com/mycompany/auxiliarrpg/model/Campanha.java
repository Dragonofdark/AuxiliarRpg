package com.mycompany.auxiliarrpg.model;

import java.util.ArrayList;
import java.util.List;


public class Campanha {
    private String titulo;
    private String sistema;
    private String sinopse;
    private String dataCriacao;
    private String caminhoImagemCapa;

    private List<Npc> listaNpcs = new ArrayList<>();
    private List<Monstro> bestiario = new ArrayList<>();

    public List<String> getQuestsPrincipais() {
        return questsPrincipais;
    }

    private List<String> questsPrincipais = new ArrayList<>();
    private List<String> sideQuests = new ArrayList<>();
    private List<String> questsConcluidas = new ArrayList<>();

    private List<String> diarioSessoes = new ArrayList<>();
    private String dataNoJogo;
    private String anotacoesGerais;

    public Campanha() {

    }

    public Campanha(String titulo, String sistema) {
        this.titulo = titulo;
        this.sistema = sistema;
    }

    public void adicionarSessao(String resumo) {
        diarioSessoes.add(resumo);
    }

    public void adicionarNpc(Npc npc) {
        listaNpcs.add(npc);
    }

    public void adicionarMonstro(Monstro monstro) {
        bestiario.add(monstro);
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getSistema() { return sistema; }
    public void setSistema(String sistema) { this.sistema = sistema; }

    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }

    public List<Npc> getListaNpcs() { return listaNpcs; }
    public void setListaNpcs(List<Npc> listaNpcs) { this.listaNpcs = listaNpcs; }

    public List<Monstro> getBestiario() { return bestiario; }
    public void setBestiario(List<Monstro> bestiario) { this.bestiario = bestiario; }

    public List<String> getSideQuests() { return sideQuests; }
    public void setSideQuests(List<String> sideQuests) { this.sideQuests = sideQuests; }

    public List<String> getQuestsConcluidas() { return questsConcluidas; }
    public void setQuestsConcluidas(List<String> questsConcluidas) { this.questsConcluidas = questsConcluidas; }

    public List<String> getDiarioSessoes() { return diarioSessoes; }
    public void setDiarioSessoes(List<String> diarioSessoes) {this.diarioSessoes = diarioSessoes; }

    public String getDataNoJogo() { return dataNoJogo; }
    public void setDataNoJogo(String dataNoJogo) {this.dataNoJogo = dataNoJogo; }

    public String getAnotacoesGerais() { return anotacoesGerais; }
    public void setAnotacoesGerais(String anotacoesGerais) {this.anotacoesGerais = anotacoesGerais; }

    @Override
    public String toString() {
        return this.titulo + " (" + this.sistema + ")";
    }
}
