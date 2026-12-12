package com.MiniTiendaPoo;

public class Tienda{
	
	private double totalVendido;
	
	public Tienda() {
		this.totalVendido = 0;
	}
	
	//metodo vender
	public boolean vender(Cliente cliente, Producto producto, int cantidad){
		
		if(cantidad <= 0) {
			System.out.println("Error: La cantidad debe ser mayor a 0");
			return false;
		}
		
		if(!producto.hayStock(cantidad)) {
			System.out.println("Error: Stock insuficiente para" + producto.getNombre());
			System.out.println("stock disponible: " + producto.getStock() + "solicitado: " + cantidad);
			return false;
			
		}
	
	
		
		int nuevoStock = producto.getStock() - cantidad;
		producto.setStock(nuevoStock);
		
		
		double subtotal = producto.getPrecio() * cantidad;
		this.totalVendido += subtotal;
	    
	
	   System.out.println("=====VENTA EXITOSA=====");
	   System.out.println("Cliente: " + cliente.getNombre());
	   System.out.println("Producto: " + producto.getNombre());
	   System.out.println("Cantidad: " + cantidad );
	   System.out.println("Total: " + subtotal);
	   System.out.println("Stock restante: " + producto.getStock());
	   return true;
	}
	
	public double consultarTotalVendido() {
		return this.totalVendido;
	}
	
}
	   
	


