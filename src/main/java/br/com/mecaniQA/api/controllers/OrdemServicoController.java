package br.com.mecaniQA.api.controllers;

import br.com.mecaniQA.api.dtos.OrdemServicoDTO;
import br.com.mecaniQA.api.services.OrdemServicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordens-servico")
public class OrdemServicoController {

    private final OrdemServicoService ordemServicoService;

    public OrdemServicoController(OrdemServicoService ordemServicoService) {
        this.ordemServicoService = ordemServicoService;
    }

    @PostMapping
    public ResponseEntity<OrdemServicoDTO> salvar(@RequestBody OrdemServicoDTO ordemServicoDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ordemServicoService.salvar(ordemServicoDTO));
    }

    @GetMapping
    public ResponseEntity<List<OrdemServicoDTO>> listarTodas() {
        List<OrdemServicoDTO> ordens = ordemServicoService.listarTodas();
        return ResponseEntity.ok(ordens); // 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdemServicoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ordemServicoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdemServicoDTO> atualizar(@PathVariable Long id, @RequestBody OrdemServicoDTO ordemServicoDTO) {
        return ResponseEntity.ok(ordemServicoService.atualizar(id, ordemServicoDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        ordemServicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
