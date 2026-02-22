package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Monstro;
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

public class ListaMonstrosController implements Initializable {
    @FXML
    private ListView<Monstro> listViewMonstros;

    private ObservableList<Monstro> dadosMonstros = FXCollections.observableArrayList();

    private List<Monstro> listaOriginalDaCampanha;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listViewMonstros.setItems(dadosMonstros);
    }

    public void setListaMonstros(List<Monstro> listaDaCampanha) {

        this.listaOriginalDaCampanha = listaDaCampanha;

        dadosMonstros.clear();
        if (listaDaCampanha != null) {
            dadosMonstros.addAll(listaDaCampanha);
        }
    }

    @FXML
    private void aoClicarAdicionar() {
        System.out.println("Abrir editor de Monstro novo...");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/editor_ficha_monstro.fxml"));
            Parent root = loader.load();

            EditorFichaMonstroController controller = loader.getController();

            controller.setMonstro(null);

            Stage stage = new Stage();
            stage.setTitle("Novo Monsro");
            stage.setScene(new Scene(root));

            stage.initModality(Modality.APPLICATION_MODAL);

            stage.showAndWait();

            if (controller.isSalvou()) {
                Monstro novoMonstro = controller.getMonstro();

                dadosMonstros.add(novoMonstro);

                if(listaOriginalDaCampanha != null) {
                    listaOriginalDaCampanha.add(novoMonstro);
                }

                System.out.println("NPC '" + novoMonstro.getNome() + "' adicionado com sucesso!");
            }

        } catch (IOException e) {
            System.err.println("Erro ao abrir a tela de edição de NPC: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void aoClicarEditar() {
        Monstro selecionado = listViewMonstros.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            System.out.println("Selecione um monstro primeiro!");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/editor_ficha_monstro.fxml"));
            Parent root = loader.load();
            EditorFichaMonstroController controller = loader.getController();

            controller.setMonstro(selecionado);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            listViewMonstros.refresh();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void aoClicarExcluir() {
        Monstro selecionado = listViewMonstros.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            dadosMonstros.remove(selecionado);
            listaOriginalDaCampanha.remove(selecionado);
            System.out.println("Monstro excluído!");
        }
    }
}
