package Exercicio;

public class Produto {

    private int codigo;
    private String nome;
    private String tamanho;
    private String cor;
    private double valor;
    private int estoque;

    // GETTERS E SETTERS
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public int getEstoque() {
        return estoque;
    }

    // MÉTODO DE VENDA
    public double vender(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
            return valor * quantidade;
        } else {
            return -1;
        }
    }
}


