package com.api.produto.loja.conttroler.services;

import com.api.produto.loja.conttroler.dtos.LojaDto;
import com.api.produto.loja.conttroler.models.LojaModel;
import com.api.produto.loja.conttroler.repository.LojaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LojaService {

    private final LojaRepository lojaRepository;

    public LojaService(LojaRepository lojaRepository) {
        this.lojaRepository = lojaRepository;
    }

    public LojaModel criarLoja(LojaDto dto) {
        LojaModel loja = new LojaModel();
        loja.setNome(dto.getNome());
        loja.setTelefone(dto.getTelefone());
        loja.setCnpj(dto.getCnpj());
        return lojaRepository.save(loja);
    }

    public List<LojaModel> listarTodas() {
        return lojaRepository.findAll();
    }

    public Optional<LojaModel> buscarPorId(UUID id) {
        return lojaRepository.findById(id);
    }

    public LojaModel atualizarLoja(UUID id, LojaDto dto) {
        Optional<LojaModel> lojaExistente = lojaRepository.findById(id);
        if (lojaExistente.isPresent()) {
            LojaModel loja = lojaExistente.get();
            loja.setNome(dto.getNome());
            loja.setTelefone(dto.getTelefone());
            loja.setCnpj(dto.getCnpj());
            return lojaRepository.save(loja);
        } else {
            return null;
        }
    }

    public void deletarLoja(UUID id) {
        lojaRepository.deleteById(id);
    }
}

