package com.example.demo.service;

import com.example.demo.controllers.Usuario;

public interface UsuarioService {

	public Usuario save (Usuario u);
	public String Login (String user,String ctr);
}
