package produtos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import produtos.entity.Produto;
import produtos.repository.ProdutoRepository;
import produtos.service.ProdutoService;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutosController{
    @Autowired
    private ProdutoService service;

    //Listar Produtos
    @GetMapping
    public List<Produto> listar()
    {
        return service.listar();
    }

    //Consultar ProdutoById
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable("id") Long id)
    {
        return service.buscarPorId(id);
    }

    //Cadastrar produto
    @PostMapping
    public Produto cadastrar(@RequestBody  Produto produto)
    {
        return service.cadastrar(produto);
    }

}
