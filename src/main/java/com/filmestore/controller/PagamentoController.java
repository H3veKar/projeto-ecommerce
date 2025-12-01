package com.filmestore.controller;

import com.filmestore.model.Pedido;
import com.filmestore.model.pagamento.PagamentoCartaoCredito;
import com.filmestore.model.pagamento.PagamentoCartaoDebito;
import com.filmestore.model.pagamento.PagamentoPix;
import com.filmestore.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsável por receber requisições de pagamento.
 * Centraliza todas as operações de pagamento para seguir SRP (Single Responsibility).
 *
 * Endpoints:
 *  - POST /pagamentos/{pedidoId}/pix
 *  - POST /pagamentos/{pedidoId}/cartao/credito
 *  - POST /pagamentos/{pedidoId}/cartao/debito
 */
@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    // Service para buscar pedidos em memória e aplicar pagamentos
    private final PedidoService pedidoService;

    // Injeção via construtor
    public PagamentoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // ---------------------- PAGAMENTO VIA PIX ----------------------
    /**
     * POST /pagamentos/{pedidoId}/pix
     * Body (opcional): { "chavePix": "minha@chave" }
     *
     * - Busca o pedido
     * - Cria PagamentoPix com a chave fornecida
     * - Atribui o pagamento ao pedido e chama processarPagamento()
     * - Retorna 200 se aprovado ou 400 se recusado
     */
    @PostMapping("/{pedidoId}/pix")
    public ResponseEntity<String> pagarPix(
            @PathVariable int pedidoId,
            @RequestBody(required = false) PagamentoPixRequest body) {

        // busca o pedido na memória
        Pedido pedido = pedidoService.buscarPorId(pedidoId);

        // 404 se não existe
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }

        // pega a chave do body, se tiver
        String chave = (body != null) ? body.getChavePix() : null;

        // cria e define método de pagamento
        PagamentoPix pix = new PagamentoPix(chave);
        pedido.setMetodoPagamento(pix);

        // tenta processar pagamento
        boolean aprovado = pedido.processarPagamento();

        // retorna resposta amigável
        if (aprovado) {
            return ResponseEntity.ok("Pagamento via PIX aprovado!");
        } else {
            return ResponseEntity.badRequest().body("Falha no pagamento via PIX.");
        }
    }

    // DTO simples para receber JSON do PIX
    public static class PagamentoPixRequest {
        private String chavePix;
        public String getChavePix() { return chavePix; }
        public void setChavePix(String chavePix) { this.chavePix = chavePix; }
    }

    // ---------------------- PAGAMENTO CARTÃO CRÉDITO ----------------------
    /**
     * POST /pagamentos/{pedidoId}/cartao/credito?numeroCartao=...
     * - Parametro numeroCartao no query string (ex: ?numeroCartao=4111...)
     */
    @PostMapping("/{pedidoId}/cartao/credito")
    public ResponseEntity<String> pagarCredito(
            @PathVariable int pedidoId,
            @RequestParam String numeroCartao) {

        // busca pedido
        Pedido pedido = pedidoService.buscarPorId(pedidoId);
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }

        // configura pagamento e processa
        PagamentoCartaoCredito credito = new PagamentoCartaoCredito(numeroCartao);
        pedido.setMetodoPagamento(credito);
        boolean aprovado = pedido.processarPagamento();

        return aprovado
                ? ResponseEntity.ok("Pagamento com cartão de CRÉDITO aprovado!")
                : ResponseEntity.badRequest().body("Pagamento com cartão de CRÉDITO recusado.");
    }

    // ---------------------- PAGAMENTO CARTÃO DÉBITO ----------------------
    /**
     * POST /pagamentos/{pedidoId}/cartao/debito?numeroCartao=...
     */
    @PostMapping("/{pedidoId}/cartao/debito")
    public ResponseEntity<String> pagarDebito(
            @PathVariable int pedidoId,
            @RequestParam String numeroCartao) {

        // busca pedido
        Pedido pedido = pedidoService.buscarPorId(pedidoId);
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }

        // configura pagamento e processa
        PagamentoCartaoDebito debito = new PagamentoCartaoDebito(numeroCartao);
        pedido.setMetodoPagamento(debito);
        boolean aprovado = pedido.processarPagamento();

        return aprovado
                ? ResponseEntity.ok("Pagamento com cartão de DÉBITO aprovado!")
                : ResponseEntity.badRequest().body("Pagamento com cartão de DÉBITO recusado.");
    }
}
