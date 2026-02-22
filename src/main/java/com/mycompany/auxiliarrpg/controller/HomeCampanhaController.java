package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Campanha;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HomeCampanhaController implements Initializable {
    @FXML TextArea txtSinopse;
    @FXML private TextField txtNovaQuestPrincipal;
    @FXML private ListView<String> listViewQuestsPrincipais;
    private ObservableList<String> questsPrincipaisView = FXCollections.observableArrayList();

    @FXML private TextField txtNovaSideQuest;
    @FXML private ListView<String> listViewSideQuests;
    private ObservableList<String> sideQuestsView = FXCollections.observableArrayList();

    private Campanha campanhaAtual;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listViewQuestsPrincipais.setItems(questsPrincipaisView);
        listViewSideQuests.setItems(sideQuestsView);

        txtSinopse.textProperty().addListener((obs, velho, novo) -> {
            if (campanhaAtual != null) {
                campanhaAtual.setSinopse(novo);
            }
        });
    }

    public void setCampanha(Campanha campanha) {
        this.campanhaAtual = campanha;

        if (campanha != null) {
            if (campanha.getSinopse() != null) {
                txtSinopse.setText(campanha.getSinopse());
            }

            if (campanha.getQuestsPrincipais() != null) {
                questsPrincipaisView.addAll(campanha.getQuestsPrincipais());
            }
            if (campanha.getSideQuests() != null) {
                sideQuestsView.addAll(campanha.getSideQuests());
            }
        }
    }

    @FXML
    private void aoAdicionarQuestPrincipal(ActionEvent event) {
        String quest = txtNovaQuestPrincipal.getText();
        if (quest != null && !quest.isBlank()) {
            questsPrincipaisView.add(quest);
            campanhaAtual.getQuestsPrincipais().add(quest);
            txtNovaQuestPrincipal.clear();
        }
    }

    @FXML
    private void aoRemoverQuestPrincipal(ActionEvent event) {
        String selecionada = listViewQuestsPrincipais.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            questsPrincipaisView.remove(selecionada);
            campanhaAtual.getQuestsPrincipais().remove(selecionada);
        }
    }

    @FXML
    private void aoAdicionarSideQuest(ActionEvent event) {
        String quest = txtNovaSideQuest.getText();
        if (quest != null && !quest.isBlank()) {
            sideQuestsView.add(quest);
            campanhaAtual.getSideQuests().add(quest);
            txtNovaSideQuest.clear();
        }
    }

    @FXML
    private void aoRemoverSideQuest(ActionEvent event) {
        String selecionada = listViewSideQuests.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            sideQuestsView.remove(selecionada);
            campanhaAtual.getSideQuests().remove(selecionada);
        }
    }

}
