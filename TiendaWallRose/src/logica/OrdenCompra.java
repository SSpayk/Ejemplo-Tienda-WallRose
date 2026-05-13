package logica;

import java.time.LocalDateTime;

public class OrdenCompra {
	private static int consecutivo = 1;
	private int numero;
	private LocalDateTime fecha;
	private String estado;
	
	public OrdenCompra(String estado) {
		this.numero = consecutivo;
		consecutivo++;
		this.fecha = LocalDateTime.now();
		this.estado = estado;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public int getNumero() {
		return numero;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}
	
	public String toString() {
		return "Orden:( numero: " + numero + ", fecha: " + fecha + ", estado: " + estado + " )";
	}
	
}
