package com.AtvidadeUsuariosGamer.UsuarioGamerAPI.usuarioGamerCRUD.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class UsuariosModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_usuario;

    private String nickname;
    private String email;
    private String jogoFavorito;
    private int nivel;
}
