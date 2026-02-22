package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Campanha;
import com.google.gson.Gson;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ResourceBundle;

import com.mycompany.auxiliarrpg.service.ArquivoService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MenuPrincipalController implements Initializable {
    @FXML private Label lblTituloCampanha;
    @FXML private Label lblSistema;

    @FXML private StackPane areaConteudo;

    private Campanha campanhaAtual;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    public void setCampanha(Campanha campanha) {
        this.campanhaAtual = campanha;

        if (campanha != null) {
            lblTituloCampanha.setText(campanha.getTitulo());
            lblSistema.setText(campanha.getSistema());

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/home_campanha.fxml"));
                Parent novaTela = loader.load();

                HomeCampanhaController controller = loader.getController();
                controller.setCampanha(campanhaAtual);

                areaConteudo.getChildren().clear();
                areaConteudo.getChildren().add(novaTela);

            } catch (IOException e) {
                System.err.println("Erro ao carregar a tela Home.");
                e.printStackTrace();
            }
        }
    }

    private final String CAMINHO_BASE = "/com/mycompany/auxiliarrpg/fxml/";

    @FXML
    private void irParaNpcs(ActionEvent event) {
        System.out.println("Navegando para NPCs...");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(CAMINHO_BASE + "lista_npcs.fxml"));
            Parent novaTela = loader.load();

            ListaNpcsController controller = loader.getController();
            controller.setListaNpcs(campanhaAtual.getListaNpcs());

            areaConteudo.getChildren().clear();
            areaConteudo.getChildren().add(novaTela);

        } catch (IOException e) {
            mostrarAlerta("Erro", "Não foi possível abrir a lista de NPCs.");
            e.printStackTrace();
        }
    }

    @FXML
    private void irParaBestiario(ActionEvent event) {
        System.out.println("Navegando para Monstros...");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(CAMINHO_BASE + "lista_monstros.fxml"));
            Parent novaTela = loader.load();

            ListaMonstrosController controller = loader.getController();
            controller.setListaMonstros(campanhaAtual.getBestiario());

            areaConteudo.getChildren().clear();
            areaConteudo.getChildren().add(novaTela);

        } catch (IOException e) {
            mostrarAlerta("Erro", "Não foi possível abrir o Bestiário.");
            e.printStackTrace();
        }
    }

    @FXML
    private void irParaAnotacoes(ActionEvent event) {
        System.out.println("Navegando para o Diário...");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(CAMINHO_BASE + "diario.fxml"));
            Parent novaTela = loader.load();

            DiarioController controller = loader.getController();
            controller.setDados(campanhaAtual);

            areaConteudo.getChildren().clear();
            areaConteudo.getChildren().add(novaTela);

        } catch (IOException e) {
            mostrarAlerta("Erro", "Não foi possível abrir o Diário.");
            e.printStackTrace();
        }
    }

    @FXML
    private void salvarCampanha(ActionEvent event) {
        if (campanhaAtual == null) {
            mostrarAlerta("Erro", "Nenhuma campanha carregada para salvar.");
            return;
        }

        try {

            ArquivoService arquivoService = new ArquivoService();
            arquivoService.salvarCampanha(campanhaAtual);

            mostrarAlerta("Sucesso", "Campanha salva com sucesso na pasta 'meus_saves'!");

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Erro", "Falha ao salvar: " + e.getMessage());
        }
    }

    @FXML
    private void voltarAoDashboard(ActionEvent event) {
        System.out.println("Voltando para o Dashboard...");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) lblTituloCampanha.getScene().getWindow();

            javafx.scene.Scene scene = new javafx.scene.Scene(root, 800, 600);

            String css = getClass().getResource("/com/mycompany/auxiliarrpg/fxml/css/style.css").toExternalForm();
            scene.getStylesheets().add(css);

            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
