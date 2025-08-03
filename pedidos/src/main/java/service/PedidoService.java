package service;
import entity.Pedido;
import entity.ProdutoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class PedidoService {
    @Autowired
    private RestTemplate restTemplate;

    private final String CATALOGO_URL = "http://CATALOGO-DE-PRODUTOS/produtos"; // nome do microserviço no Eureka

    public Pedido simularPedido(List<Long> produtosIds) {
        ResponseEntity<List<ProdutoDTO>> response = restTemplate.exchange(
                CATALOGO_URL,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {}
        );

        List<ProdutoDTO> produtosDisponiveis = response.getBody();

        List<ProdutoDTO> produtosDoPedido = produtosDisponiveis.stream()
                .filter(p -> produtosIds.contains(p.getId()))
                .collect(Collectors.toList());

        double total = produtosDoPedido.stream()
                .mapToDouble(ProdutoDTO::getPreco)
                .sum();

        return new Pedido(produtosIds, total);
    }
}