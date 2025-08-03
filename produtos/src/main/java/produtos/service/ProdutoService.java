package produtos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import produtos.entity.Produto;
import produtos.repository.ProdutoRepository;

import java.util.List;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository repository;

    //Listar Produtos
    public List<Produto> listar()
    {
        return repository.findAll();
    }

    //Buscar por Id
    public Produto buscarPorId(Long id)
    {
        var existe = repository.findById(id);
        if(existe.isPresent())
            return existe.get();
        return null;
    }

    //Cadastrar PRODUTO
    public Produto cadastrar(Produto produto)
    {
        return repository.save(produto);
    }

}
