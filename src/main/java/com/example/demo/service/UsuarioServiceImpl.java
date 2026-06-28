package com.example.demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.controllers.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Usuario save(Usuario u) {
        return usuarioRepository.save(u);
    }

    @Override
    public String Login(String user, String ctr) {

        Usuario usuario = usuarioRepository.findByUsername(user);

        if (usuario == null) {
            return "Usuario no encontrado";
        }

        if (!usuario.getPassword().equals(ctr)) {
            return "Contraseña incorrecta";
        }

        return "Ingreso exitoso";
    }
}