package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.dao.ConexaoDAO;
import org.example.model.Penteado;
import org.example.util.Entrada;

import java.sql.SQLException;

public class PenteadoController {

    @FXML private TextField txtEstilo;
    @FXML private TextField txtComprimento;
    @FXML private TextField txtCor;
    @FXML private ListView<Penteado> lvPenteado;
    @FXML private Label lblMensagem;

    private final ConexaoDAO dao = new ConexaoDAO();
    private final ObservableList<Penteado> itens = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lvPenteado.setItems(itens);
        lvPenteado.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                preencherCampos(novo);
            }
        });
        listar();
    }

    @FXML
    private void cadastrar() {
        try {
            String estilo = Entrada.lerTexto(txtEstilo.getText(), "Estilo");
            double comprimento = Entrada.lerDouble(txtComprimento.getText(), "Comprimento (cm)");
            if (comprimento < 0) {
                throw new IllegalArgumentException("O comprimento não pode ser negativo.");
            }
            String cor = Entrada.lerTexto(txtCor.getText(), "Cor");
            Penteado obj = new Penteado(estilo, comprimento, cor);
            dao.inserirPenteado(obj);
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
            itens.setAll(dao.listarPenteado());
            lblMensagem.setText(itens.size() + " registro(s) lido(s) do banco.");
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void atualizar() {
        Penteado obj = lvPenteado.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para alterar.");
            return;
        }
        try {
            String estilo = Entrada.lerTexto(txtEstilo.getText(), "Estilo");
            double comprimento = Entrada.lerDouble(txtComprimento.getText(), "Comprimento (cm)");
            if (comprimento < 0) {
                throw new IllegalArgumentException("O comprimento não pode ser negativo.");
            }
            String cor = Entrada.lerTexto(txtCor.getText(), "Cor");
            obj.setEstilo(estilo);
            obj.setComprimentoCm(comprimento);
            obj.setCor(cor);
            dao.atualizarPenteado(obj);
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
        Penteado obj = lvPenteado.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para excluir.");
            return;
        }
        try {
            dao.excluirPenteado(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Excluído: " + obj);
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void limpar() {
        lvPenteado.getSelectionModel().clearSelection();
        limparCampos();
        lblMensagem.setText("Campos limpos.");
    }

    private void preencherCampos(Penteado obj) {
        txtEstilo.setText(obj.getEstilo());
        txtComprimento.setText(String.valueOf(obj.getComprimentoCm()));
        txtCor.setText(obj.getCor());
    }

    private void limparCampos() {
        txtEstilo.clear();
        txtComprimento.clear();
        txtCor.clear();
    }
}
