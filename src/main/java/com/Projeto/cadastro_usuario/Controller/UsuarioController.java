package com.Projeto.cadastro_usuario.Controller;

import com.Projeto.cadastro_usuario.Infraestrutura.entitys.Usuario;
import com.Projeto.cadastro_usuario.business.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/Usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private UsuarioService usuarioService;
    @PatchMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }
   @GetMapping
    public ResponseEntity<Usuario>busvarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }
    @DeleteMapping
    public ResponseEntity<Void>deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }
    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorId(
            @RequestParam Integer id,
            @RequestBody Usuario usuarioAtualizado) {

        usuarioService.atualizarUsuarioPorId(id, usuarioAtualizado);
        return ResponseEntity.ok().build();
    }
}

