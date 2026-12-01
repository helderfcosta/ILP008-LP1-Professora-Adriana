# Atividade 4 - Diagrama UML de classes (itens que vão para o banco de dados)

```mermaid
classDiagram
    class Loja {
        -int id
        -String nome
        -String cidade
        -int quantidadePecas
        +receberPecas(int quantidade) String
        +venderPecas(int quantidade) String
        +exibirSituacao() String
    }
    class Roupa {
        -int id
        -String tipo
        -String tamanho
        -double preco
        +aplicarDesconto(double percentual) String
        +calcularParcela(int quantidadeParcelas) double
        +exibirEtiqueta() String
    }
    class Manequim {
        -int id
        -double altura
        -int anguloGiro
        -Roupa roupaAtual
        +vestir(Roupa roupa) String
        +despir() String
        +girar(int graus) String
    }
    class Bicicleta {
        -int id
        -String marca
        -int marchaAtual
        -double velocidade
        +pedalar(double incremento) String
        +frear() String
        +trocarMarcha(int novaMarcha) String
    }
    class Trilha {
        -int id
        -String nome
        -double extensaoKm
        -int dificuldade
        +calcularTempo(double velocidadeMediaKmH) double
        +classificar() String
        +descrever() String
    }
    class Penteado {
        -int id
        -String estilo
        -double comprimentoCm
        -String cor
        +cortar(double cm) String
        +crescer(double cm) String
        +pintar(String novaCor) String
    }

    Manequim --> "0..1" Roupa : veste
```
