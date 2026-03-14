package com.barbershop.irmaonilson.security;


import com.barbershop.irmaonilson.entity.Barbeiro;
import com.barbershop.irmaonilson.entity.Cliente;
import com.barbershop.irmaonilson.respository.BarbeiroRepository;
import com.barbershop.irmaonilson.respository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private BarbeiroRepository barbeiroRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Cliente cliente = clienteRepository.findByEmail(email).orElse(null);
        if (cliente != null) {
            return new CustomUserDetails(
                    cliente.getEmail(),
                    cliente.getSenha(),
                    cliente.getRole().name()
            );
        }

        Barbeiro barbeiro = barbeiroRepository.findByEmail(email).orElse(null);
        if (barbeiro != null) {
            return new CustomUserDetails(
                    barbeiro.getEmail(),
                    barbeiro.getSenha(),
                    barbeiro.getRole().name()
            );
        }

        throw new UsernameNotFoundException("Usuário não encontrado");
    }
}
