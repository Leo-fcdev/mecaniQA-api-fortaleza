package br.com.mecaniQA.api.controllers;

import br.com.mecaniQA.api.dtos.PedidoPecasDTO;
import br.com.mecaniQA.api.services.PedidoPecasService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos-pecas")
public class PedidoPecasController {

    private final PedidoPecasService pedidoPecasService;

    public PedidoPecasController(PedidoPecasService pedidoPecasService) {
        this.pedidoPecasService = pedidoPecasService;
    }

    @PostMapping
    public ResponseEntity<PedidoPecasDTO> salvar(@RequestBody PedidoPecasDTO pedidoPecasDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoPecasService.salvar(pedidoPecasDTO));
    }

    @GetMapping
    public ResponseEntity<List<PedidoPecasDTO>> listarTodos() {
        List<PedidoPecasDTO> pedidos = pedidoPecasService.listarTodos();
        return ResponseEntity.ok(pedidos); // 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoPecasDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoPecasService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoPecasDTO> atualizar(@PathVariable Long id, @RequestBody PedidoPecasDTO pedidoPecasDTO) {
        return ResponseEntity.ok(pedidoPecasService.atualizar(id, pedidoPecasDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pedidoPecasService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
