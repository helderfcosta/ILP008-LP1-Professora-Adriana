package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.dao.ConexaoDAO;
import org.example.model.Bicicleta;
import org.example.util.Entrada;

import java.sql.SQLException;

public class BicicletaController {

    @FXML private TextField txtMarca;
    @FXML private TextField txtMarcha;
    @FXML private TextField txtVelocidade;
    @FXML private ListView<Bicicleta> lvBicicleta;
    @FXML private Label lblMensagem;

    private final ConexaoDAO dao = new ConexaoDAO();
    private final ObservableList<Bicicleta> itens = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lvBicicleta.setItems(itens);
        lvBicicleta.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                preencherCampos(novo);
            }
        });
        listar();
    }

    @FXML
    private void cadastrar() {
        try {
            String marca = Entrada.lerTexto(txtMarca.getText(), "Marca");
            int marcha = Entrada.lerInteiro(txtMarcha.getText(), "Marcha atual (1 a 21)");
            if (marcha < 1 || marcha > 21) {
                throw new IllegalArgumentException("A marcha deve estar entre 1 e 21.");
            }
            double velocidade = Entrada.lerDouble(txtVelocidade.getText(), "Velocidade (km/h)");
            if (velocidade < 0) {
                throw new IllegalArgumentException("A velocidade não pode ser negativa.");
            }
            Bicicleta obj = new Bicicleta(marca);
            obj.setMarchaAtual(marcha);
            obj.setVelocidade(velocidade);
            dao.inserirBicicleta(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Cadastrado: " + obj);
        } catch (IllegalArgumentException e) {
            lblMensagem.setText(e.getMessage());
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void listar() {
        try {
            itens.setAll(dao.listarBicicleta());
            lblMensagem.setText(itens.size() + " registro(s) lido(s) do banco.");
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void atualizar() {
        Bicicleta obj = lvBicicleta.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para alterar.");
            return;
        }
        try {
            String marca = Entrada.lerTexto(txtMarca.getText(), "Marca");
            int marcha = Entrada.lerInteiro(txtMarcha.getText(), "Marcha atual (1 a 21)");
            if (marcha < 1 || marcha > 21) {
                throw new IllegalArgumentException("A marcha deve estar entre 1 e 21.");
            }
            double velocidade = Entrada.lerDouble(txtVelocidade.getText(), "Velocidade (km/h)");
            if (velocidade < 0) {
                throw new IllegalArgumentException("A velocidade não pode ser negativa.");
            }
            obj.setMarca(marca);
            obj.setMarchaAtual(marcha);
            obj.setVelocidade(velocidade);
            dao.atualizarBicicleta(obj);
            listar();
            lblMensagem.setText("Atualizado: " + obj);
        } catch (IllegalArgumentException e) {
            lblMensagem.setText(e.getMessage());
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void excluir() {
        Bicicleta obj = lvBicicleta.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para excluir.");
            return;
        }
        try {
            dao.excluirBicicleta(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Excluído: " + obj);
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void limpar() {
        lvBicicleta.getSelectionModel().clearSelection();
        limparCampos();
        lblMensagem.setText("Campos limpos.");
    }

    private void preencherCampos(Bicicleta obj) {
        txtMarca.setText(obj.getMarca());
        txtMarcha.setText(String.valueOf(obj.getMarchaAtual()));
        txtVelocidade.setText(String.valueOf(obj.getVelocidade()));
    }

    private void limparCampos() {
        txtMarca.clear();
        txtMarcha.clear();
        txtVelocidade.clear();
    }
}
