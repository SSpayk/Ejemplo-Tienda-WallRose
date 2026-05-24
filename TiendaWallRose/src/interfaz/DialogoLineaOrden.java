package interfaz;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import control.Controladora;
import logica.Producto;

public class DialogoLineaOrden extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTable tablaProductos;
	private JTextField campoCantidad;
	private int numeroOrden;
	private int numeroLinea; // -1 si es agregar, >0 si es editar

	public DialogoLineaOrden(JFrame parent, int numeroOrden, int numeroLinea) {
		super(parent, numeroLinea == -1 ? "Agregar Línea" : "Editar Línea", true);
		this.numeroOrden = numeroOrden;
		this.numeroLinea = numeroLinea;
		setSize(450, 320);
		setLocationRelativeTo(parent);
		setResizable(false);
		setLayout(null);

		JLabel lblProducto = new JLabel("Producto:");
		lblProducto.setBounds(15, 15, 100, 20);
		add(lblProducto);

		tablaProductos = new JTable();
		tablaProductos.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "Código", "Nombre", "Precio", "Existencias" }
		));
		tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scroll = new JScrollPane(tablaProductos);
		scroll.setBounds(15, 40, 400, 150);
		add(scroll);

		JLabel lblCantidad = new JLabel("Cantidad:");
		lblCantidad.setBounds(15, 205, 80, 25);
		add(lblCantidad);

		campoCantidad = new JTextField();
		campoCantidad.setBounds(100, 205, 100, 25);
		add(campoCantidad);

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.setBounds(160, 245, 110, 29);
		add(btnAgregar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(290, 245, 110, 29);
		add(btnCancelar);

		btnAgregar.addActionListener(e -> guardar());
		btnCancelar.addActionListener(e -> dispose());

		cargarProductos();
	}

	private void cargarProductos() {
		Controladora control = Controladora.getInstance();
		DefaultTableModel model = (DefaultTableModel) tablaProductos.getModel();
		model.setRowCount(0);
		List<Producto> lista = control.obtenerListadoProductos();
		for (Producto p : lista) {
			model.addRow(new Object[] {
				p.getCodigo(), p.getNombre(), p.getPrecio(), p.getExistencia()
			});
		}
	}

	private void guardar() {
		int fila = tablaProductos.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un producto.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (campoCantidad.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Debe ingresar una cantidad.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		try {
			double cantidad = Double.parseDouble(campoCantidad.getText().trim());
			DefaultTableModel model = (DefaultTableModel) tablaProductos.getModel();
			int codigoProducto = (Integer) model.getValueAt(fila, 0);
			double existencias = (Double) model.getValueAt(fila, 3);

			if (cantidad > existencias) {
				JOptionPane.showMessageDialog(this, "La cantidad no puede ser mayor a las existencias.", "Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Controladora control = Controladora.getInstance();
			if (numeroLinea == -1) {
				control.agregarLinea(numeroOrden, codigoProducto, cantidad);
			} else {
				control.actualizarLinea(numeroOrden, numeroLinea, codigoProducto, cantidad);
			}
			dispose();

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "La cantidad debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}
