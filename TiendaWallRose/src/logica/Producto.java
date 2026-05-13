package logica;

public class Producto {
	public static int consecutivo = 1;
	private int codigo;
	private String nombre;
	private double existencia;
	private String unidad;
	private double precio;
	
	public Producto(String nombre, double existencia, String unidad, double precio) {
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
