package com.ecommerce.api.ecommerceapi.service;

import com.ecommerce.api.ecommerceapi.dto.ProdutoDTO;
import com.ecommerce.api.ecommerceapi.exception.RecursoNaoEncontradoException;
import com.ecommerce.api.ecommerceapi.model.Produto;
import com.ecommerce.api.ecommerceapi.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<ProdutoDTO> listarTodos() {
        return produtoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ProdutoDTO buscarPorId(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Produto com id " + id + " não encontrado"));
        return toDTO(produto);
    }

    private ProdutoDTO toDTO(Produto produto) {
        return new ProdutoDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getImagemUrl(),
                produto.getEstoque() != null && produto.getEstoque() > 0
        );
    }
}