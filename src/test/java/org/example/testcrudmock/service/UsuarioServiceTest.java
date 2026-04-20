package org.example.testcrudmock.service;

import lombok.experimental.ExtensionMethod;
import org.example.testcrudmock.entity.Usuario;
import org.example.testcrudmock.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @InjectMocks
    private UsuarioService service;

    @Mock
    private UsuarioRepository repository;

    @Captor
    private ArgumentCaptor<Usuario> usuarioArgumentCaptor;

    @Captor
    private ArgumentCaptor<Long> idCaptor;

    @Test
    void saveUsuario() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .nome("Fernando")
                .email("fernando@gmail.com")
                .senha("12345")
                .build();

        Mockito.when(repository.save(usuario)).thenReturn(usuario);
        service.saveUsuario(usuario);

        Mockito.verify(repository).save(usuarioArgumentCaptor.capture());

        assertEquals("Fernando",  usuarioArgumentCaptor.getValue().getNome());
        assertEquals("fernando@gmail.com",  usuarioArgumentCaptor.getValue().getEmail());
        assertEquals("12345",  usuarioArgumentCaptor.getValue().getSenha());

    }

    @Test
    void getUsuario() {

        Usuario usuario = Usuario.builder()
                .id(1L)
                .nome("Fernando")
                .email("fernando@gmail.com")
                .senha("12345")
                .build();

        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(usuario));
        Usuario usuario1 = service.getUsuario(1L);

        Mockito.verify(repository).findById(idCaptor.capture());

        assertEquals(1L, idCaptor.getValue());
        assertEquals("Fernando",  usuario1.getNome());
        assertEquals("fernando@gmail.com",  usuario1.getEmail());

    }

    @Test
    void getUsuarios() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .nome("Fernando")
                .email("fernando@gmail.com")
                .senha("12345")
                .build();

        Mockito.when(repository.findAll()).thenReturn(Arrays.asList(usuario));
        List<Usuario> usuarios = service.getUsuarios();

        Mockito.verify(repository).findAll();

        assertEquals("Fernando", usuarios.get(0).getNome());
        assertEquals("fernando@gmail.com", usuarios.get(0).getEmail());
        assertEquals("12345", usuarios.get(0).getSenha());
    }

    @Test
    void updateUsuario() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .nome("Fernando")
                .email("fernando@gmail.com")
                .senha("12345")
                .build();
        //Arrange
        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(usuario));
        Mockito.when(repository.save(usuario)).thenReturn(usuario);

        //Action
        Usuario saved = service.updateUsuario(usuario,1L);

        //Assertion
        Mockito.verify(repository).findById(idCaptor.capture());
        Mockito.verify(repository).save(usuarioArgumentCaptor.capture());

        assertEquals(1L, saved.getId());
        assertEquals("Fernando", saved.getNome());
        assertEquals("fernando@gmail.com", saved.getEmail());
    }

    @Test
    void deleteUsuario() {
        Usuario usuario = Usuario.builder()
                .id(1L)
                .nome("Fernando")
                .email("fernando@gmail.com")
                .senha("12345")
                .build();

        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(usuario));
        service.deleteUsuario(1L);

        Mockito.verify(repository).findById(idCaptor.capture());
        Mockito.verify(repository).delete(usuarioArgumentCaptor.capture());

        assertEquals(1L, idCaptor.getValue());
        assertEquals("Fernando", usuarioArgumentCaptor.getValue().getNome());
        assertEquals("fernando@gmail.com", usuarioArgumentCaptor.getValue().getEmail());

    }
}