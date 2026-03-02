package com.aig.tramite_backend.service;

import com.aig.tramite_backend.dto.RegistrarUsuarioDto;
import com.aig.tramite_backend.entity.Estado;
import com.aig.tramite_backend.entity.Pais;
import com.aig.tramite_backend.entity.Rol;
import com.aig.tramite_backend.entity.Usuario;
import com.aig.tramite_backend.repository.EstadoRepository;
import com.aig.tramite_backend.repository.PaisRepository;
import com.aig.tramite_backend.repository.RolRepository;
import com.aig.tramite_backend.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private UsuarioRepository usuarioRepository;
    private PasswordEncoder passwordEncoder;
    private PaisRepository paisRepository;
    private RolRepository rolRepository;
    private EstadoRepository estadoRepository;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder,
                          PaisRepository paisRepository,
                          RolRepository rolRepository,
                          EstadoRepository estadoRepository) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.paisRepository = paisRepository;
        this.rolRepository = rolRepository;
        this.estadoRepository = estadoRepository;
    }

    public void Registrar(RegistrarUsuarioDto registrarUsuarioDto){
        String Hash=passwordEncoder.encode(registrarUsuarioDto.password());
        Pais pais = paisRepository.findById(registrarUsuarioDto.paisId())
                .orElseThrow(() -> new RuntimeException("Pais no encontrado"));

        Rol rol = rolRepository.findById(registrarUsuarioDto.rolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        Estado estado = estadoRepository.findById(registrarUsuarioDto.estadoId())
                .orElseThrow(() -> new RuntimeException("Estado no encontrado"));

        Usuario usuario = Usuario.builder()
                .nombre(registrarUsuarioDto.nombre())
                .apellido(registrarUsuarioDto.apellido())
                .correoElectronico(registrarUsuarioDto.correo())
                .cedula(registrarUsuarioDto.cedula())
                .password(Hash)
                .pais(pais)
                .rol(rol)
                .estado(estado)
                .build();
        usuarioRepository.save(usuario);

    }




}
