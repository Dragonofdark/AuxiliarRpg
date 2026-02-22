package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Npc;
import com.mycompany.auxiliarrpg.service.ImportadorService;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class EditorFichaController implements Initializable {
    @FXML private TextField txtNome;
    @FXML private TextField txtFuncao;
    @FXML private TextField txtLocal;
    @FXML private TextArea txtDescricao;
    @FXML private ImageView imgAvatar;

    @FXML private TextField txtAtributoNome;
    @FXML private TextField txtAtributoValor;
    @FXML private ListView<String> listaAtributosVisuais;

    private Npc npcAtual;
    private File arquivoImagemSelecionado;
    private ObservableList<String> atributosView = FXCollections.observableArrayList();
    private boolean salvou = false;

    public void initialize(URL url, ResourceBundle rb) {
        listaAtributosVisuais.setItems(atributosView);
    }

    public void setNpc(Npc npc) {
        this.npcAtual = npc;

        if (npc != null) {
            txtNome.setText(npc.getNome());
            txtFuncao.setText(npc.getFuncao());
            txtLocal.setText(npc.getLocalizacao());
            txtDescricao.setText(npc.getDescricao());

            npc.getStatus().forEach((chave, valor) -> {
                atributosView.add(chave + ": " + valor);
            });

            if (npc.getCaminhoImagem() != null) {
                carregarImagemNaTela(new File(npc.getCaminhoImagem()));
            }
        } else {

            this.npcAtual = new Npc();
        }
    }

    @FXML
    private void aoClicarSalvar(ActionEvent event) {
        if (txtNome.getText().isEmpty()) {
            mostrarAlerta("Erro", "O personagem precisa de um nome!");
            return;
        }

        npcAtual.setNome(txtNome.getText());
        npcAtual.setFuncao(txtFuncao.getText());
        npcAtual.setLocalizacao(txtLocal.getText());
        npcAtual.setDescricao(txtDescricao.getText());

        if (arquivoImagemSelecionado != null) {
            npcAtual.setCaminhoImagem(arquivoImagemSelecionado.getAbsolutePath());
        }

        this.salvou = true;
        fecharJanela();
    }

    @FXML
    private void aoClicarCancelar(ActionEvent event) {
        this.salvou = false;
        fecharJanela();
    }

    @FXML
    private void aoAdicionarAtributo(ActionEvent event) {
        String chave = txtAtributoNome.getText();
        String valor = txtAtributoValor.getText();

        if (!chave.isEmpty() && !valor.isEmpty()) {
            npcAtual.adicionarStatus(chave, valor);

            atributosView.add(chave + ": " + valor);

            txtAtributoNome.clear();
            txtAtributoValor.clear();
            txtAtributoNome.requestFocus();
        }
    }

    private ImportadorService importadorService = new ImportadorService();

    @FXML
    private void aoSelecionarImagem(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Selecione a imagem do Personagem");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg")
        );

        File file = fileChooser.showOpenDialog(txtNome.getScene().getWindow());

        if (file != null) {
            try {

                String caminhoSeguro = importadorService.importarImagem(file);

                npcAtual.setCaminhoImagem(caminhoSeguro);

                Image image = new Image(new File(caminhoSeguro).toURI().toString());
                imgAvatar.setImage(image);

            } catch (IOException e) {
                mostrarAlerta("Erro", "Falha ao copiar a imagem: " + e.getMessage());
            }
        }
    }

    private void carregarImagemNaTela(File file) {
        Image image = new Image(file.toURI().toString());
        imgAvatar.setImage(image);
    }

    private void fecharJanela() {
        Stage stage = (Stage) txtNome.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public boolean isSalvou() {
        return salvou;
    }

    public Npc getNpc() {
        return npcAtual;
    }
}
