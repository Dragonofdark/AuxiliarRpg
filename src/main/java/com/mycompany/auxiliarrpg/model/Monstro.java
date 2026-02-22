package com.mycompany.auxiliarrpg.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Monstro {
    private String nome;
    private int nivelAoDerrotar;
    private String tipo;
    private String desafio;
    private String habitat;
    private String descricao;
    private String caminhoImagem;

    private Map<String, String> status = new HashMap();
    private List<String> fraquezas = new ArrayList<>();
    private List<String> resistencias = new ArrayList<>();
    private List<String> imunidades = new ArrayList<>();
    private List<String> acoes = new ArrayList<>();
    private List<String> drops = new ArrayList<>();

    public Monstro(){

    }

    public Monstro(String nome, int nivelAoDerrotar){
        this.nome = nome;
        this.nivelAoDerrotar = nivelAoDerrotar;
    }

    public void adicionarStatus(String chave, String valor) {
        status.put(chave, valor);
    }

    public void adicionarAcao(String acao) {
        if (acao != null && !acao.isBlank()) {
            acoes.add(acao);
        }
    }

    public String getStatus(String chave) {
        return status.getOrDefault(chave, "0");
    }

    public void adicionarFraqueza(String fraqueza) {
        if (!fraquezas.contains(fraqueza)) fraquezas.add(fraqueza);
    }

    public void adicionarResistencia(String resistencia) {
        if (!resistencias.contains(resistencia)) resistencias.add(resistencia);
    }

    public void adicionarImunidade(String imunidade) {
        if (!imunidades.contains(imunidade)) imunidades.add(imunidade);
    }

    public void adicionarDrop(String drop){
        drops.add(drop);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getNivelAoDerrotar() { return nivelAoDerrotar; }
    public void setNivelAoDerrotar(int nivelAoDerrotar) { this.nivelAoDerrotar = nivelAoDerrotar; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDesafio() { return desafio; }
    public void setDesafio(String desafio) { this.desafio = desafio; }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getCaminhoImagem() { return caminhoImagem; }
    public void setCaminhoImagem(String caminhoImagem) { this.caminhoImagem = caminhoImagem; }

    public Map<String, String> getStatus() { return status; }
    public void setStatus(Map<String, String> status) { this.status = status; }

    public List<String> getFraquezas() { return fraquezas; }
    public void setFraquezas(List<String> fraquezas) { this.fraquezas = fraquezas; }

    public List<String> getResistencias() { return resistencias; }
    public void setResistencias(List<String> resistancias) { this.resistencias = resistancias; }

    public List<String> getImunidades() { return imunidades; }
    public void setImunidades(List<String> imunidades) { this.imunidades = imunidades; }

    public List<String> getAcoes() { return acoes; }
    public void setAcoes(List<String> acoes) { this.acoes = acoes; }

    public List<String> getDrops() { return drops; }
    public void setDrops(List<String> drops) { this.drops = drops; }

    @Override
    public String toString() {
        return this.nome + " (" + this.nivelAoDerrotar + ")";
    }
}
