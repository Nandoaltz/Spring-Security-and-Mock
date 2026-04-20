package org.example.testcrudmock.controller;

import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.example.testcrudmock.entity.Usuario;
import org.example.testcrudmock.mapper.UsuarioMapper;
import org.example.testcrudmock.reponse.UsuarioResponse;
import org.example.testcrudmock.repository.UsuarioRepository;
import org.example.testcrudmock.request.UsuarioRequest;
import org.example.testcrudmock.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse save(@RequestBody UsuarioRequest usuarioRequest){
        return UsuarioMapper.map(usuarioService.saveUsuario(UsuarioMapper.map(usuarioRequest)));
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public UsuarioResponse getUsuario(@PathVariable Long id){
        return UsuarioMapper.map(usuarioService.getUsuario(id));
    }

    @GetMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<UsuarioResponse> getUsuarios(){
        return usuarioService
                .getUsuarios()
                .stream()
                .map(UsuarioMapper::map)
                .toList();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public UsuarioResponse updateUsuario(@RequestBody Usuario usuario, @PathVariable Long id){
        return UsuarioMapper.map(usuarioService.updateUsuario(usuario,id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUsuario(@PathVariable Long id){
        usuarioService.deleteUsuario(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Usuário deletado");
    }
}
