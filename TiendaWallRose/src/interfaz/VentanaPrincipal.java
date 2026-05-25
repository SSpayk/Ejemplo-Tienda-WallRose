package interfaz;

import java.awt.EventQueue;
import java.awt.GridLayout;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import control.Controladora;
import logica.Cliente;
import logica.Producto;
import logica.OrdenCompra;

import java.awt.Color;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class VentanaPrincipal {

	private JFrame frame;
	private JTable tablaClientes;
	private JScrollPane scrollPane;
	private JButton btnBorrar;
	private JButton btnAgregar;
	private JButton btnEditar;
	private JTable tablaProductos;
	private JScrollPane scrollPane2;
	private JButton btnAgregarP;
	private JButton btnEditarP;
	private JButton btnBorrarP;
	private JTable tablaOrdenesCompra;
	private JScrollPane scrollPane3;
	private JButton btnNuevaO;
	private JButton btnDetalleO;
	private JButton btnBorrarO;
	private JLabel labelTotalPendienteO;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal window = new VentanaPrincipal();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	private void verCliente() {
	    int fila = tablaClientes.getSelectedRow();
	    if (fila == -1) {
	        JOptionPane.showMessageDialog(frame, "Debe seleccionar un cliente.", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }
	    DefaultTableModel model = (DefaultTableModel) tablaClientes.getModel();
	    String id     = (String) model.getValueAt(fila, 0);
	    String nombre = (String) model.getValueAt(fila, 1);
	    String email  = (String) model.getValueAt(fila, 2);

	    DialogoDetalleCliente dialogo = new DialogoDetalleCliente(frame, id, nombre, email);
	    dialogo.setVisible(true);
	}
	
	private void agregarCliente() {
	    JTextField campoId = new JTextField();
	    JTextField campoNombre = new JTextField();
	    JTextField campoEmail = new JTextField();

	    JPanel panel = new JPanel(new GridLayout(3, 2, 5, 10));
	    panel.add(new JLabel("ID:"));
	    panel.add(campoId);
	    panel.add(new JLabel("Nombre:"));
	    panel.add(campoNombre);
	    panel.add(new JLabel("Email:"));
	    panel.add(campoEmail);

	    int respuesta = JOptionPane.showConfirmDialog(frame, panel, "Agregar Cliente", JOptionPane.OK_CANCEL_OPTION);
	    if (respuesta == JOptionPane.OK_OPTION) {
	        String id = campoId.getText().trim();
	        String nombre = campoNombre.getText().trim();
	        String email = campoEmail.getText().trim();

	        if (id.isEmpty() || nombre.isEmpty() || email.isEmpty()) {
	            JOptionPane.showMessageDialog(frame, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	        
	        if (!Cliente.esEmailValido(email)) {
	            JOptionPane.showMessageDialog(frame, "El email no es válido.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        try {
	            Controladora control = Controladora.getInstance();
	            control.crearCliente(id, nombre, email);
	            cargarClientes();
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}
	
	private void editarCliente() {
	    int fila = tablaClientes.getSelectedRow();
	    if (fila == -1) {
	        JOptionPane.showMessageDialog(frame, "Debe seleccionar un cliente.", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    DefaultTableModel model = (DefaultTableModel) tablaClientes.getModel();
	    String id = (String) model.getValueAt(fila, 0);
	    
	    try {
	        Controladora control = Controladora.getInstance();
	        if (!control.obtenerOrdenesCliente(id).isEmpty()) {
	            JOptionPane.showMessageDialog(frame, "No se puede editar un cliente que tiene órdenes.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	    } catch (Exception e) {
	        JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    JTextField campoNombre = new JTextField((String) model.getValueAt(fila, 1));
	    JTextField campoEmail = new JTextField((String) model.getValueAt(fila, 2));

	    JPanel panel = new JPanel(new GridLayout(3, 2, 5, 10));
	    panel.add(new JLabel("ID:"));
	    panel.add(new JLabel(id)); // el ID solo se muestra
	    panel.add(new JLabel("Nombre:"));
	    panel.add(campoNombre);
	    panel.add(new JLabel("Email:"));
	    panel.add(campoEmail);

	    int respuesta = JOptionPane.showConfirmDialog(frame, panel, "Editar Cliente", JOptionPane.OK_CANCEL_OPTION);
	    if (respuesta == JOptionPane.OK_OPTION) {
	        String nombre = campoNombre.getText().trim();
	        String email = campoEmail.getText().trim();

	        if (nombre.isEmpty() || email.isEmpty()) {
	            JOptionPane.showMessageDialog(frame, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	        
	        if (!Cliente.esEmailValido(email)) {
	            JOptionPane.showMessageDialog(frame, "El email no es válido.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        try {
	            Controladora control = Controladora.getInstance();
	            control.actualizarCliente(id, nombre, email);
	            cargarClientes();
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}
	
	private void borrarCliente() {
		int numeroFila = tablaClientes.getSelectedRow();
		if (numeroFila == -1) {
			JOptionPane.showMessageDialog(
					frame, "Debe seleccionar un cliente.", "Error", JOptionPane.ERROR_MESSAGE);
		} else {
			DefaultTableModel model = (DefaultTableModel)tablaClientes.getModel();
			String idCliente = (String)model.getValueAt(numeroFila, 0);
			String nombreCliente = (String)model.getValueAt(numeroFila, 1);
			int respuesta = JOptionPane.showConfirmDialog(frame, 
					"Se eliminará la información del cliente " + nombreCliente + " (id="+ idCliente +") y todas sus órdenes asociadas.",
					"Confirmar", 
					JOptionPane.YES_NO_OPTION);
			if (respuesta == JOptionPane.YES_OPTION) {
				Controladora control = Controladora.getInstance();
				try {
					control.borrarCliente(idCliente);
					cargarClientes();
				}
				catch (Exception e) {
					JOptionPane.showMessageDialog(
							frame, 
							"Error al borrar cliente: " + e.toString(), 
							"Error", 
							JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}
	
	private void agregarProducto() {
	    JTextField campoNombre = new JTextField();
	    JTextField campoExistencias = new JTextField();
	    JTextField campoUnidad = new JTextField();
	    JTextField campoPrecio = new JTextField();

	    JPanel panel = new JPanel(new GridLayout(4, 2, 5, 10));
	    panel.add(new JLabel("Nombre:"));
	    panel.add(campoNombre);
	    panel.add(new JLabel("Existencias:"));
	    panel.add(campoExistencias);
	    panel.add(new JLabel("Unidad:"));
	    panel.add(campoUnidad);
	    panel.add(new JLabel("Precio:"));
	    panel.add(campoPrecio);

	    int respuesta = JOptionPane.showConfirmDialog(frame, panel, "Agregar Producto", JOptionPane.OK_CANCEL_OPTION);
	    if (respuesta == JOptionPane.OK_OPTION) {
	        String nombre = campoNombre.getText().trim();
	        String unidad = campoUnidad.getText().trim();

	        if (nombre.isEmpty() || campoExistencias.getText().trim().isEmpty() 
	                || unidad.isEmpty() || campoPrecio.getText().trim().isEmpty()) {
	            JOptionPane.showMessageDialog(frame, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        try {
	            double existencias = Double.parseDouble(campoExistencias.getText().trim());
	            double precio = Double.parseDouble(campoPrecio.getText().trim());
	            Controladora control = Controladora.getInstance();
	            control.crearProducto(nombre, existencias, unidad, precio);
	            cargarProductos();
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(frame, "Existencias y precio deben ser números.", "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}
	
	private void editarProducto() {
	    int fila = tablaProductos.getSelectedRow();
	    if (fila == -1) {
	        JOptionPane.showMessageDialog(frame, "Debe seleccionar un producto.", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    DefaultTableModel model = (DefaultTableModel) tablaProductos.getModel();
	    int codigo = (Integer) model.getValueAt(fila, 0);

	    JTextField campoNombre = new JTextField((String) model.getValueAt(fila, 1));
	    JTextField campoExistencias = new JTextField(model.getValueAt(fila, 2).toString());
	    JTextField campoUnidad = new JTextField((String) model.getValueAt(fila, 3));
	    JTextField campoPrecio = new JTextField(model.getValueAt(fila, 4).toString());

	    JPanel panel = new JPanel(new GridLayout(5, 2, 5, 10));
	    panel.add(new JLabel("Código:"));
	    panel.add(new JLabel(String.valueOf(codigo))); // solo se muestra
	    panel.add(new JLabel("Nombre:"));
	    panel.add(campoNombre);
	    panel.add(new JLabel("Existencias:"));
	    panel.add(campoExistencias);
	    panel.add(new JLabel("Unidad:"));
	    panel.add(campoUnidad);
	    panel.add(new JLabel("Precio:"));
	    panel.add(campoPrecio);

	    int respuesta = JOptionPane.showConfirmDialog(frame, panel, "Editar Producto", JOptionPane.OK_CANCEL_OPTION);
	    if (respuesta == JOptionPane.OK_OPTION) {
	        String nombre = campoNombre.getText().trim();
	        String unidad = campoUnidad.getText().trim();

	        if (nombre.isEmpty() || campoExistencias.getText().trim().isEmpty()
	                || unidad.isEmpty() || campoPrecio.getText().trim().isEmpty()) {
	            JOptionPane.showMessageDialog(frame, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        try {
	            double existencias = Double.parseDouble(campoExistencias.getText().trim());
	            double precio = Double.parseDouble(campoPrecio.getText().trim());
	            Controladora control = Controladora.getInstance();
	            control.actualizarProducto(codigo, nombre, existencias, unidad, precio);
	            cargarProductos();
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(frame, "Existencias y precio deben ser números.", "Error", JOptionPane.ERROR_MESSAGE);
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}
	
	private void borrarProducto() {
	    int fila = tablaProductos.getSelectedRow();
	    if (fila == -1) {
	        JOptionPane.showMessageDialog(frame, "Debe seleccionar un producto.", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }

	    DefaultTableModel model = (DefaultTableModel) tablaProductos.getModel();
	    int codigo = (Integer) model.getValueAt(fila, 0);
	    String nombre = (String) model.getValueAt(fila, 1);

	    int respuesta = JOptionPane.showConfirmDialog(frame,
	            "Se eliminará el producto " + nombre + " (código=" + codigo + ").",
	            "Confirmar",
	            JOptionPane.YES_NO_OPTION);
	    if (respuesta == JOptionPane.YES_OPTION) {
	        try {
	            Controladora control = Controladora.getInstance();
	            control.borrarProducto(codigo);
	            cargarProductos();
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(frame, "Error al borrar producto: " + e.toString(), "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}
	
	private void nuevaOrden() {
	    // tabla para seleccionar cliente
	    DefaultTableModel modelClientes = new DefaultTableModel(
	        new Object[][] {}, new String[] { "ID", "Nombre" }
	    );
	    JTable tablaSeleccion = new JTable(modelClientes);
	    tablaSeleccion.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

	    Controladora control = Controladora.getInstance();
	    for (Cliente c : control.obtenerListadoClientes()) {
	        modelClientes.addRow(new Object[] { c.getId(), c.getNombre() });
	    }

	    JScrollPane scroll = new JScrollPane(tablaSeleccion);
	    scroll.setPreferredSize(new java.awt.Dimension(300, 150));

	    int respuesta = JOptionPane.showConfirmDialog(frame, scroll, "Seleccionar Cliente", JOptionPane.OK_CANCEL_OPTION);
	    if (respuesta == JOptionPane.OK_OPTION) {
	        int fila = tablaSeleccion.getSelectedRow();
	        if (fila == -1) {
	            JOptionPane.showMessageDialog(frame, "Debe seleccionar un cliente.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	        String idCliente = (String) modelClientes.getValueAt(fila, 0);
	        try {
	            control.crearOrden(idCliente);
	            cargarOrdenesCompra();
	            actualizarTotalPendiente();
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}

	private void borrarOrden() {
	    int fila = tablaOrdenesCompra.getSelectedRow();
	    if (fila == -1) {
	        JOptionPane.showMessageDialog(frame, "Debe seleccionar una orden.", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }
	    DefaultTableModel model = (DefaultTableModel) tablaOrdenesCompra.getModel();
	    int numero = (Integer) model.getValueAt(fila, 0);

	    int respuesta = JOptionPane.showConfirmDialog(frame,
	            "Se eliminará la orden número " + numero + ".",
	            "Confirmar", JOptionPane.YES_NO_OPTION);
	    if (respuesta == JOptionPane.YES_OPTION) {
	        try {
	            Controladora control = Controladora.getInstance();
	            control.borrarOrden(numero);
	            cargarOrdenesCompra();
	            actualizarTotalPendiente();
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}

	private void verDetalleOrden() {
	    int fila = tablaOrdenesCompra.getSelectedRow();
	    if (fila == -1) {
	        JOptionPane.showMessageDialog(frame, "Debe seleccionar una orden.", "Error", JOptionPane.ERROR_MESSAGE);
	        return;
	    }
	    DefaultTableModel model = (DefaultTableModel) tablaOrdenesCompra.getModel();
	    int numero = (Integer) model.getValueAt(fila, 0);

	    DialogoDetalleOrdenCompra dialogo = new DialogoDetalleOrdenCompra(frame, numero);
	    dialogo.setVisible(true);
	    cargarOrdenesCompra();
	    cargarProductos();
	    actualizarTotalPendiente();
	}

	private void actualizarTotalPendiente() {
	    Controladora control = Controladora.getInstance();
	    labelTotalPendienteO.setText("Total pendiente: " + control.obtenerTotalPendiente());
	}
	
	private void cargarClientes() {
		Controladora control = Controladora.getInstance();
		DefaultTableModel model = (DefaultTableModel) tablaClientes.getModel();
		model.setRowCount(0);
		List<Cliente> listaClientes = control.obtenerListadoClientes();
		for (Cliente cliente : listaClientes) {
			Object[] fila = new Object[] {cliente.getId(), cliente.getNombre(), cliente.getEmail()};
			model.addRow(fila);
		}
	}
	
	private void cargarProductos() {
		Controladora control = Controladora.getInstance();
		DefaultTableModel model = (DefaultTableModel) tablaProductos.getModel();
		model.setRowCount(0);
		List<Producto> listaProductos = control.obtenerListadoProductos();
		for (Producto producto : listaProductos) {
			Object[] fila = new Object[] {producto.getCodigo(), producto.getNombre(), 
					producto.getExistencia(), producto.getUnidad(), producto.getPrecio()};
			model.addRow(fila);
		}
	}
	
	private void cargarOrdenesCompra() {
		Controladora control = Controladora.getInstance();
		DefaultTableModel model = (DefaultTableModel) tablaOrdenesCompra.getModel();
		model.setRowCount(0);
		List<OrdenCompra> listaOrdenesCompra = control.obtenerListadoOrdenesCompra();
		for (OrdenCompra ordenCompra : listaOrdenesCompra) {
			Object[] fila = new Object[] {ordenCompra.getNumero(), ordenCompra.getFecha(),
					ordenCompra.getEstado()};
			model.addRow(fila);
		}
	}
	
	private void cargarDatos() {
		try {
		Controladora.cargarDatos();
		cargarClientes();
		cargarProductos();
		cargarOrdenesCompra();
		actualizarTotalPendiente();
		}
		catch (Exception e) {
			JOptionPane.showMessageDialog(frame, "Error al cargar datos: " + e.toString(), 
					"Error", JOptionPane.ERROR_MESSAGE);
		}
		}
	
	private void guardarDatos() {
		try {
			Controladora.guardarDatos();
		}
		catch (Exception e) {
			JOptionPane.showMessageDialog(frame, "Error al cargar datos: " + e.toString(), 
					"Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Create the application.
	 */
	public VentanaPrincipal() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBackground(new Color(255, 255, 255));
		frame.setResizable(false);
		frame.setBounds(100, 100, 654, 477);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(new BorderLayout(0, 0));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		frame.getContentPane().add(tabbedPane, BorderLayout.CENTER);
		
		JPanel panelClientes = new JPanel();
		panelClientes.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				cargarClientes();
			}
		});
		panelClientes.setBackground(new Color(255, 255, 255));
		tabbedPane.addTab("Clientes", null, panelClientes, null);
		panelClientes.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 30, 484, 309);
		panelClientes.add(scrollPane);
		
		tablaClientes = new JTable();
		tablaClientes.setBackground(new Color(255, 255, 255));
		tablaClientes.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Nombre", "Email"
			}
		) {
			Class[] columnTypes = new Class[] {
				String.class, String.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tablaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		
		tablaClientes.getColumnModel().getColumn(0).setPreferredWidth(143);
		tablaClientes.getColumnModel().getColumn(1).setPreferredWidth(289);
		tablaClientes.getColumnModel().getColumn(2).setPreferredWidth(192);
		scrollPane.setViewportView(tablaClientes);
		
		JButton btnVer = new JButton("Ver");
		btnVer.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        verCliente();
		    }
		});
		btnVer.setBounds(511, 29, 85, 29);
		panelClientes.add(btnVer);
		
		btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        agregarCliente();
		    }
		});
		btnAgregar.setBounds(511, 79, 85, 29);
		panelClientes.add(btnAgregar);
		
		btnEditar = new JButton("Editar");
		btnEditar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        editarCliente();
		    }
		});
		btnEditar.setBounds(511, 130, 85, 29);
		panelClientes.add(btnEditar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				borrarCliente();
			}
		});
		btnBorrar.setBounds(511, 177, 85, 29);
		panelClientes.add(btnBorrar);
		
		JButton btnGuardar = new JButton("Guardar Datos");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarDatos();
			}
		});
		btnGuardar.setBounds(512, 310, 113, 29);
		panelClientes.add(btnGuardar);
		
		JButton btnCargar = new JButton("Cargar Datos");
		btnCargar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarDatos();
			}
		});
		btnCargar.setBounds(511, 349, 114, 29);
		panelClientes.add(btnCargar);
		
		JPanel panelOrdenes = new JPanel();
		panelOrdenes.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
				cargarOrdenesCompra();
				actualizarTotalPendiente();
			}
		});
		tabbedPane.addTab("Ordenes", null, panelOrdenes, null);
		panelOrdenes.setLayout(null);
		
		btnNuevaO = new JButton("Nueva");
		btnNuevaO.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        nuevaOrden();
		    }
		});
		btnNuevaO.setBounds(527, 78, 85, 29);
		panelOrdenes.add(btnNuevaO);
		
		btnBorrarO = new JButton("Borrar");
		btnBorrarO.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        borrarOrden();
		    }
		});
		btnBorrarO.setBounds(527, 234, 85, 29);
		panelOrdenes.add(btnBorrarO);
		
		btnDetalleO = new JButton("Detalle");
		btnDetalleO.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        verDetalleOrden();
		    }
		});
		btnDetalleO.setBounds(527, 154, 85, 29);
		panelOrdenes.add(btnDetalleO);
		
		scrollPane3 = new JScrollPane();
		scrollPane3.setBounds(42, 46, 443, 227);
		panelOrdenes.add(scrollPane3);
		
		tablaOrdenesCompra = new JTable();
		tablaOrdenesCompra.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"N\u00FAmero", "Fecha", "Estado"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, Object.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tablaOrdenesCompra.getColumnModel().getColumn(0).setPreferredWidth(158);
		tablaOrdenesCompra.getColumnModel().getColumn(1).setPreferredWidth(233);
		tablaOrdenesCompra.getColumnModel().getColumn(2).setPreferredWidth(257);
		scrollPane3.setViewportView(tablaOrdenesCompra); 
		
		labelTotalPendienteO = new JLabel("Total pendiente: 0.0");
		labelTotalPendienteO.setBounds(42, 285, 250, 20);
		panelOrdenes.add(labelTotalPendienteO);
		
		JPanel panelProductos = new JPanel();
		panelProductos.setBackground(new Color(255, 255, 255));
		panelProductos.addComponentListener(new ComponentAdapter() {
		    @Override
		    public void componentShown(ComponentEvent e) {
		        cargarProductos();
		    }
		});
		tabbedPane.addTab("Productos", null, panelProductos, null);
		panelProductos.setLayout(null);
		
		btnAgregarP = new JButton("Agregar");
		btnAgregarP.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        agregarProducto();
		    }
		});
		btnAgregarP.setBounds(528, 98, 85, 29);
		panelProductos.add(btnAgregarP);
		
		btnEditarP = new JButton("Editar");
		btnEditarP.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        editarProducto();
		    }
		});
		btnEditarP.setBounds(528, 161, 85, 29);
		panelProductos.add(btnEditarP);
		
		btnBorrarP = new JButton("Borrar");
		btnBorrarP.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        borrarProducto();
		    }
		});
		btnBorrarP.setBounds(528, 242, 85, 29);
		panelProductos.add(btnBorrarP);
		
		scrollPane2 = new JScrollPane();
		scrollPane2.setBounds(23, 24, 442, 316);
		panelProductos.add(scrollPane2);
		
		tablaProductos = new JTable();
		tablaProductos.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"C\u00F3digo", "Nombre", "Existencias", "Unidad", "Precio"
			}
		) {
			Class[] columnTypes = new Class[] {
				Integer.class, String.class, Double.class, String.class, Double.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		tablaProductos.getColumnModel().getColumn(0).setPreferredWidth(106);
		tablaProductos.getColumnModel().getColumn(1).setPreferredWidth(172);
		tablaProductos.getColumnModel().getColumn(2).setPreferredWidth(131);
		tablaProductos.getColumnModel().getColumn(3).setPreferredWidth(113);
		tablaProductos.getColumnModel().getColumn(4).setPreferredWidth(124);
		scrollPane2.setViewportView(tablaProductos);
	}
}
