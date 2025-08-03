package produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import produtos.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
