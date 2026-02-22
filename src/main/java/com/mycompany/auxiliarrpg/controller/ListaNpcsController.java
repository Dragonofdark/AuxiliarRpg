package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Monstro;
import com.mycompany.auxiliarrpg.model.Npc;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;

public class ListaNpcsController implements Initializable {
    @FXML
    private ListView<Npc> listViewNpcs;

    private ObservableList<Npc> dadosNpcs = FXCollections.observableArrayList();

    private List<Npc> listaOriginalDaCampanha;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listViewNpcs.setItems(dadosNpcs);
    }

    public void setListaNpcs(List<Npc> listaDaCampanha) {
        this.listaOriginalDaCampanha = listaDaCampanha;
        dadosNpcs.clear();
        if (listaDaCampanha != null) {
            dadosNpcs.addAll(listaDaCampanha);
        }
    }

    @FXML
    private void aoClicarAdicionar() {
        System.out.println("Abrir editor de NPC novo...");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/editor_ficha.fxml"));
            Parent root = loader.load();

            EditorFichaController controller = loader.getController();

            controller.setNpc(null);

            Stage stage = new Stage();
            stage.setTitle("Novo NPC");
            stage.setScene(new Scene(root));

            stage.initModality(Modality.APPLICATION_MODAL);

            stage.showAndWait();

            if (controller.isSalvou()) {
                Npc novoNpc = controller.getNpc();

                dadosNpcs.add(novoNpc);

                if(listaOriginalDaCampanha != null) {
                    listaOriginalDaCampanha.add(novoNpc);
                }

                System.out.println("NPC '" + novoNpc.getNome() + "' adicionado com sucesso!");
            }

        } catch (IOException e) {
            System.err.println("Erro ao abrir a tela de edição de NPC: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void aoClicarEditar() {
        Npc selecionado = listViewNpcs.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            System.out.println("Selecione um NPC primeiro!");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/editor_ficha.fxml"));
            Parent root = loader.load();
            EditorFichaController controller = loader.getController();

            controller.setNpc(selecionado);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            listViewNpcs.refresh();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void aoClicarExcluir() {
        Npc selecionado = listViewNpcs.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            dadosNpcs.remove(selecionado);
            listaOriginalDaCampanha.remove(selecionado);
            System.out.println("NPC excluído!");
        }
    }
}
