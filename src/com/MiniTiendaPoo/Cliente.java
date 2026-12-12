package com.MiniTiendaPoo;

public class Cliente{
	
	private String nombre;
	private Direccion direccion;
	
	
	public Cliente(String nombre, String callePrincipal, String numero) {
		this.nombre = nombre;
		this.direccion = new Direccion(callePrincipal, numero);
	}
	
	
	
	public void mostrarDatos() {
		System.out.println("Cliente: " + nombre);
		System.out.println("Direccion: " + direccion.getCallePrincipal() + " " + direccion.getNumero());
		
	}

	public String getNombre() {
		return nombre;
	}

	public Direccion getDireccion() {
		return direccion;
	}

	
	

}
