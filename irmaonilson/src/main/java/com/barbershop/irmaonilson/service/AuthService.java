package com.barbershop.irmaonilson.service;


import com.barbershop.irmaonilson.dto.LoginRequestDTO;
import com.barbershop.irmaonilson.dto.LoginResponseDTO;
import com.barbershop.irmaonilson.entity.Barbeiro;
import com.barbershop.irmaonilson.entity.Cliente;
import com.barbershop.irmaonilson.respository.BarbeiroRepository;
import com.barbershop.irmaonilson.respository.ClienteRepository;
import com.barbershop.irmaonilson.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final ClienteRepository clienteRepository;
    private final BarbeiroRepository barbeiroRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(ClienteRepository clienteRepository,
                       BarbeiroRepository barbeiroRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.clienteRepository = clienteRepository;
        this.barbeiroRepository = barbeiroRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {

        Cliente cliente = clienteRepository.findByEmail(dto.getEmail()).orElse(null);
        if (cliente != null && passwordEncoder.matches(dto.getSenha(), cliente.getSenha())) {
            String token = jwtUtil.generateToken(cliente.getEmail(), cliente.getRole().name());
            return new LoginResponseDTO(token);
        }

        Barbeiro barbeiro = barbeiroRepository.findByEmail(dto.getEmail()).orElse(null);
        if (barbeiro != null && passwordEncoder.matches(dto.getSenha(), barbeiro.getSenha())) {
            String token = jwtUtil.generateToken(barbeiro.getEmail(), barbeiro.getRole().name());
            return new LoginResponseDTO(token);
        }

        throw new RuntimeException("Credenciais inválidas");
    }
}
