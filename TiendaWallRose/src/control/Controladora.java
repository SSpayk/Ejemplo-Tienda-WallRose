package control;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import logica.Cliente;
import logica.OrdenCompra;
import logica.Producto;
import logica.LineaOrden;


public class Controladora {
	private static Controladora instance = null;
	private Map<String, Cliente> clientes;
	private Map<Integer, Producto> productos;
	private Map<Integer, OrdenCompra> ordenesCompra;
	
	
	private Controladora() {
		clientes = new TreeMap<String, Cliente>();
		productos = new TreeMap<Integer, Producto>();
		ordenesCompra = new TreeMap<Integer, OrdenCompra>();
		try {
		this.crearCliente("1-1111-1111", "Samantha Carter", "samantha@sg1.com");
		this.crearCliente("2-2222-2222", "Daniel Jackson", "daniel@sg1.com");
		this.crearCliente("3-3333-3333", "Jack O'Neill", "jack@sg1.com");
		this.crearProducto("Arroz", 20.0, "kg", 900.0);
		this.crearProducto("Frijoles", 10.0, "kg", 1000.0);
		this.crearProducto("Harina", 12.5, "kg", 1080.0);
		this.crearOrden("1-1111-1111");
		this.agregarLinea(1, 1, 1.0);
		this.agregarLinea(1, 2, 1.0);
		this.agregarLinea(1, 3, 1.0);
		this.crearOrden("1-1111-1111");
		this.agregarLinea(2, 1, 2.0);
		this.agregarLinea(2, 2, 2.0);
		this.agregarLinea(2, 3, 2.0);
		this.ponerOrdenPendiente(2);
	}
	catch (Exception e) {
		System.out.println(e.toString());
	}
	}
	
	public static Controladora getInstance() {
		if (instance == null)
			instance = new Controladora();
		return instance;
	}
	
	public Map<String,Cliente> obtenerClientes(){
		return clientes;
	}
	
	public List<Cliente> obtenerListadoClientes(){
		List<Cliente> listadoClientes = new ArrayList<Cliente>();
		for (Map.Entry<String, Cliente> e : clientes.entrySet()) {
			listadoClientes.add(e.getValue());
		}
		return listadoClientes;
	}
	
	public List<Producto> obtenerListadoProductos(){
		List<Producto> listadoProductos = new ArrayList<Producto>();
		for (Map.Entry<Integer, Producto> e : productos.entrySet()) {
			listadoProductos.add(e.getValue());
		}
		return listadoProductos;
	}
	
	public List<OrdenCompra> obtenerListadoOrdenesCompra(){
		List<OrdenCompra> listadoOrdenesCompra = new ArrayList<OrdenCompra>();
		for (Map.Entry<Integer, OrdenCompra> e : ordenesCompra.entrySet()) {
			listadoOrdenesCompra.add(e.getValue());
		}
		return listadoOrdenesCompra;
	}
	
	public Cliente obtenerCliente(String id) throws Exception {
		if (!clientes.containsKey(id))
			throw new Exception("El cliente no existe.");
		return clientes.get(id);
	}
	
	public List<OrdenCompra> obtenerOrdenesCliente(String id) throws Exception{
		Cliente c = obtenerCliente(id);
		return new ArrayList<>(c.getOrdenes().values());
	}
	
	public List<OrdenCompra> obtenerOrdenesIniciadasCliente(String id) throws Exception {
        List<OrdenCompra> resultado = new ArrayList<>();
        for (OrdenCompra orden : obtenerOrdenesCliente(id))
            if (orden.getEstado().equalsIgnoreCase("INICIADA"))
                resultado.add(orden);
        return resultado;
    }
 
    public List<OrdenCompra> obtenerOrdenesPendientesCliente(String id) throws Exception {
        List<OrdenCompra> resultado = new ArrayList<>();
        for (OrdenCompra orden : obtenerOrdenesCliente(id))
            if (orden.getEstado().equalsIgnoreCase("PENDIENTE"))
                resultado.add(orden);
        return resultado;
    }
 
