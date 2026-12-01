package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.example.dao.ConexaoDAO;
import org.example.model.Manequim;
import org.example.model.Roupa;
import org.example.util.Entrada;

import java.sql.SQLException;

public class ManequimController {

    @FXML private TextField txtAltura;
    @FXML private TextField txtAngulo;
    @FXML private ComboBox<Roupa> cbRoupa;
    @FXML private ListView<Manequim> lvManequim;
    @FXML private Label lblMensagem;

    private final ConexaoDAO dao = new ConexaoDAO();
    private final ObservableList<Manequim> itens = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        lvManequim.setItems(itens);
        lvManequim.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                preencherCampos(novo);
            }
        });
        cbRoupa.setOnShowing(e -> carregarRoupas());
        carregarRoupas();
        listar();
    }

    private void carregarRoupas() {
        Roupa escolhida = cbRoupa.getValue();
        try {
            cbRoupa.getItems().setAll(dao.listarRoupa());
            if (escolhida != null) {
                for (Roupa r : cbRoupa.getItems()) {
                    if (r.getId() == escolhida.getId()) {
                        cbRoupa.setValue(r);
                    }
                }
            }
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void cadastrar() {
        try {
            double altura = Entrada.lerDouble(txtAltura.getText(), "Altura (cm)");
            if (altura <= 0) {
                throw new IllegalArgumentException("A altura deve ser maior que 0.");
            }
            int angulo = Entrada.lerInteiro(txtAngulo.getText(), "Ângulo de giro (0 a 359)");
            if (angulo < 0 || angulo > 359) {
                throw new IllegalArgumentException("O ângulo deve estar entre 0 e 359.");
            }
            Manequim obj = new Manequim(altura);
            obj.setAnguloGiro(angulo);
            obj.setRoupaAtual(cbRoupa.getValue());
            dao.inserirManequim(obj);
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
            itens.setAll(dao.listarManequim());
            lblMensagem.setText(itens.size() + " registro(s) lido(s) do banco.");
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void atualizar() {
        Manequim obj = lvManequim.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para alterar.");
            return;
        }
        try {
            double altura = Entrada.lerDouble(txtAltura.getText(), "Altura (cm)");
            if (altura <= 0) {
                throw new IllegalArgumentException("A altura deve ser maior que 0.");
            }
            int angulo = Entrada.lerInteiro(txtAngulo.getText(), "Ângulo de giro (0 a 359)");
            if (angulo < 0 || angulo > 359) {
                throw new IllegalArgumentException("O ângulo deve estar entre 0 e 359.");
            }
            obj.setAltura(altura);
            obj.setAnguloGiro(angulo);
            obj.setRoupaAtual(cbRoupa.getValue());
            dao.atualizarManequim(obj);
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
        Manequim obj = lvManequim.getSelectionModel().getSelectedItem();
        if (obj == null) {
            lblMensagem.setText("Selecione um item na lista para excluir.");
            return;
        }
        try {
            dao.excluirManequim(obj);
            limparCampos();
            listar();
            lblMensagem.setText("Excluído: " + obj);
        } catch (SQLException e) {
            lblMensagem.setText("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void semRoupa() {
        cbRoupa.getSelectionModel().clearSelection();
        cbRoupa.setValue(null);
    }

    @FXML
    private void limpar() {
        lvManequim.getSelectionModel().clearSelection();
        limparCampos();
        lblMensagem.setText("Campos limpos.");
    }

    private void preencherCampos(Manequim obj) {
        txtAltura.setText(String.valueOf(obj.getAltura()));
        txtAngulo.setText(String.valueOf(obj.getAnguloGiro()));
        cbRoupa.setValue(null);
        if (obj.getRoupaAtual() != null) {
            for (Roupa r : cbRoupa.getItems()) {
                if (r.getId() == obj.getRoupaAtual().getId()) {
                    cbRoupa.setValue(r);
                }
            }
        }
    }

    private void limparCampos() {
        txtAltura.clear();
        txtAngulo.clear();
        cbRoupa.setValue(null);
    }
}
