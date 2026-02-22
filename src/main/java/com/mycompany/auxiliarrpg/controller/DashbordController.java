package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Campanha;
import com.mycompany.auxiliarrpg.model.Monstro;
import com.mycompany.auxiliarrpg.service.ArquivoService;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;


public class DashbordController implements Initializable {
    @FXML
    private ListView<Campanha> listaCampanhas;

    @FXML
    private TextField txtNomeNovaCampanha;

    @FXML
    private TextField txtSistema;

    @FXML
    private Button btnCarregar;

    private ObservableList<Campanha> campanhasData = FXCollections.observableArrayList();

    private Campanha campanhaSelecionada;

    private List<Campanha> listadeCampanhas;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        listaCampanhas.setItems(campanhasData);

        carregarCampanhasSalvas();

        listaCampanhas.setOnMouseClicked(this::aoSelecionarCampanha);
    }

    @FXML
    private void aoClicarCarregar(ActionEvent event) {
        if (campanhaSelecionada == null) {
            mostrarAlerta("Atenção", "Selecione uma campanha na lista primeiro.");
            return;
        }

        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/menu_principal.fxml"));
            javafx.scene.Parent root = loader.load();

            MenuPrincipalController controller = loader.getController();
            controller.setCampanha(campanhaSelecionada);

            javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            javafx.scene.Scene scene = new javafx.scene.Scene(root, 1000, 700);

             String css = getClass().getResource("/com/mycompany/auxiliarrpg/fxml/css/style.css").toExternalForm();
             scene.getStylesheets().add(css);

            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta("Erro", "Não foi possível abrir o Menu Principal: " + e.getMessage());
        }
    }

    @FXML
    private void aoClicarSair(ActionEvent event) {
        System.exit(0);
    }

    private void aoSelecionarCampanha(MouseEvent event) {
        campanhaSelecionada = listaCampanhas.getSelectionModel().getSelectedItem();

        if (campanhaSelecionada != null) {
            btnCarregar.setDisable(false);
        }
    }

    private ArquivoService arquivoService = new ArquivoService();

    private void carregarCampanhasSalvas() {

        campanhasData.clear();

        List<Campanha> doDisco = arquivoService.listarTodasCampanhas();

        campanhasData.addAll(doDisco);
    }

    @FXML
    private void aoClicarCriar(ActionEvent event) {

        String nome = txtNomeNovaCampanha.getText();
        String sistema = txtSistema.getText();

        if (nome == null || nome.trim().isEmpty() || sistema == null || sistema.trim().isEmpty()) {
            mostrarAlerta("Erro", "O nome da campanha ou o sistema não podem estar vazios!");
            return;
        }

        Campanha nova = new Campanha(nome, sistema);

        try {
            arquivoService.salvarCampanha(nova);

            campanhasData.add(nova);

            txtNomeNovaCampanha.clear();

            System.out.println("Campanha criada com sucesso: " + nome);

        } catch (IOException e) {
            mostrarAlerta("Erro", "Não foi possível salvar o arquivo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void aoClicarExcluir(ActionEvent event) {
        if (campanhaSelecionada == null) {
            mostrarAlerta("Atenção", "Selecione uma campanha na lista primeiro.");
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar Exclusão");
        confirmacao.setHeaderText("Excluir a campanha: " + campanhaSelecionada.getTitulo() + "?");
        confirmacao.setContentText("Você tem certeza? Isso apagará o arquivo .json permanentemente e não pode ser desfeito.");

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == javafx.scene.control.ButtonType.OK) {

                arquivoService.excluirCampanha(campanhaSelecionada);

                campanhasData.remove(campanhaSelecionada);

                campanhaSelecionada = null;
                btnCarregar.setDisable(true);

                System.out.println("Campanha excluída com sucesso.");
            }
        });
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

}
