package com.api.produto.loja.conttroler.controllers;


import com.api.produto.loja.conttroler.dtos.LojaDto;
import com.api.produto.loja.conttroler.models.LojaModel;
import com.api.produto.loja.conttroler.services.LojaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/lojas")
public class LojaController {

    private final LojaService lojaService;

    public LojaController(LojaService lojaService) {
        this.lojaService = lojaService;
    }

    @PostMapping
    public ResponseEntity<LojaModel> criarLoja(@Valid @RequestBody LojaDto dto) {
        LojaModel loja = lojaService.criarLoja(dto);
        return ResponseEntity.ok(loja);
    }

    @GetMapping
    public ResponseEntity<List<LojaModel>> listarTodas() {
        return ResponseEntity.ok(lojaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LojaModel> buscarPorId(@PathVariable UUID id) {
        return lojaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<LojaModel> atualizar(@PathVariable UUID id, @Valid @RequestBody LojaDto dto) {
        LojaModel lojaAtualizada = lojaService.atualizarLoja(id, dto);
        if (lojaAtualizada == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(lojaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        lojaService.deletarLoja(id);
        return ResponseEntity.noContent().build();
    }
}