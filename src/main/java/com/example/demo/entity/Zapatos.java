package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="productos")
public class Zapatos {
	
	
	@Id
	@Column(name="cod_pro")
	private int codigo;
	@Column(name="nom_pro")
	private String nombre;
	@Column(name="mar_pro")
	private String marca;
	@Column(name="pre_pro")
	private int precio;
	
	public Zapatos(int codigo, String nombre, String marca, int precio) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.marca = marca;
		this.precio = precio;
	}

	public Zapatos() {
		super();
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}
			

}