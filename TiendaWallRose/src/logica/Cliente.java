package logica;

import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Cliente implements Serializable {
	private String id;
	private String nombre;
	private String email;
	private Map<Integer, OrdenCompra> ordenes;
	
	public Cliente(String id, String nombre, String email) throws Exception {
		if (!esEmailValido(email))
			throw new Exception("El email no valido.");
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

	public void setEmail(String email) throws Exception {
		if (!esEmailValido(email))
			throw new Exception("El email no valido.");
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
	
	public static boolean esEmailValido(String email) {
		Pattern p = Pattern.compile("^[a-zA-Z0-9_!#$%&’*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$");
		Matcher m = p.matcher(email);
		return m.matches();
	}

}
