package com.ecommerce.api.ecommerceapi.service;

import com.ecommerce.api.ecommerceapi.dto.*;
import com.ecommerce.api.ecommerceapi.exception.RecursoNaoEncontradoException;
import com.ecommerce.api.ecommerceapi.model.ItemPedido;
import com.ecommerce.api.ecommerceapi.model.Pedido;
import com.ecommerce.api.ecommerceapi.model.Produto;
import com.ecommerce.api.ecommerceapi.repository.PedidoRepository;
import com.ecommerce.api.ecommerceapi.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public PedidoResponseDTO criar(PedidoRequestDTO request) {
        Pedido pedido = new Pedido();
        pedido.setNomeCliente(request.nomeCliente());
        pedido.setEmailCliente(request.emailCliente());
        pedido.setCriadoEm(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (ItemPedidoRequestDTO itemRequest : request.itens()) {
            Produto produto = produtoRepository.findById(itemRequest.produtoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Produto com id " + itemRequest.produtoId() + " não encontrado"));

            if (produto.getEstoque() == null || produto.getEstoque() < itemRequest.quantidade()) {
                throw new IllegalStateException(
                        "Estoque insuficiente para o produto " + produto.getNome());
            }

            produto.setEstoque(produto.getEstoque() - itemRequest.quantidade());
            produtoRepository.save(produto);

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(itemRequest.quantidade());
            item.setPrecoUnitario(produto.getPreco());

            pedido.getItens().add(item);

            total = total.add(produto.getPreco().multiply(BigDecimal.valueOf(itemRequest.quantidade())));
        }

        pedido.setTotal(total);

        Pedido salvo = pedidoRepository.save(pedido);
        return toDTO(salvo);
    }

    public PedidoResponseDTO buscarPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Pedido com id " + id + " não encontrado"));
        return toDTO(pedido);
    }

    private PedidoResponseDTO toDTO(Pedido pedido) {
        List<ItemPedidoResponseDTO> itens = pedido.getItens().stream()
                .map(item -> new ItemPedidoResponseDTO(
                        item.getProduto().getId(),
                        item.getProduto().getNome(),
                        item.getQuantidade(),
                        item.getPrecoUnitario(),
                        item.getPrecoUnitario().multiply(BigDecimal.valueOf(item.getQuantidade()))
                ))
                .toList();

        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getNomeCliente(),
                pedido.getEmailCliente(),
                pedido.getTotal(),
                pedido.getCriadoEm(),
                itens
        );
    }
}