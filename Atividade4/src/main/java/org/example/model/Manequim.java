package org.example.model;

public class Manequim {
    private int id;
    private double altura;
    private int anguloGiro;
    private Roupa roupaAtual;

    public Manequim(double altura) {
        this.altura = Math.max(0, altura);
        this.anguloGiro = 0;
        this.roupaAtual = null;
    }

    public String vestir(Roupa roupa) {
        if (roupa == null) {
            return "Nenhuma roupa informada.";
        }
        roupaAtual = roupa;
        return "Manequim vestiu: " + roupa.getTipo() + " (" + roupa.getTamanho() + ").";
    }

    public String despir() {
        if (roupaAtual == null) {
            return "O manequim já está sem roupa.";
        }
        String mensagem = "Manequim tirou: " + roupaAtual.getTipo() + ".";
        roupaAtual = null;
        return mensagem;
    }

    public String girar(int graus) {

        anguloGiro = ((anguloGiro + graus) % 360 + 360) % 360;
        return "Manequim girou. Ângulo atual: " + anguloGiro + " graus.";
    }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = Math.max(0, altura); }
    public int getAnguloGiro() { return anguloGiro; }
    public void setAnguloGiro(int anguloGiro) { this.anguloGiro = ((anguloGiro % 360) + 360) % 360; }
    public Roupa getRoupaAtual() { return roupaAtual; }
    public void setRoupaAtual(Roupa roupaAtual) { this.roupaAtual = roupaAtual; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "#" + id + " - " + descricao();
    }

    private String descricao() {
        String roupa = (roupaAtual == null) ? "sem roupa" : "vestindo " + roupaAtual.getTipo();
        return String.format("Manequim %.0f cm - ângulo %d° - %s", altura, anguloGiro, roupa);
    }
}
