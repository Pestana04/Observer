package Observer;

import java.util.Observable;
import java.util.Observer;

public class GerenteEstoque implements Observer {

    private String nome;
    private String ultimaNotificacao;

    public GerenteEstoque(String nome) {
        this.nome = nome;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public void acompanharProduto(Produto produto) {
        produto.addObserver(this);
    }

    @Override
    public void update(Observable produto, Object arg) {
        this.ultimaNotificacao = this.nome + ", estoque atualizado: " + produto.toString();
    }
}