package com.example.apipedidos.service;

import com.example.apipedidos.dto.PedidoRequestDTO;
import com.example.apipedidos.dto.PedidoResponseDTO;
import com.example.apipedidos.model.Pedido;
import com.example.apipedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final Queue<PedidoResponseDTO> filaPedidos = new ConcurrentLinkedQueue<>();
    public PedidoService(PedidoRepository pedidoRepository) { this.pedidoRepository = pedidoRepository; }
    public PedidoResponseDTO criarPedido(PedidoRequestDTO request) {
        Pedido p = new Pedido();
        p.setNomeCliente(request.getNomeCliente());
        p.setDescricao(request.getDescricao());
        p.setValor(request.getValor());
        p.setDataPedido(LocalDateTime.now());
        Pedido saved = pedidoRepository.save(p);
        PedidoResponseDTO resp = convertToResponseDTO(saved);
        adicionarPedidoNaFila(resp);
        return resp;
    }
    private PedidoResponseDTO convertToResponseDTO(Pedido p) {
        PedidoResponseDTO dto = new PedidoResponseDTO();
        dto.setId(p.getId());
        dto.setNomeCliente(p.getNomeCliente());
        dto.setDescricao(p.getDescricao());
        dto.setValor(p.getValor());
        dto.setDataPedido(p.getDataPedido());
        return dto;
    }
    private void adicionarPedidoNaFila(PedidoResponseDTO pedido) { filaPedidos.add(pedido); }
    public PedidoResponseDTO processarProximoPedidoDaFila() { return filaPedidos.poll(); }
    public PedidoResponseDTO verProximoPedidoDaFila() { return filaPedidos.peek(); }
    public int obterTamanhoFila() { return filaPedidos.size(); }
    public boolean estaVazia() { return filaPedidos.isEmpty(); }
    public List<PedidoResponseDTO> obterTodasAsMensagens() { return new ArrayList<>(filaPedidos); }
}
