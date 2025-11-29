package com.filmestore.repository;

import com.filmestore.model.Produto;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositório responsável por carregar os produtos
 * de um arquivo CSV localizado em src/main/resources.
 *
 * NÃO usa banco de dados — tudo é lido direto do CSV,
 * toda vez que o sistema solicita.
 */
@Repository
public class ProdutoRepository {

    /**
     * Lê e converte o arquivo produtos.csv em objetos Produto.
     */
    public List<Produto> listarTodos() {

        List<Produto> produtos = new ArrayList<>();

        try {
            // Acessa o arquivo dentro da pasta resources
            ClassPathResource resource = new ClassPathResource("produtos.csv");

            // Abre o arquivo para leitura
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

                String linha = br.readLine(); // Ignora o cabeçalho

                while ((linha = br.readLine()) != null) {
                    if (linha.trim().isEmpty()) continue;

                    // Divide a linha nas colunas do CSV
                    String[] col = linha.split(",");

                    if (col.length < 4) continue;

                    String id = col[0].trim();
                    String titulo = col[1].trim();
                    double preco = Double.parseDouble(col[2].trim());
                    String descricao = col[3].trim();

                    produtos.add(new Produto(id, titulo, descricao, preco));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return produtos;
    }

    /**
     * Busca produto pelo ID lendo o CSV.
     */
    public Produto findById(String id) {
        return listarTodos()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
