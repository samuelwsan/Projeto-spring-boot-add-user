package com.Projeto.cadastro_usuario.Infraestrutura.reposytory;

import com.Projeto.cadastro_usuario.Infraestrutura.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {
    Optional<Usuario> findAllByEmail(String email);

    void deleteByEmail(String email);
}
