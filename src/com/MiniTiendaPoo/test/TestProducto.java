package com.MiniTiendaPoo.test;

import com.MiniTiendaPoo.Producto;

public class TestProducto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Producto producto = new Producto("Pantalon", 20.0, 8);
			System.out.println("10% descuento: " + producto.calcularPrecioConDescuento(10));
			
			System.out.println("120% descuento: " + producto.calcularPrecioConDescuento(120));
			
			System.out.println("Hay stock de 2: " + producto.hayStock(2));
			
			System.out.println("Hay stock de 2: " + producto.hayStock(10));
			

	}

}
 