package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.dao.ConexaoDAO;
import org.example.model.Trilha;
import org.example.util.Entrada;

import java.sql.SQLException;

public class TrilhaController {

    @FXML private TextField txtNome;
    @FXML private TextField txtExtensao;
    @FXML private TextField txtDificuldade;
    @FXML private ListView<Trilha> lvTrilha;
    @FXML private Label lblMensagem;

    private final ConexaoDAO dao = new ConexaoDAO();
    private final ObservableList<Trilha> itens = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lvTrilha.setItems(itens);
        lvTrilha.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                preencherCampos(novo);
            }
        });
        listar();
    }

    @FXML
    private void cadastrar() {
        try {
            String nome = Entrada.lerTexto(txtNome.getText(), "Nome");
            double extensao = Entrada.lerDouble(txtExtensao.getText(), "Extensão (km)");
            if (extensao < 0) {
                throw new IllegalArgumentException("A extensão não pode ser negativa.");
            }
            int dificuldade = Entrada.lerInteiro(txtDificuldade.getText(), "Dificuldade (1 a 5)");
            if (dificuldade < 1 || dificuldade > 5) {
                throw new IllegalArgumentException("A dificuldade deve estar entre 1 e 5.");
            }
            Trilha obj = new Trilha(nome, extensao, dificuldade);
            dao.inserirTrilha(obj);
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
            itens.setAll(dao.listarTrilha());
            lblMensagem.setText(itens.size() + " registro(s) lido(s) do banco.");
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void atualizar() {
        Trilha obj = lvTrilha.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para alterar.");
            return;
        }
        try {
            String nome = Entrada.lerTexto(txtNome.getText(), "Nome");
            double extensao = Entrada.lerDouble(txtExtensao.getText(), "Extensão (km)");
            if (extensao < 0) {
                throw new IllegalArgumentException("A extensão não pode ser negativa.");
            }
            int dificuldade = Entrada.lerInteiro(txtDificuldade.getText(), "Dificuldade (1 a 5)");
            if (dificuldade < 1 || dificuldade > 5) {
                throw new IllegalArgumentException("A dificuldade deve estar entre 1 e 5.");
            }
            obj.setNome(nome);
            obj.setExtensaoKm(extensao);
            obj.setDificuldade(dificuldade);
            dao.atualizarTrilha(obj);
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
        Trilha obj = lvTrilha.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para excluir.");
            return;
        }
        try {
            dao.excluirTrilha(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Excluído: " + obj);
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void limpar() {
        lvTrilha.getSelectionModel().clearSelection();
        limparCampos();
        lblMensagem.setText("Campos limpos.");
    }

    private void preencherCampos(Trilha obj) {
        txtNome.setText(obj.getNome());
        txtExtensao.setText(String.valueOf(obj.getExtensaoKm()));
        txtDificuldade.setText(String.valueOf(obj.getDificuldade()));
    }

    private void limparCampos() {
        txtNome.clear();
        txtExtensao.clear();
        txtDificuldade.clear();
    }
}
