package com.example.apipedidos.controller;

import com.example.apipedidos.dto.FilaStatusDTO;
import com.example.apipedidos.dto.PedidoRequestDTO;
import com.example.apipedidos.dto.PedidoResponseDTO;
import com.example.apipedidos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;
    public PedidoController(PedidoService pedidoService) { this.pedidoService = pedidoService; }
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criarPedido(@RequestBody PedidoRequestDTO request) {
        PedidoResponseDTO resp = pedidoService.criarPedido(request);
        return ResponseEntity.ok(resp);
    }
    @GetMapping("/fila/status")
    public ResponseEntity<FilaStatusDTO> obterStatusFila() {
        int tamanho = pedidoService.obterTamanhoFila();
        boolean vazia = pedidoService.estaVazia();
        return ResponseEntity.ok(new FilaStatusDTO(tamanho, vazia));
    }
    @GetMapping("/fila/mensagens")
    public ResponseEntity<List<PedidoResponseDTO>> listarMensagensDaFila() {
        return ResponseEntity.ok(pedidoService.obterTodasAsMensagens());
    }
    @GetMapping("/fila/proximo")
    public ResponseEntity<PedidoResponseDTO> verProximo() {
        PedidoResponseDTO p = pedidoService.verProximoPedidoDaFila();
        if (p == null) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(p);
    }
    @PostMapping("/fila/processar")
    public ResponseEntity<PedidoResponseDTO> processarProximo() {
        PedidoResponseDTO p = pedidoService.processarProximoPedidoDaFila();
        if (p == null) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(p);
    }
}
