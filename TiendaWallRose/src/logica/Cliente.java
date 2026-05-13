package logica;

import java.util.Map;
import java.util.TreeMap;

public class Cliente {
	private String id;
	private String nombre;
	private String email;
	private Map<Integer, OrdenCompra> ordenes;
	
	public Cliente(String id, String nombre, String email) {
		this.id = id;
		this.nombre = nombre;
		this.email = email;
		this.ordenes = new TreeMap<>();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public Map<Integer, OrdenCompra> getOrdenes(){
		return ordenes;
	}
	
	public String toString() {
		return " (Id:" + id + "," + "Nombre:" + nombre + ") ";
	}
	
	public Double obtenerTotalPendiente() {
		double total = 0;
		for(OrdenCompra o: ordenes.values()) {
			if(o.getEstado().equalsIgnoreCase("PENDIENTE")) {
				total += o.obtenerTotal();
			}
		}
		return total;
		
	}
	

}
