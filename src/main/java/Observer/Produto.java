package Observer;

import java.util.Observable;

public class Produto extends Observable {

    private String nome;
    private int quantidade;

    public Produto(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public void alterarEstoque(int novaQuantidade) {
        this.quantidade = novaQuantidade;
        setChanged();
        notifyObservers();
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", quantidade=" + quantidade +
                '}';
    }
}