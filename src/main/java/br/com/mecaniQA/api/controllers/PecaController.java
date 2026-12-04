package br.com.mecaniQA.api.controllers;

import br.com.mecaniQA.api.dtos.PecaDTO;
import br.com.mecaniQA.api.services.PecaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pecas")
public class PecaController {

    private final PecaService pecaService;

    public PecaController(PecaService pecaService){
        this.pecaService = pecaService;
    }

    @PostMapping
    public ResponseEntity<PecaDTO> salvar(@RequestBody PecaDTO pecaDTO) {
        PecaDTO pecaSalva = pecaService.salvar(pecaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(pecaSalva);
    }

    @GetMapping
    public ResponseEntity<List<PecaDTO>> listarTodas() {
        List<PecaDTO> pecas = pecaService.listarTodas();
        return ResponseEntity.ok(pecas); // 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<PecaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pecaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PecaDTO> atualizar(@PathVariable Long id, @RequestBody PecaDTO pecaDTO) {
        return ResponseEntity.ok(pecaService.atualizar(id, pecaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pecaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
