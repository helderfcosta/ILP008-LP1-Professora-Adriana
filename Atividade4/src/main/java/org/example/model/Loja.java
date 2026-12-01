package org.example.model;

public class Loja {
    private int id;
    private String nome;
    private String cidade;
    private int quantidadePecas;

    public Loja(String nome, String cidade, int quantidadePecas) {
        this.nome = nome;
        this.cidade = cidade;
        setQuantidadePecas(quantidadePecas);
    }

    public String receberPecas(int quantidade) {
        if (quantidade > 0) {
            quantidadePecas += quantidade;
            return quantidade + " peças recebidas na " + nome + ".";
        }
        return "A quantidade recebida deve ser maior que 0.";
    }

    public String venderPecas(int quantidade) {
        if (quantidade > 0 && quantidade <= quantidadePecas) {
            quantidadePecas -= quantidade;
            return quantidade + " peças vendidas.";
        }
        return "Estoque insuficiente para vender " + quantidade + " peças.";
    }

    public String exibirSituacao() {
        return "Loja " + nome + " (" + cidade + ") - Estoque: " + quantidadePecas + " peças";
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public int getQuantidadePecas() { return quantidadePecas; }
    public void setQuantidadePecas(int quantidadePecas) {
        this.quantidadePecas = Math.max(0, quantidadePecas);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "#" + id + " - " + descricao();
    }

    private String descricao() {
        return exibirSituacao();
    }
}
