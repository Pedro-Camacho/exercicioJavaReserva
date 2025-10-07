package com.fiap.reserva_equipamentos.api.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Equipamento {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

   @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    private Boolean ativo = true;

}
