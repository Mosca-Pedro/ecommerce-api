package com.ecommerce.api.ecommerceapi.repository;

import com.ecommerce.api.ecommerceapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}