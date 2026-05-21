package interfaz;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import control.Controladora;
import logica.Cliente;
import logica.OrdenCompra;

public class DialogoDetalleCliente extends JDialog {

	private JTable tablaOrdenes;
	private JLabel labelTotal;
	private String idCliente;

	public DialogoDetalleCliente(JFrame parent, String id, String nombre, String email) {
		super(parent, "Detalle cliente", true);
		this.idCliente = id;
		setSize(420, 380);
		setLocationRelativeTo(parent);
		setResizable(false);
		setLayout(null);

		JLabel labelId = new JLabel("ID:         " + id);
		labelId.setBounds(15, 15, 300, 20);
		add(labelId);

		JLabel labelNombre = new JLabel("Nombre:  " + nombre);
		labelNombre.setBounds(15, 40, 300, 20);
		add(labelNombre);

		JLabel labelEmail = new JLabel("Email:      " + email);
		labelEmail.setBounds(15, 65, 300, 20);
		add(labelEmail);

		JLabel labelOrdenes = new JLabel("Órdenes del cliente:");
		labelOrdenes.setBounds(15, 100, 200, 20);
		add(labelOrdenes);

		tablaOrdenes = new JTable();
		tablaOrdenes.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "Número", "Fecha", "Estado" }
		));
		tablaOrdenes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scroll = new JScrollPane(tablaOrdenes);
		scroll.setBounds(15, 125, 260, 170);
		add(scroll);

		JButton botonTodas = new JButton("Todas");
		botonTodas.setBounds(290, 125, 100, 29);
		add(botonTodas);

		JButton botonIniciadas = new JButton("Iniciadas");
		botonIniciadas.setBounds(290, 165, 100, 29);
		add(botonIniciadas);

		JButton botonPendientes = new JButton("Pendientes");
		botonPendientes.setBounds(290, 205, 100, 29);
		add(botonPendientes);

		JButton botonTerminadas = new JButton("Terminadas");
		botonTerminadas.setBounds(290, 245, 100, 29);
		add(botonTerminadas);

		JLabel labelTotalTexto = new JLabel("Total pendiente:");
		labelTotalTexto.setBounds(15, 310, 120, 20);
		add(labelTotalTexto);

		labelTotal = new JLabel("");
		labelTotal.setBounds(140, 310, 200, 20);
		add(labelTotal);

		botonTodas.addActionListener(e -> cargarOrdenes("TODAS"));
		botonIniciadas.addActionListener(e -> cargarOrdenes("INICIADA"));
		botonPendientes.addActionListener(e -> cargarOrdenes("PENDIENTE"));
		botonTerminadas.addActionListener(e -> cargarOrdenes("TERMINADA"));

		cargarOrdenes("TODAS");
	}

	private void cargarOrdenes(String filtro) {
		try {
			Controladora control = Controladora.getInstance();

			// calculo el total pendiente desde el cliente directamente
			Cliente cliente = control.obtenerCliente(idCliente);
			labelTotal.setText(cliente.obtenerTotalPendiente().toString());

			List<OrdenCompra> ordenes;
			if (filtro.equals("TODAS")) {
				ordenes = control.obtenerOrdenesCliente(idCliente);
			} else if (filtro.equals("INICIADA")) {
				ordenes = control.obtenerOrdenesIniciadasCliente(idCliente);
			} else if (filtro.equals("PENDIENTE")) {
				ordenes = control.obtenerOrdenesPendientesCliente(idCliente);
			} else {
				ordenes = control.obtenerOrdenesTerminadasCliente(idCliente);
			}

			DefaultTableModel model = (DefaultTableModel) tablaOrdenes.getModel();
			model.setRowCount(0);
			for (OrdenCompra orden : ordenes) {
				model.addRow(new Object[] {
					orden.getNumero(),
					orden.getFecha(),
					orden.getEstado()
				});
			}

		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}
