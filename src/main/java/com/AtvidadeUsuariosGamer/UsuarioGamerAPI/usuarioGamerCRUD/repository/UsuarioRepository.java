package com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.repository;
import com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.model.UsuariosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuariosModel, Long> {
}
