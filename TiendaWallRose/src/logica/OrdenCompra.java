package logica;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class OrdenCompra implements Serializable {
	private static int consecutivo = 1;
	private Integer numero;
	private LocalDateTime fecha;
	private String estado;
	private List<LineaOrden> lineasOrden;
	
	public OrdenCompra(String estado) {
		this.numero = consecutivo;
		consecutivo++;
		this.fecha = LocalDateTime.now();
		this.estado = estado;
		this.lineasOrden = new ArrayList<>();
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
	
	public List<LineaOrden> getLineasOrden(){
		return lineasOrden;
	}
	
	public String toString() {
		return "Orden:( numero: " + numero + ", fecha: " + fecha + ", estado: " + estado + " )";
	}
	
	public void agregarLinea(LineaOrden linea) {
		lineasOrden.add(linea);
	}
	
	public void borrarLinea(int numeroLinea) throws Exception {
		if(numeroLinea < 1 || numeroLinea > lineasOrden.size())
			throw new Exception("La linea no existe.");
		lineasOrden.remove(numeroLinea - 1);
	}
	
	public void actualizarLinea(int numeroLinea, LineaOrden linea) throws Exception {
		if(numeroLinea < 1 || numeroLinea > lineasOrden.size())
			throw new Exception("La linea no existe.");
		lineasOrden.set(numeroLinea - 1, linea);
	}
	
	public double obtenerCosto() {
		double total = 0;
		for(LineaOrden l: lineasOrden) {
			total += l.obtenerCosto();
		}
		return total;
	}
	
	public double obtenerImpuesto() {
		return obtenerCosto() * 0.13;
	}
	
	public double obtenerTotal() {
		return obtenerCosto() + obtenerImpuesto();
	}
	
	public void ordenPendiente() {
		this.estado = "PENDIENTE";
	}
	
	public void ordenTerminada() {
		this.estado = "TERMINADA";
	}
	
	
	
}
