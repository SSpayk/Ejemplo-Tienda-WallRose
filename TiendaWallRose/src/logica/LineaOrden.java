package logica;

import java.io.Serializable;

public class LineaOrden implements Serializable {
	private Double cantidad;
	private Producto producto;
	
	public LineaOrden(double cantidad) {
		this.cantidad = cantidad;
	}
	
	public LineaOrden(Producto producto, double cantidad) {
		this.producto = producto;
		this.cantidad = cantidad;
	}
	
	public double getCantidad() {
		return cantidad;
	}
	
	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}
	
	public double obtenerCosto() {
		return producto.getPrecio() * cantidad;
	}
	
	public Producto obtenerProducto() {
		return producto;
	}
	
	public void setProducto(Producto producto) {
		this.producto = producto;
	}
	

}
