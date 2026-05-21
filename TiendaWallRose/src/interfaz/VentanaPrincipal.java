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

import java.awt.Color;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class VentanaPrincipal {

	private JFrame frame;
	private JTable tablaClientes;
	private JScrollPane scrollPane;
	private JButton botonBorrar;
	private JButton botonAgregar;
	private JButton botonEditar;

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
		
		JButton botonVer = new JButton("Ver");
		botonVer.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        verCliente();
		    }
		});
		botonVer.setBounds(511, 81, 85, 29);
		panelClientes.add(botonVer);
		
		botonAgregar = new JButton("Agregar");
		botonAgregar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        agregarCliente();
		    }
		});
		botonAgregar.setBounds(511, 139, 85, 29);
		panelClientes.add(botonAgregar);
		
		botonEditar = new JButton("Editar");
		botonEditar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        editarCliente();
		    }
		});
		botonEditar.setBounds(511, 198, 85, 29);
		panelClientes.add(botonEditar);
		
		botonBorrar = new JButton("Borrar");
		botonBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				borrarCliente();
			}
		});
		botonBorrar.setBounds(511, 258, 85, 29);
		panelClientes.add(botonBorrar);
		
		JPanel panelOrdenes = new JPanel();
		tabbedPane.addTab("Ordenes", null, panelOrdenes, null);
		panelOrdenes.setLayout(null);
		
		JButton btnNewButton_1 = new JButton("New button");
		btnNewButton_1.setBounds(256, 170, 84, 20);
		panelOrdenes.add(btnNewButton_1);
		
		JPanel panelProductos = new JPanel();
		tabbedPane.addTab("Productos", null, panelProductos, null);
		panelProductos.setLayout(null);
		
		JButton btnNewButton_2 = new JButton("New button");
		btnNewButton_2.setBounds(163, 86, 84, 20);
		panelProductos.add(btnNewButton_2);
	}
}
