package com.barbershop.irmaonilson.respository;

import com.barbershop.irmaonilson.entity.Agendamento;
import com.barbershop.irmaonilson.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    List<Agendamento> findByCliente(Cliente cliente);

    Optional<Agendamento> findByBarbeiroIdAndDataAndHorario(
            Long barbeiroId,
            LocalDate data,
            LocalTime horario
    );

    // Busca todos agendamentos de um barbeiro numa data (para calcular disponibilidade)
    List<Agendamento> findByBarbeiroIdAndData(Long barbeiroId, LocalDate data);

    void deleteByDataBefore(LocalDate data);
}
