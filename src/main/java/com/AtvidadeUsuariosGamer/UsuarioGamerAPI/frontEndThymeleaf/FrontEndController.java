package com.AtvidadeUsuariosGamer.UsuarioGamerAPI.frontEndThymeleaf;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FrontEndController {
    // --- Tela Inicial
    @GetMapping("/")
    public String telaInicial(){
        return "TelaInicial";
    }

    // --- Tela para Adicionar Usuários
    @GetMapping("/adicionar")
    public String telaAdicionar(){
        return "TelaAdicionar";
    }
}
