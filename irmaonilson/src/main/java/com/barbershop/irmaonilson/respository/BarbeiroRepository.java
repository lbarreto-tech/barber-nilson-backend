package com.barbershop.irmaonilson.respository;


import com.barbershop.irmaonilson.entity.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long> {
    Optional<Barbeiro> findByEmail(String email);
}
