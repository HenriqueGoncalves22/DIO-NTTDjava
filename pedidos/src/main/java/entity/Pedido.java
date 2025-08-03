package entity;
import java.util.List;

public class Pedido{
      private List<ProdutoDTO> produtosIds;
      private double valorTotal;

      public Pedido(List<Long> produtosIds, double valorTotal) {
      }
}
