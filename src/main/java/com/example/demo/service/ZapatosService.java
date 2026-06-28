package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.Zapatos;

public interface ZapatosService {
	
public Optional <Zapatos> findById (Integer id);

public List <Zapatos> findAll (); 

public Zapatos save (Zapatos z);

public void deleteById (Integer id);
	
}
