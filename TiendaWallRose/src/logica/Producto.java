package logica;

import java.io.Serializable;

public class Producto implements Serializable {
	public static int consecutivo = 1;
	private Integer codigo;
	private String nombre;
	private Double existencia;
	private String unidad;
	private Double precio;
	
	public Producto(String nombre, Double existencia, String unidad, Double precio) {
		this.codigo = consecutivo;
		consecutivo++;
		this.nombre = nombre;
		this.existencia = existencia;
		this.unidad = unidad;
		this.precio = precio;
	}
	
	public int getCodigo() {
		return codigo;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public double getExistencia() {
		return existencia;
	}
	
	public void setExistencia(double existencia) {
		this.existencia = existencia;
	}
	
	public String getUnidad() {
		return unidad;
	}
	
	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}
	
	public double getPrecio() {
		return precio;
	}
	
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	
	public void restarExistencias(double cantidad) throws Exception {
		if(!hayExistencias(cantidad))
			throw new Exception("No hay existencias disponibles.");
		this.existencia -= cantidad;
	}
	
	public boolean hayExistencias(double cantidad) {
		return this.existencia >= cantidad;
	}
	
	public String toString() {
		return "Producto(" +
                "codigo=" + codigo +
                ", nombre=" + nombre + '\'' +
                ", existencia=" + existencia +
                ", unidad=" + unidad + '\'' + ", precio=" + precio +')';
    }
	
	

}
