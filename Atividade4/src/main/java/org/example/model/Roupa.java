package org.example.model;

public class Roupa {
    private int id;
    private String tipo;
    private String tamanho;
    private double preco;

    public Roupa(String tipo, String tamanho, double preco) {
        this.tipo = tipo;
        this.tamanho = tamanho;
        setPreco(preco);
    }

    public String aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * percentual / 100);
            return String.format("Desconto de %.0f%% aplicado. Novo preço: R$ %.2f", percentual, preco);
        }
        return "Percentual de desconto inválido (use de 1 a 100).";
    }

    public double calcularParcela(int quantidadeParcelas) {
        if (quantidadeParcelas <= 0) {
            return preco;
        }
        return preco / quantidadeParcelas;
    }

    public String exibirEtiqueta() {
        return String.format("[%s - Tam. %s - R$ %.2f]", tipo, tamanho, preco);
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getTamanho() { return tamanho; }
    public void setTamanho(String tamanho) { this.tamanho = tamanho; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = Math.max(0, preco); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "#" + id + " - " + descricao();
    }

    private String descricao() {
        return exibirEtiqueta();
    }
}
