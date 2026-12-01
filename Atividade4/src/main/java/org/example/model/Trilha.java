package org.example.model;

public class Trilha {
    private int id;
    private String nome;
    private double extensaoKm;
    private int dificuldade;

    public Trilha(String nome, double extensaoKm, int dificuldade) {
        this.nome = nome;
        setExtensaoKm(extensaoKm);
        setDificuldade(dificuldade);
    }

    public double calcularTempo(double velocidadeMediaKmH) {
        if (velocidadeMediaKmH <= 0) {
            return 0;
        }
        return extensaoKm / velocidadeMediaKmH;
    }

    public String classificar() {
        if (dificuldade <= 2) {
            return "Fácil";
        } else if (dificuldade <= 4) {
            return "Moderada";
        }
        return "Difícil";
    }

    public String descrever() {
        return String.format("Trilha %s: %.1f km, nível %s.", nome, extensaoKm, classificar());
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getExtensaoKm() { return extensaoKm; }
    public void setExtensaoKm(double extensaoKm) { this.extensaoKm = Math.max(0, extensaoKm); }
    public int getDificuldade() { return dificuldade; }
    public void setDificuldade(int dificuldade) { this.dificuldade = Math.max(1, Math.min(5, dificuldade)); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "#" + id + " - " + descricao();
    }

    private String descricao() {
        return descrever();
    }
}
