package br.com.brunodelima.msproduto.service;

import br.com.brunodelima.msproduto.model.Produto;
import br.com.brunodelima.msproduto.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    // Cadastrar
    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    // Alterar
    public Produto atualizar(Long id, Produto dadosAtualizados) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        produto.setNome(dadosAtualizados.getNome());
        produto.setDescricao(dadosAtualizados.getDescricao());
        produto.setPreco(dadosAtualizados.getPreco());
        produto.setQuantidadeEstoque(dadosAtualizados.getQuantidadeEstoque());

        return produtoRepository.save(produto);
    }

    // Pesquisar todos
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // Pesquisar por ID
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    // Pesquisar por nome
    public List<Produto> buscarPorNome(String nome) {
        return produtoRepository.findByNomeContainingIgnoreCase(nome);
    }
}