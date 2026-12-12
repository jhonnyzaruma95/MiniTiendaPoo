package com.MiniTiendaPoo;

public class Producto {
	
	private String nombre;
	private double precio;
	private int stock;
	
	public Producto(String nombre, double precio, int stock) {
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}
	
	

	public String getNombre() {
		return nombre;
	}



	public double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}
	
	public double calcularPrecioConDescuento(double porcentaje) {
		
		if(porcentaje < 0 || porcentaje > 100) {
			return this.precio;
		}
		
		double descuento = this.precio * porcentaje / 100;
		return this.precio - descuento;
	}
	
	public boolean hayStock(int cantidad) {
		
		return cantidad > 0 && cantidad <= this.stock;
	}
	
	
	
	
	

}
