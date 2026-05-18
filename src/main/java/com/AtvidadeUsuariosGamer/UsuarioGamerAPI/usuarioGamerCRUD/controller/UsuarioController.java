package com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.controller;
import com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.model.UsuariosModel;
import com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuarios")
@CrossOrigin("*")

public class UsuarioController {
    private final UsuarioService service;

    @GetMapping
    public List<UsuariosModel> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuariosModel> buscar(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<UsuariosModel> salvar(@RequestBody UsuariosModel pessoa){
        return ResponseEntity.ok(service.salvar(pessoa));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuariosModel> atualizar(@PathVariable Long id, @RequestBody UsuariosModel dados){
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
