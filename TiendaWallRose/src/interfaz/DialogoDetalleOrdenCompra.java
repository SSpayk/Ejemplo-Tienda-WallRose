package interfaz;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import control.Controladora;
import logica.Cliente;
import logica.LineaOrden;
import logica.OrdenCompra;

public class DialogoDetalleOrdenCompra extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTable tablaLineas;
	private JLabel labelEstado;
	private JLabel labelCosto;
	private JLabel labelImpuesto;
	private JLabel labelTotal;
	private JButton btnAgregarL;
	private JButton btnEditarL;
	private JButton btnBorrarL;
	private JButton btnPendiente;
	private JButton btnTerminar;
	private int numeroOrden;

	public DialogoDetalleOrdenCompra(JFrame parent, int numeroOrden) {
		super(parent, "Detalle Orden de Compra", true);
		this.numeroOrden = numeroOrden;
		setSize(560, 420);
		setLocationRelativeTo(parent);
		setResizable(false);
		setLayout(null);

		// info orden
		JLabel lblNumero = new JLabel("Número orden: " + numeroOrden);
		lblNumero.setBounds(15, 15, 200, 20);
		add(lblNumero);

		// busco el cliente
		String infoCliente = "";
		Controladora control = Controladora.getInstance();
		for (Cliente c : control.obtenerListadoClientes()) {
			if (c.getOrdenes().containsKey(numeroOrden)) {
				infoCliente = c.getId() + " - " + c.getNombre();
				break;
			}
		}
		JLabel lblCliente = new JLabel("Cliente: " + infoCliente);
		lblCliente.setBounds(15, 40, 350, 20);
		add(lblCliente);

		try {
			OrdenCompra orden = control.obtenerOrden(numeroOrden);
			JLabel lblFecha = new JLabel("Fecha: " + orden.getFecha().toLocalDate());
			lblFecha.setBounds(350, 15, 200, 20);
			add(lblFecha);
		} catch (Exception e) {}

		JLabel lblEstadoTxt = new JLabel("Estado:");
		lblEstadoTxt.setBounds(350, 40, 60, 20);
		add(lblEstadoTxt);

		labelEstado = new JLabel("");
		labelEstado.setBounds(415, 40, 120, 20);
		add(labelEstado);

		// tabla de lineas
		JLabel lblLineas = new JLabel("Líneas de la orden:");
		lblLineas.setBounds(15, 70, 200, 20);
		add(lblLineas);

		tablaLineas = new JTable();
		tablaLineas.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "N°", "Cod. Producto", "Nombre", "Cantidad", "Costo" }
		));
		tablaLineas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scroll = new JScrollPane(tablaLineas);
		scroll.setBounds(15, 95, 390, 170);
		add(scroll);

		// botones de lineas
		btnAgregarL = new JButton("Agregar");
		btnAgregarL.setBounds(420, 95, 110, 29);
		add(btnAgregarL);

		btnEditarL = new JButton("Editar");
		btnEditarL.setBounds(420, 135, 110, 29);
		add(btnEditarL);

		btnBorrarL = new JButton("Borrar");
		btnBorrarL.setBounds(420, 175, 110, 29);
		add(btnBorrarL);

		// totales
		labelCosto = new JLabel("Costo: ");
		labelCosto.setBounds(15, 280, 180, 20);
		add(labelCosto);

		labelImpuesto = new JLabel("Impuesto: ");
		labelImpuesto.setBounds(15, 305, 180, 20);
		add(labelImpuesto);

		labelTotal = new JLabel("Total: ");
		labelTotal.setBounds(15, 330, 180, 20);
		add(labelTotal);

		// botones estado
		btnPendiente = new JButton("Pendiente");
		btnPendiente.setBounds(280, 330, 110, 29);
		add(btnPendiente);

		btnTerminar = new JButton("Terminar");
		btnTerminar.setBounds(420, 330, 110, 29);
		add(btnTerminar);

		
		btnAgregarL.addActionListener(e -> agregarLinea());
		btnEditarL.addActionListener(e -> editarLinea());
		btnBorrarL.addActionListener(e -> borrarLinea());
		btnPendiente.addActionListener(e -> ponerPendiente());
		btnTerminar.addActionListener(e -> ponerTerminada());

		cargarDatos();
	}

	private void cargarDatos() {
		try {
			Controladora control = Controladora.getInstance();
			OrdenCompra orden = control.obtenerOrden(numeroOrden);

			labelEstado.setText(orden.getEstado());

			// terminada desactivo los botones de lineas
			boolean terminada = orden.getEstado().equalsIgnoreCase("TERMINADA");
			btnAgregarL.setEnabled(!terminada);
			btnEditarL.setEnabled(!terminada);
			btnBorrarL.setEnabled(!terminada);

		
			DefaultTableModel model = (DefaultTableModel) tablaLineas.getModel();
			model.setRowCount(0);
			List<LineaOrden> lineas = control.obtenerLineasOrden(numeroOrden);
			int numeroLinea = 1;
			for (LineaOrden l : lineas) {
				String cantidad = l.getCantidad() + " " + l.obtenerProducto().getUnidad();
				model.addRow(new Object[] {
					numeroLinea,
					l.obtenerProducto().getCodigo(),
					l.obtenerProducto().getNombre(),
					cantidad,
					l.obtenerCosto()
				});
				numeroLinea++;
			}

			// actualizo totales
			labelCosto.setText("Costo: " + orden.obtenerCosto());
			labelImpuesto.setText("Impuesto: " + orden.obtenerImpuesto());
			labelTotal.setText("Total: " + orden.obtenerTotal());

		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void agregarLinea() {
		DialogoLineaOrden dialogo = new DialogoLineaOrden(null, numeroOrden, -1);
		dialogo.setVisible(true);
		cargarDatos();
	}
 
	private void editarLinea() {
		int fila = tablaLineas.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar una línea.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		int numeroLinea = (Integer) tablaLineas.getModel().getValueAt(fila, 0);
		DialogoLineaOrden dialogo = new DialogoLineaOrden(null, numeroOrden, numeroLinea);
		dialogo.setVisible(true);
		cargarDatos();
	}

	private void borrarLinea() {
		int fila = tablaLineas.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar una línea.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		int numeroLinea = (Integer) tablaLineas.getModel().getValueAt(fila, 0);
		int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar la línea " + numeroLinea + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (respuesta == JOptionPane.YES_OPTION) {
			try {
				Controladora.getInstance().borrarLinea(numeroOrden, numeroLinea);
				cargarDatos();
			} catch (Exception e) {
				JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	private void ponerPendiente() {
		try {
			Controladora.getInstance().ponerOrdenPendiente(numeroOrden);
			cargarDatos();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void ponerTerminada() {
		try {
			Controladora.getInstance().ponerOrdenTerminada(numeroOrden);
			cargarDatos();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}
