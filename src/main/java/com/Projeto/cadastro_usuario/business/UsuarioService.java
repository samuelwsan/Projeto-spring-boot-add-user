package com.Projeto.cadastro_usuario.business;

import com.Projeto.cadastro_usuario.Infraestrutura.entitys.Usuario;
import com.Projeto.cadastro_usuario.Infraestrutura.reposytory.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }
    public void salvarUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }
    public Usuario buscarUsuarioPorEmail(String email) {
        return repository.findAllByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));

    }
    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }
    public void atualizarUsuarioPorId(Integer Id,Usuario usuario){
        Usuario usuarioEntity = repository.findById(Id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Usuario usuarioAtualizado = Usuario.builder()
                .id(usuarioEntity.getId())
                .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .build();

        repository.save(usuarioAtualizado);
    }
}