    public List<OrdenCompra> obtenerOrdenesTerminadasCliente(String id) throws Exception {
        List<OrdenCompra> resultado = new ArrayList<>();
        for (OrdenCompra orden : obtenerOrdenesCliente(id))
            if (orden.getEstado().equalsIgnoreCase("TERMINADA"))
                resultado.add(orden);
        return resultado;
    }
    
    public void crearCliente(String id, String nombre, String email) throws Exception {
        if (clientes.containsKey(id))
            throw new Exception("Ya existe un cliente con ese id.");
        clientes.put(id, new Cliente(id, nombre, email));
    }
 
    public void actualizarCliente(String id, String nombre, String email) throws Exception {
        Cliente c = obtenerCliente(id);
        c.setNombre(nombre);
        c.setEmail(email);
    }
 
    public void borrarCliente(String id) throws Exception {
        if (!clientes.containsKey(id))
            throw new Exception("El cliente no existe.");
        clientes.remove(id);
    }
    
    public Map<Integer, Producto> obtenerProductos(){
    		return productos;
    }
    
    public Producto obtenerProducto(int codigo) throws Exception {
    		if(!productos.containsKey(codigo))
    			throw new Exception("El producto no existe");
    		return productos.get(codigo);
    }
    
    public void crearProducto(String nombre, double existencias, String unidad, double precio) {
    		Producto p = new Producto(nombre,existencias,unidad,precio);
    		productos.put(p.getCodigo(), p);
    }
    
    public void actualizarProducto(int codigo, String nombre, double existencias, String unidad, double precio) throws Exception {
        Producto producto = obtenerProducto(codigo);
        producto.setNombre(nombre);
        producto.setExistencia(existencias);
        producto.setUnidad(unidad);
        producto.setPrecio(precio);
    }
 
    public void borrarProducto(int codigo) throws Exception {
        if (!productos.containsKey(codigo))
            throw new Exception("El producto no existe.");
        productos.remove(codigo);
    }
    
    public Map<Integer, OrdenCompra> obtenerOrdenes() {
        return ordenesCompra;
    }
 
    public OrdenCompra obtenerOrden(int numero) throws Exception {
        if (!ordenesCompra.containsKey(numero))
            throw new Exception("La orden no existe.");
        return ordenesCompra.get(numero);
    }
 
    public double obtenerTotalPendiente() {
        double total = 0;
        for (OrdenCompra orden : ordenesCompra.values())
            if (orden.getEstado().equalsIgnoreCase("PENDIENTE"))
                total += orden.obtenerTotal();
        return total;
    }
 
    public void crearOrden(String idCliente) throws Exception {
        Cliente cliente = obtenerCliente(idCliente);
        OrdenCompra orden = new OrdenCompra("INICIADA");
        // 
        ordenesCompra.put(orden.getNumero(), orden);
        cliente.getOrdenes().put(orden.getNumero(), orden);
    }
 
    public void borrarOrden(int numero) throws Exception {
        // 
        for (Cliente cliente : clientes.values())
            cliente.getOrdenes().remove(numero);
        ordenesCompra.remove(numero);
    }
 
    public void ponerOrdenPendiente(int numero) throws Exception {
        obtenerOrden(numero).ordenPendiente();
    }
 
    public void ponerOrdenTerminada(int numero) throws Exception {
        obtenerOrden(numero).ordenTerminada();
    }
    
    public List<LineaOrden> obtenerLineasOrden(int numero) throws Exception {
        return obtenerOrden(numero).getLineasOrden();
    }
 
    public void agregarLinea(int numero, int codigoProducto, double cantidad) throws Exception {
        OrdenCompra orden = obtenerOrden(numero);
        Producto producto = obtenerProducto(codigoProducto);
        orden.agregarLinea(new LineaOrden(producto, cantidad));
    }
 
    public void actualizarLinea(int numero, int numeroLinea, int codigoProducto, double cantidad) throws Exception {
        OrdenCompra orden = obtenerOrden(numero);
        Producto producto = obtenerProducto(codigoProducto);
        orden.actualizarLinea(numeroLinea, new LineaOrden(producto, cantidad));
    }
 
    public void borrarLinea(int numero, int numeroLinea) throws Exception {
        obtenerOrden(numero).borrarLinea(numeroLinea);
    }
}



