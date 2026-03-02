package com.aig.tramite_backend.controller;
import com.aig.tramite_backend.dto.RegistrarUsuarioDto;
import com.aig.tramite_backend.entity.Usuario;
import com.aig.tramite_backend.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;
    public UsuarioController(UsuarioService usuarioS){
        usuarioService=usuarioS;

    }
    @PostMapping
    public String registrarUsuario(@RequestBody RegistrarUsuarioDto registrarUsuarioDto){
        usuarioService.Registrar(registrarUsuarioDto);
        return "Usuario registrado";
    }


}
