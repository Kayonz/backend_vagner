package com.api.produto.loja.conttroler.repository;

import com.api.produto.loja.conttroler.models.LojaModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.api.produto.loja.conttroler.models.LojaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LojaRepository extends JpaRepository<LojaModel, UUID> {
    // Você pode adicionar consultas personalizadas se precisar
}