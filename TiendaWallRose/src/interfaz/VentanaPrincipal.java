package interfaz;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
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
	private JLabel labelMensaje;
	private JTable tablaClientes;
	private JScrollPane scrollPane;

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
		
		JButton botonActualizar = new JButton("Actualizar");
		botonActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarMensaje();
			}
		});
		botonActualizar.setBounds(71, 19, 107, 39);
		panelClientes.add(botonActualizar);
		
		labelMensaje = new JLabel("Hola");
		labelMensaje.setBounds(25, 28, 70, 20);
		panelClientes.add(labelMensaje);
		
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
		botonVer.setBounds(511, 81, 85, 29);
		panelClientes.add(botonVer);
		
		JButton botonAgregar = new JButton("Agregar");
		botonAgregar.setBounds(511, 139, 85, 29);
		panelClientes.add(botonAgregar);
		
		JButton botonEditar = new JButton("Editar");
		botonEditar.setBounds(511, 198, 85, 29);
		panelClientes.add(botonEditar);
		
		JButton botonBorrar = new JButton("Borrar");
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
	
	private void actualizarMensaje() {
		labelMensaje.setText("Adiós");
	}
}
