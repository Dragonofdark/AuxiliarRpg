package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Campanha;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;

public class DiarioController implements Initializable {

    @FXML
    private TextArea txtAnotacoes;

    private Campanha campanhaAtual;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtAnotacoes.textProperty().addListener((obs, velho, novo) -> {
            if (campanhaAtual != null) {
                campanhaAtual.setAnotacoesGerais(novo);
            }
        });
    }

    public void setDados(Campanha campanha) {
        this.campanhaAtual = campanha;

        if (campanha != null) {
            String textoSalvo = campanha.getAnotacoesGerais();
            if (textoSalvo != null) {
                txtAnotacoes.setText(textoSalvo);
            } else {
                txtAnotacoes.setText("");
            }
        }
    }
}