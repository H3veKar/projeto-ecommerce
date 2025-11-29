package com.filmestore.service;

import com.filmestore.model.Produto;
import com.filmestore.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Camada de serviço responsável por regras de negócio relacionadas a produtos.
 *
 * Ela funciona como um intermediário entre:
 *  - ProdutoController
 *  - ProdutoRepository
 *
 * Aqui poderíamos ter regras mais avançadas (promoções, filtros, validações),
 * mas nesta aplicação simples ela só repassa chamadas para o repositório.
 */
@Service
public class ProdutoService {

    // Repositório responsável por ler o CSV dos produtos.
    private final ProdutoRepository repo;

    /**
     * Injeta o ProdutoRepository automaticamente via construtor.
     * Spring Boot reconhece e gerencia essa dependência.
     */
    public ProdutoService(ProdutoRepository repo) {
        this.repo = repo;
    }

    /**
     * Retorna a lista completa de produtos disponíveis.
     * Aqui poderíamos aplicar filtros, ordenação, etc.
     */
    public List<Produto> listarTodos() {
        return repo.listarTodos();
    }

    /**
     * Busca produto específico pelo ID.
     * Se não existir, o repositório retorna null.
     */
    public Produto buscarPorId(String id) {
        return repo.findById(id);
    }
}
