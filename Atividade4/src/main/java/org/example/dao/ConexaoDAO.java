package org.example.dao;

import org.example.model.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ConexaoDAO {

    private ConfigBD config;

    private Connection conectar() throws SQLException {
        try {
            if (config == null) {
                config = new ConfigBD();
            }
        } catch (IllegalStateException e) {
            throw new SQLException(e.getMessage());
        }
        return DriverManager.getConnection(config.getUrl());
    }

    public void inserirLoja(Loja obj) throws SQLException {
        String sql = "INSERT INTO loja (nome, cidade, quantidade_pecas) VALUES (?, ?, ?) RETURNING id_loja";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNome());
            ps.setString(2, obj.getCidade());
            ps.setInt(3, obj.getQuantidadePecas());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obj.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Loja> listarLoja() throws SQLException {
        List<Loja> lista = new ArrayList<>();
        String sql = "SELECT * FROM loja ORDER BY id_loja";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Loja obj = new Loja(rs.getString("nome"), rs.getString("cidade"), rs.getInt("quantidade_pecas"));
                obj.setId(rs.getInt("id_loja"));
                lista.add(obj);
            }
        }
        return lista;
    }

    public void atualizarLoja(Loja obj) throws SQLException {
        String sql = "UPDATE loja SET nome = ?, cidade = ?, quantidade_pecas = ? WHERE id_loja = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNome());
            ps.setString(2, obj.getCidade());
            ps.setInt(3, obj.getQuantidadePecas());
            ps.setInt(4, obj.getId());
            ps.executeUpdate();
        }
    }

    public void excluirLoja(Loja obj) throws SQLException {
        String sql = "DELETE FROM loja WHERE id_loja = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            ps.executeUpdate();
        }
    }

    public void inserirRoupa(Roupa obj) throws SQLException {
        String sql = "INSERT INTO roupa (tipo, tamanho, preco) VALUES (?, ?, ?) RETURNING id_roupa";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getTipo());
            ps.setString(2, obj.getTamanho());
            ps.setDouble(3, obj.getPreco());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obj.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Roupa> listarRoupa() throws SQLException {
        List<Roupa> lista = new ArrayList<>();
        String sql = "SELECT * FROM roupa ORDER BY id_roupa";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Roupa obj = new Roupa(rs.getString("tipo"), rs.getString("tamanho"), rs.getDouble("preco"));
                obj.setId(rs.getInt("id_roupa"));
                lista.add(obj);
            }
        }
        return lista;
    }

    public void atualizarRoupa(Roupa obj) throws SQLException {
        String sql = "UPDATE roupa SET tipo = ?, tamanho = ?, preco = ? WHERE id_roupa = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getTipo());
            ps.setString(2, obj.getTamanho());
            ps.setDouble(3, obj.getPreco());
            ps.setInt(4, obj.getId());
            ps.executeUpdate();
        }
    }

    public void excluirRoupa(Roupa obj) throws SQLException {
        String sql = "DELETE FROM roupa WHERE id_roupa = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            ps.executeUpdate();
        }
    }

    public void inserirBicicleta(Bicicleta obj) throws SQLException {
        String sql = "INSERT INTO bicicleta (marca, marcha_atual, velocidade) VALUES (?, ?, ?) RETURNING id_bicicleta";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getMarca());
            ps.setInt(2, obj.getMarchaAtual());
            ps.setDouble(3, obj.getVelocidade());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obj.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Bicicleta> listarBicicleta() throws SQLException {
        List<Bicicleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicleta ORDER BY id_bicicleta";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Bicicleta obj = new Bicicleta(rs.getString("marca"));
                obj.setMarchaAtual(rs.getInt("marcha_atual"));
                obj.setVelocidade(rs.getDouble("velocidade"));
                obj.setId(rs.getInt("id_bicicleta"));
                lista.add(obj);
            }
        }
        return lista;
    }

    public void atualizarBicicleta(Bicicleta obj) throws SQLException {
        String sql = "UPDATE bicicleta SET marca = ?, marcha_atual = ?, velocidade = ? WHERE id_bicicleta = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getMarca());
            ps.setInt(2, obj.getMarchaAtual());
            ps.setDouble(3, obj.getVelocidade());
            ps.setInt(4, obj.getId());
            ps.executeUpdate();
        }
    }

    public void excluirBicicleta(Bicicleta obj) throws SQLException {
        String sql = "DELETE FROM bicicleta WHERE id_bicicleta = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            ps.executeUpdate();
        }
    }

    public void inserirTrilha(Trilha obj) throws SQLException {
        String sql = "INSERT INTO trilha (nome, extensao_km, dificuldade) VALUES (?, ?, ?) RETURNING id_trilha";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNome());
            ps.setDouble(2, obj.getExtensaoKm());
            ps.setInt(3, obj.getDificuldade());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obj.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Trilha> listarTrilha() throws SQLException {
        List<Trilha> lista = new ArrayList<>();
        String sql = "SELECT * FROM trilha ORDER BY id_trilha";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Trilha obj = new Trilha(rs.getString("nome"), rs.getDouble("extensao_km"), rs.getInt("dificuldade"));
                obj.setId(rs.getInt("id_trilha"));
                lista.add(obj);
            }
        }
        return lista;
    }

    public void atualizarTrilha(Trilha obj) throws SQLException {
        String sql = "UPDATE trilha SET nome = ?, extensao_km = ?, dificuldade = ? WHERE id_trilha = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNome());
            ps.setDouble(2, obj.getExtensaoKm());
            ps.setInt(3, obj.getDificuldade());
            ps.setInt(4, obj.getId());
            ps.executeUpdate();
        }
    }

    public void excluirTrilha(Trilha obj) throws SQLException {
        String sql = "DELETE FROM trilha WHERE id_trilha = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            ps.executeUpdate();
        }
    }

    public void inserirPenteado(Penteado obj) throws SQLException {
        String sql = "INSERT INTO penteado (estilo, comprimento_cm, cor) VALUES (?, ?, ?) RETURNING id_penteado";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getEstilo());
            ps.setDouble(2, obj.getComprimentoCm());
            ps.setString(3, obj.getCor());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obj.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Penteado> listarPenteado() throws SQLException {
        List<Penteado> lista = new ArrayList<>();
        String sql = "SELECT * FROM penteado ORDER BY id_penteado";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Penteado obj = new Penteado(rs.getString("estilo"), rs.getDouble("comprimento_cm"), rs.getString("cor"));
                obj.setId(rs.getInt("id_penteado"));
                lista.add(obj);
            }
        }
        return lista;
    }

    public void atualizarPenteado(Penteado obj) throws SQLException {
        String sql = "UPDATE penteado SET estilo = ?, comprimento_cm = ?, cor = ? WHERE id_penteado = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getEstilo());
            ps.setDouble(2, obj.getComprimentoCm());
            ps.setString(3, obj.getCor());
            ps.setInt(4, obj.getId());
            ps.executeUpdate();
        }
    }

    public void excluirPenteado(Penteado obj) throws SQLException {
        String sql = "DELETE FROM penteado WHERE id_penteado = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            ps.executeUpdate();
        }
    }

    public void inserirManequim(Manequim obj) throws SQLException {
        String sql = "INSERT INTO manequim (altura, angulo_giro, id_roupa) VALUES (?, ?, ?) RETURNING id_manequim";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, obj.getAltura());
            ps.setInt(2, obj.getAnguloGiro());
            definirRoupa(ps, 3, obj.getRoupaAtual());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    obj.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Manequim> listarManequim() throws SQLException {
        List<Manequim> lista = new ArrayList<>();
        String sql = "SELECT m.id_manequim, m.altura, m.angulo_giro, "
                + "r.id_roupa, r.tipo, r.tamanho, r.preco "
                + "FROM manequim m LEFT JOIN roupa r ON r.id_roupa = m.id_roupa "
                + "ORDER BY m.id_manequim";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Manequim obj = new Manequim(rs.getDouble("altura"));
                obj.setAnguloGiro(rs.getInt("angulo_giro"));
                obj.setId(rs.getInt("id_manequim"));
                int idRoupa = rs.getInt("id_roupa");
                if (!rs.wasNull()) {
                    Roupa roupa = new Roupa(rs.getString("tipo"), rs.getString("tamanho"), rs.getDouble("preco"));
                    roupa.setId(idRoupa);
                    obj.setRoupaAtual(roupa);
                }
                lista.add(obj);
            }
        }
        return lista;
    }

    public void atualizarManequim(Manequim obj) throws SQLException {
        String sql = "UPDATE manequim SET altura = ?, angulo_giro = ?, id_roupa = ? WHERE id_manequim = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, obj.getAltura());
            ps.setInt(2, obj.getAnguloGiro());
            definirRoupa(ps, 3, obj.getRoupaAtual());
            ps.setInt(4, obj.getId());
            ps.executeUpdate();
        }
    }

    public void excluirManequim(Manequim obj) throws SQLException {
        String sql = "DELETE FROM manequim WHERE id_manequim = ?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            ps.executeUpdate();
        }
    }

    private void definirRoupa(PreparedStatement ps, int posicao, Roupa roupa) throws SQLException {
        if (roupa == null) {
            ps.setNull(posicao, Types.INTEGER);
        } else {
            ps.setInt(posicao, roupa.getId());
        }
    }
}
