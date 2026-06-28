package com.example.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Zapatos;
import com.example.demo.service.ZapatosService;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api/zapatos")

public class ZapatosController {

	@Autowired
	ZapatosService zapatosService;
	
	@GetMapping("/{id}")
	public Optional<Zapatos> buscarPorId(@PathVariable("id") Integer id) {
	
    return zapatosService.findById(id);
	}
	
	@GetMapping("/Listar")
	public List <Zapatos>listarTodos(){
		
	return zapatosService.findAll();
	}
	
	
	@PostMapping
	public Zapatos guardar (@RequestBody Zapatos z){	
		
	return zapatosService.save(z);
	
	}
	
	@DeleteMapping ("/{id}")
	public void eliminar(@PathVariable("id") Integer id)  {
		
	zapatosService.deleteById(id);
	
	}
	
	@PutMapping("/actualizar/{id}")
	public Zapatos actualizar(@RequestBody Zapatos z,@PathVariable("id") Integer id) {

	    Zapatos zEnBD = zapatosService.findById(id).get();

	    zEnBD.setCodigo(z.getCodigo());
	    zEnBD.setNombre(z.getNombre());
	    zEnBD.setMarca(z.getMarca());
	    zEnBD.setPrecio(z.getPrecio());

	    zapatosService.save(zEnBD);

	    return z;
	}
	
}
