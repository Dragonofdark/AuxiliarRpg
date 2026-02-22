package com.mycompany.auxiliarrpg.controller;

import com.mycompany.auxiliarrpg.model.Monstro;
import com.mycompany.auxiliarrpg.service.ImportadorService;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.fxml.Initializable;


public class EditorFichaMonstroController implements Initializable {
    @FXML private TextField txtNome;
    @FXML private TextField txtNivel;
    @FXML private TextField txtTipo;
    @FXML private TextField txtDesafio;
    @FXML private TextField txtHabitat;
    @FXML private TextArea txtDescricao;
    @FXML private ImageView imgAvatar;
    @FXML private TextField txtFraquezas;
    @FXML private TextField txtResistencias;
    @FXML private TextField txtImunidades;
    @FXML private TextField txtDrops;

    @FXML private TextField txtStatusNome;
    @FXML private TextField txtStatusValor;
    @FXML private ListView<String> listViewStatus;
    private ObservableList<String> statusView = FXCollections.observableArrayList();

    @FXML private TextArea txtNovaAcao;
    @FXML private ListView<String> listViewAcoes;
    private ObservableList<String> acoesView = FXCollections.observableArrayList();

    private Monstro monstroAtual;
    private boolean salvou = false;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listViewStatus.setItems(statusView);
        listViewAcoes.setItems(acoesView);
    }

    public void setMonstro(Monstro monstro) {
        this.monstroAtual = monstro;

        if (monstro != null) {
            txtNome.setText(monstro.getNome());
            txtNivel.setText(String.valueOf(monstro.getNivelAoDerrotar()));
            txtTipo.setText(monstro.getTipo());
            txtDesafio.setText(monstro.getDesafio());
            txtHabitat.setText(monstro.getHabitat());
            txtDescricao.setText(monstro.getDescricao());
            if (monstro.getFraquezas() != null) txtFraquezas.setText(String.join(", ", monstro.getFraquezas()));
            if (monstro.getResistencias() != null) txtResistencias.setText(String.join(", ", monstro.getResistencias()));
            if (monstro.getImunidades() != null) txtImunidades.setText(String.join(", ", monstro.getImunidades()));
            if (monstro.getDrops() != null) txtDrops.setText(String.join(", ", monstro.getDrops()));

            monstro.getStatus().forEach((chave, valor) -> {
                statusView.add(chave + ": " + valor);
            });

            acoesView.addAll(monstro.getAcoes());

        } else {
            this.monstroAtual = new Monstro();
        }
    }

    @FXML
    private void aoAdicionarStatus(ActionEvent event) {
        String chave = txtStatusNome.getText();
        String valor = txtStatusValor.getText();

        if (!chave.isEmpty() && !valor.isEmpty()) {
            monstroAtual.getStatus().put(chave, valor);
            statusView.add(chave + ": " + valor);
            txtStatusNome.clear();
            txtStatusValor.clear();
        }
    }

    @FXML
    private void aoAdicionarAcao(ActionEvent event) {
        String acao = txtNovaAcao.getText();

        if (!acao.isBlank()) {
            acoesView.add(acao);
            txtNovaAcao.clear();
        }
    }

    @FXML
    private void aoClicarSalvar(ActionEvent event) {
        if (txtNome.getText().isEmpty()) {
            mostrarAlerta("Erro", "O monstro precisa de um nome!");
            return;
        }

        try {
            if (!txtNivel.getText().isBlank()) {
                monstroAtual.setNivelAoDerrotar(Integer.parseInt(txtNivel.getText().trim()));
            } else {
                monstroAtual.setNivelAoDerrotar(0);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Erro de Digitação", "O campo 'Nível' deve conter apenas números inteiros.");
            return; // Impede de salvar se o usuário digitou letras no Nível
        }

        monstroAtual.setNome(txtNome.getText());
        monstroAtual.setNivelAoDerrotar(Integer.parseInt(txtNivel.getText()));
        monstroAtual.setTipo(txtTipo.getText());
        monstroAtual.setDesafio(txtDesafio.getText());
        monstroAtual.setHabitat(txtHabitat.getText());
        monstroAtual.setDescricao(txtDescricao.getText());
        monstroAtual.setFraquezas(textoParaLista(txtFraquezas.getText()));
        monstroAtual.setResistencias(textoParaLista(txtResistencias.getText()));
        monstroAtual.setImunidades(textoParaLista(txtImunidades.getText()));
        monstroAtual.setDrops(textoParaLista(txtDrops.getText()));
        monstroAtual.setAcoes(List.copyOf(acoesView));

        this.salvou = true;
        fecharJanela();
    }

    private List<String> textoParaLista(String texto) {
        if (texto == null || texto.isBlank()) {
            return FXCollections.observableArrayList();
        }

        return Arrays.stream(texto.split(","))
                .map(String::trim)
                .filter(item -> !item.isEmpty())
                .collect(Collectors.toList());
    }

    @FXML
    private void aoClicarCancelar(ActionEvent event) {
        this.salvou = false;
        fecharJanela();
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

                monstroAtual.setCaminhoImagem(caminhoSeguro);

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

    public Monstro getMonstro() {
        return monstroAtual;
    }
}
