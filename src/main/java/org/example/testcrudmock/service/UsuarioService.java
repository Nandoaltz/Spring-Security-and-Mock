package org.example.testcrudmock.service;

import lombok.RequiredArgsConstructor;
import org.example.testcrudmock.entity.Usuario;
import org.example.testcrudmock.repository.UsuarioRepository;
import org.example.testcrudmock.request.LoginRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public Usuario saveUsuario(Usuario usuario){
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuarioRepository.save(usuario);
    }

    public Usuario getUsuario(Long id){
        return usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Erro interno"));
    }

    public List<Usuario> getUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario updateUsuario(Usuario usuario, Long id){
        Usuario user = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Erro"));
        user.setNome(usuario.getNome());
        user.setEmail(usuario.getEmail());
        user.setSenha(usuario.getSenha());
        usuarioRepository.save(user);
        return user;
    }

    public void deleteUsuario(Long id){
        Usuario user = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Erro"));
        usuarioRepository.delete(user);
    }

    public String login(LoginRequest loginRequest) {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.senha());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        Usuario principal = (Usuario) authenticate.getPrincipal();
        String s = tokenService.generateToken(principal);
        return s;
    }
}
