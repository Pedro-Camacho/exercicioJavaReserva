package com.fiap.reserva_equipamentos.api.repository;

public class EquipamentoRepository extends JpaRepository<Equipamento, Long> {
    List<Equipamento> findByAtivoTrue();
    List<Equipamento> findByDescricaoContainingIgnoreCase(String termo);
}
