package com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.service;
import com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.model.UsuariosModel;
import com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UsuarioService {
    private final UsuarioRepository repository;

    // Listar todos os dados do BD:
    public List<UsuariosModel> listar(){
        return repository.findAll();
    }

    // Buscar pelo ID:
    public UsuariosModel buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
    }

    // Salvar um dado
    public UsuariosModel salvar(UsuariosModel usuarioGamer){
        return repository.save(usuarioGamer);
    }

    // Update
    public UsuariosModel atualizar(Long id, UsuariosModel dados){
        UsuariosModel usuarioGamer = buscarPorId(id);
        usuarioGamer.setNickname(dados.getNickname());
        usuarioGamer.setEmail(dados.getEmail());
        usuarioGamer.setJogoFavorito(dados.getJogoFavorito());
        usuarioGamer.setNivel(dados.getNivel());

        return repository.save(usuarioGamer);
    }

    // Delete
    public void excluir(Long id){
        repository.deleteById(id);
    }
}
