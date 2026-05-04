package Observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProdutoTest {

    @Test
    void deveNotificarGerenteQuandoEstoqueAlterar() {
        Produto produto = new Produto("Arroz", 10);
        GerenteEstoque gerente = new GerenteEstoque("Gustavo");

        gerente.acompanharProduto(produto);
        produto.alterarEstoque(5);

        assertEquals(
                "Gustavo, estoque atualizado: Produto{nome='Arroz', quantidade=5}",
                gerente.getUltimaNotificacao()
        );
    }

    @Test
    void naoDeveNotificarGerenteNaoInscrito() {
        Produto produto = new Produto("Feijão", 20);
        GerenteEstoque gerente = new GerenteEstoque("Márcio");

        produto.alterarEstoque(12);

        assertEquals(null, gerente.getUltimaNotificacao());
    }
}