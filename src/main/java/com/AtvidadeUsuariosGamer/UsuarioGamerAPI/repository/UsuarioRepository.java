package com.AtvidadeUsuariosGamer.UsuarioGamerAPI.repository;
import com.AtvidadeUsuariosGamer.UsuarioGamerAPI.model.UsuariosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuariosModel, Long> {
}
