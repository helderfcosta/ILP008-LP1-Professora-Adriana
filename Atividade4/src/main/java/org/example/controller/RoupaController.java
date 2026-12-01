package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.dao.ConexaoDAO;
import org.example.model.Roupa;
import org.example.util.Entrada;

import java.sql.SQLException;

public class RoupaController {

    @FXML private TextField txtTipo;
    @FXML private TextField txtTamanho;
    @FXML private TextField txtPreco;
    @FXML private ListView<Roupa> lvRoupa;
    @FXML private Label lblMensagem;

    private final ConexaoDAO dao = new ConexaoDAO();
    private final ObservableList<Roupa> itens = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lvRoupa.setItems(itens);
        lvRoupa.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                preencherCampos(novo);
            }
        });
        listar();
    }

    @FXML
    private void cadastrar() {
        try {
            String tipo = Entrada.lerTexto(txtTipo.getText(), "Tipo");
            String tamanho = Entrada.lerTexto(txtTamanho.getText(), "Tamanho");
            double preco = Entrada.lerDouble(txtPreco.getText(), "Preço (R$)");
            if (preco < 0) {
                throw new IllegalArgumentException("O preço não pode ser negativo.");
            }
            Roupa obj = new Roupa(tipo, tamanho, preco);
            dao.inserirRoupa(obj);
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
            itens.setAll(dao.listarRoupa());
            lblMensagem.setText(itens.size() + " registro(s) lido(s) do banco.");
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void atualizar() {
        Roupa obj = lvRoupa.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para alterar.");
            return;
        }
        try {
            String tipo = Entrada.lerTexto(txtTipo.getText(), "Tipo");
            String tamanho = Entrada.lerTexto(txtTamanho.getText(), "Tamanho");
            double preco = Entrada.lerDouble(txtPreco.getText(), "Preço (R$)");
            if (preco < 0) {
                throw new IllegalArgumentException("O preço não pode ser negativo.");
            }
            obj.setTipo(tipo);
            obj.setTamanho(tamanho);
            obj.setPreco(preco);
            dao.atualizarRoupa(obj);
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
        Roupa obj = lvRoupa.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para excluir.");
            return;
        }
        try {
            dao.excluirRoupa(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Excluído: " + obj);
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void limpar() {
        lvRoupa.getSelectionModel().clearSelection();
        limparCampos();
        lblMensagem.setText("Campos limpos.");
    }

    private void preencherCampos(Roupa obj) {
        txtTipo.setText(obj.getTipo());
        txtTamanho.setText(obj.getTamanho());
        txtPreco.setText(String.valueOf(obj.getPreco()));
    }

    private void limparCampos() {
        txtTipo.clear();
        txtTamanho.clear();
        txtPreco.clear();
    }
}
