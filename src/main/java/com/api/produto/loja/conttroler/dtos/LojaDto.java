package com.api.produto.loja.conttroler.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LojaDto {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "Telefone é obrigatório")
    private String telefone;

    @NotBlank(message = "CNPJ é obrigatório")
    private String cnpj;
}
