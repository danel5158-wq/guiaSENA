package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Zapatos;
import com.example.demo.repository.ZapatosRepository;

@Service
public class ZapatosServiceImpl implements ZapatosService {
	
	@Autowired
	ZapatosRepository  zapatosRepository;
	
	
	@Override
	public Optional<Zapatos> findById(Integer id) {
		// TODO Auto-generated method stub
		return zapatosRepository.findById(id);
	}

	@Override
	public List<Zapatos> findAll() {
		// TODO Auto-generated method stub
		return zapatosRepository.findAll();
	}

	@Override
	public Zapatos save(Zapatos z) {
		// TODO Auto-generated method stub
		return zapatosRepository.save(z);
	}

	@Override
	public void deleteById(Integer id) {
		// TODO Auto-generated method stub
	zapatosRepository.deleteById(id);	
	}	

}
