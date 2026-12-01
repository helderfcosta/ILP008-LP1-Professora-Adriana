package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.dao.ConexaoDAO;
import org.example.model.Loja;
import org.example.util.Entrada;

import java.sql.SQLException;

public class LojaController {

    @FXML private TextField txtNome;
    @FXML private TextField txtCidade;
    @FXML private TextField txtQuantidade;
    @FXML private ListView<Loja> lvLoja;
    @FXML private Label lblMensagem;

    private final ConexaoDAO dao = new ConexaoDAO();
    private final ObservableList<Loja> itens = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lvLoja.setItems(itens);
        lvLoja.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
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
            String cidade = Entrada.lerTexto(txtCidade.getText(), "Cidade");
            int quantidade = Entrada.lerInteiro(txtQuantidade.getText(), "Quantidade de peças");
            if (quantidade < 0) {
                throw new IllegalArgumentException("A quantidade de peças não pode ser negativa.");
            }
            Loja obj = new Loja(nome, cidade, quantidade);
            dao.inserirLoja(obj);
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
            itens.setAll(dao.listarLoja());
            lblMensagem.setText(itens.size() + " registro(s) lido(s) do banco.");
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void atualizar() {
        Loja obj = lvLoja.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para alterar.");
            return;
        }
        try {
            String nome = Entrada.lerTexto(txtNome.getText(), "Nome");
            String cidade = Entrada.lerTexto(txtCidade.getText(), "Cidade");
            int quantidade = Entrada.lerInteiro(txtQuantidade.getText(), "Quantidade de peças");
            if (quantidade < 0) {
                throw new IllegalArgumentException("A quantidade de peças não pode ser negativa.");
            }
            obj.setNome(nome);
            obj.setCidade(cidade);
            obj.setQuantidadePecas(quantidade);
            dao.atualizarLoja(obj);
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
        Loja obj = lvLoja.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para excluir.");
            return;
        }
        try {
            dao.excluirLoja(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Excluído: " + obj);
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void limpar() {
        lvLoja.getSelectionModel().clearSelection();
        limparCampos();
        lblMensagem.setText("Campos limpos.");
    }

    private void preencherCampos(Loja obj) {
        txtNome.setText(obj.getNome());
        txtCidade.setText(obj.getCidade());
        txtQuantidade.setText(String.valueOf(obj.getQuantidadePecas()));
    }

    private void limparCampos() {
        txtNome.clear();
        txtCidade.clear();
        txtQuantidade.clear();
    }
}
