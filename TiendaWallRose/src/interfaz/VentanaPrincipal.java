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

	    JTextField campoNombre = new JTextField((String) model.getValueAt(fila, 1));
	    JTextField campoEmail = new JTextField((String) model.getValueAt(fila, 2));

	    JPanel panel = new JPanel(new GridLayout(3, 2, 5, 10));
	    panel.add(new JLabel("ID:"));
	    panel.add(new JLabel(id)); // el ID solo se muestra, no se edita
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
	    panel.add(new JLabel(String.valueOf(codigo))); // solo se muestra, no se edita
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
		scrollPane.setBounds(10, 81, 461, 261);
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
		btnVer.setBounds(511, 81, 85, 29);
		panelClientes.add(btnVer);
		
		btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        agregarCliente();
		    }
		});
		btnAgregar.setBounds(511, 139, 85, 29);
		panelClientes.add(btnAgregar);
		
		btnEditar = new JButton("Editar");
		btnEditar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        editarCliente();
		    }
		});
		btnEditar.setBounds(511, 198, 85, 29);
		panelClientes.add(btnEditar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				borrarCliente();
			}
		});
		btnBorrar.setBounds(511, 258, 85, 29);
		panelClientes.add(btnBorrar);
		
		JPanel panelOrdenes = new JPanel();
		tabbedPane.addTab("Ordenes", null, panelOrdenes, null);
		panelOrdenes.setLayout(null);
		
		JButton btnNewButton_1 = new JButton("New button");
		btnNewButton_1.setBounds(256, 170, 84, 20);
		panelOrdenes.add(btnNewButton_1);
		
		JPanel panelProductos = new JPanel();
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
