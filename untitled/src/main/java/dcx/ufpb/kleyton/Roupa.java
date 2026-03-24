package dcx.ufpb.kleyton;

import java.io.Serializable;

public class Roupa implements Serializable {
    private String codigo;
    private String nome;
    private String tamanho;
    private double preco;
    private int estoque;

    public Roupa(String codigo, String nome, String tamanho, double preco, int estoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.tamanho = tamanho;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getTamanho() { return tamanho; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return "Roupa{" +
                "codigo='" + codigo + '\'' +
                ", nome='" + nome + '\'' +
                ", tamanho='" + tamanho + '\'' +
                ", preco=" + preco +
                ", estoque=" + estoque +
                '}';
    }
}