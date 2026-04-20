package org.example.testcrudmock.mapper;


import lombok.experimental.UtilityClass;
import org.example.testcrudmock.entity.Roles;
import org.example.testcrudmock.entity.Usuario;
import org.example.testcrudmock.reponse.UsuarioResponse;
import org.example.testcrudmock.request.UsuarioRequest;


@UtilityClass
public class UsuarioMapper {

    public Usuario map(UsuarioRequest usuarioRequest){
        return Usuario.builder()
                .nome(usuarioRequest.nome())
                .email(usuarioRequest.email())
                .senha(usuarioRequest.senha())
                .roles(usuarioRequest.roles() != null ? usuarioRequest.roles() : Roles.USER)
                .build();
    }

    public UsuarioResponse map(Usuario usuario){
        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .build();
    }
}
