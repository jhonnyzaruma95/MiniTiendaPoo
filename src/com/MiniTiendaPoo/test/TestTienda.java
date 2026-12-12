package com.MiniTiendaPoo.test;

import com.MiniTiendaPoo.Cliente;
import com.MiniTiendaPoo.Producto;
import com.MiniTiendaPoo.Tienda;
 class TestTienda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Cliente ana = new Cliente("Ana", "Av.Central","123");
		ana.mostrarDatos();
		
		Producto teclado = new Producto("Teclado", 20.0, 8);
		Producto mouse = new Producto("Mouse", 10.0, 4);
		
		double precioConDescuento = teclado.calcularPrecioConDescuento(10);
		System.out.println("Teclado con el 10% de descuento: " + precioConDescuento);
		
		Tienda miTienda = new Tienda();
		boolean venta1 = miTienda.vender(ana, teclado, 2);
		System.out.println("Venta1: " + venta1 + " Stock teclado: " + teclado.getStock() + "  Total: " + miTienda.consultarTotalVendido());
		
		boolean venta2 = miTienda.vender(ana, teclado, 10);
		System.out.println("Venta2: " + venta2 + " Stock teclado: " + teclado.getStock() + "  Total: " + miTienda.consultarTotalVendido());
		
		boolean venta3 = miTienda.vender(ana, mouse, 1);
		System.out.println("Venta3: " + venta3 + " Stock teclado: " + mouse.getStock() + "  Total: " + miTienda.consultarTotalVendido());
		
		

	}

}
