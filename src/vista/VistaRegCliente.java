package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class VistaRegCliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtNombres;
	private JTextField txtApellidos;
	private JTextField txtEdad;
	private JTextField txtCelular;
	private JTextField txtDireccion;
	private JTextField txtIdUsuario;
	private JTextArea txtInfoCliente;
	private JButton btnRegistrar;
	private JButton btnBuscar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JButton btnVolver;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaRegCliente window = new VistaRegCliente();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VistaRegCliente() {
		initialize();
	}

	private void initialize() {
		setTitle("Gestión de Clientes");
		setBounds(100, 100, 720, 470);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setBounds(0, 0, 704, 395);
		splitPane.setResizeWeight(0.52);
		getContentPane().add(splitPane, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		splitPane.setLeftComponent(panel);
		panel.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Datos del Cliente");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblTitulo.setBounds(15, 11, 250, 30);
		panel.add(lblTitulo);
		
		JLabel lblNombres = new JLabel("Nombre(s):");
		lblNombres.setBounds(15, 52, 100, 14);
		panel.add(lblNombres);
		
		txtNombres = new JTextField();
		txtNombres.setBounds(15, 68, 285, 20);
		panel.add(txtNombres);
		txtNombres.setColumns(10);
		
		JLabel lblApellidos = new JLabel("Apellido(s):");
		lblApellidos.setBounds(15, 96, 100, 14);
		panel.add(lblApellidos);
		
		txtApellidos = new JTextField();
		txtApellidos.setBounds(15, 112, 285, 20);
		panel.add(txtApellidos);
		txtApellidos.setColumns(10);
		
		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(15, 140, 46, 14);
		panel.add(lblEdad);
		
		txtEdad = new JTextField();
		txtEdad.setBounds(15, 156, 65, 20);
		panel.add(txtEdad);
		txtEdad.setColumns(10);
		
		JLabel lblCelular = new JLabel("Celular:");
		lblCelular.setBounds(100, 140, 80, 14);
		panel.add(lblCelular);
		
		txtCelular = new JTextField();
		txtCelular.setBounds(100, 156, 200, 20);
		panel.add(txtCelular);
		txtCelular.setColumns(10);
		
		JLabel lblDireccion = new JLabel("Dirección:");
		lblDireccion.setBounds(15, 184, 80, 14);
		panel.add(lblDireccion);
		
		txtDireccion = new JTextField();
		txtDireccion.setBounds(15, 200, 285, 20);
		panel.add(txtDireccion);
		txtDireccion.setColumns(10);
		
		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBounds(211, 231, 89, 23);
		panel.add(btnRegistrar);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(15, 268, 320, 10);
		panel.add(separator);
		
		JLabel lblBuscarId = new JLabel("Buscar cliente por ID (idUsuario):");
		lblBuscarId.setBounds(15, 282, 200, 14);
		panel.add(lblBuscarId);
		
		txtIdUsuario = new JTextField();
		txtIdUsuario.setBounds(15, 302, 165, 20);
		panel.add(txtIdUsuario);
		txtIdUsuario.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(195, 301, 105, 23);
		panel.add(btnBuscar);
		
		btnModificar = new JButton("Modificar");
		btnModificar.setBounds(15, 340, 130, 23);
		panel.add(btnModificar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(170, 340, 130, 23);
		panel.add(btnEliminar);
		
		JPanel panelDerecho = new JPanel();
		splitPane.setRightComponent(panelDerecho);
		panelDerecho.setLayout(null);
		
		JLabel lblResumen = new JLabel("Información del cliente");
		lblResumen.setHorizontalAlignment(SwingConstants.CENTER);
		lblResumen.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblResumen.setBounds(0, 0, 333, 50);
		panelDerecho.add(lblResumen);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 50, 313, 332);
		panelDerecho.add(scrollPane);
		
		txtInfoCliente = new JTextArea();
		txtInfoCliente.setWrapStyleWord(true);
		txtInfoCliente.setLineWrap(true);
		txtInfoCliente.setEditable(false);
		scrollPane.setViewportView(txtInfoCliente);
		
		btnVolver = new JButton("Volver");
		btnVolver.setBounds(595, 403, 99, 23);
		getContentPane().add(btnVolver);
	}
	
	public String getTxtNombres() {
		return txtNombres.getText();
	}
	
	public String getTxtApellidos() {
		return txtApellidos.getText();
	}
	
	public String getTxtCelular() {
		return txtCelular.getText();
	}
	
	public String getTxtDireccion() {
		return txtDireccion.getText();
	}
	
	public String getTxtIdUsuario() {
		return txtIdUsuario.getText();
	}
	
	public String getTxtEdad() {
		return txtEdad.getText();
	}
	
	public void setTxtNombres(String nombres) {
	    txtNombres.setText(nombres);
	}

	public void setTxtApellidos(String apellidos) {
	    txtApellidos.setText(apellidos);
	}

	public void setTxtEdad(String edad) {
	    txtEdad.setText(edad);
	}

	public void setTxtCelular(String celular) {
	    txtCelular.setText(celular);
	}

	public void setTxtDireccion(String direccion) {
	    txtDireccion.setText(direccion);
	}

	public void setTxtIdUsuario(String id) {
	    txtIdUsuario.setText(id);
	}
	
	public void setTxtInfoCliente(String info) {
		txtInfoCliente.setText(info);
	}
	
	public void addBtnRegistrarListener (ActionListener listener) {
		btnRegistrar.addActionListener(listener);
	}
	
	public void addBtnBuscarListener(ActionListener listener) {
		btnBuscar.addActionListener(listener);
	}
	
	public void addBtnModificarListener(ActionListener listener) {
		btnModificar.addActionListener(listener);
	}
	
	public void addBtnEliminarListener(ActionListener listener) {
		btnEliminar.addActionListener(listener);
	}
	
	public void addBtnVolverListener(ActionListener listener) {
		btnVolver.addActionListener(listener);
	}
	
	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}
	
	public JButton getBtnBuscar() {
		return btnBuscar;
	}
	
	public JButton getBtnModificar() {
		return btnModificar;
	}
	
	public JButton getBtnEliminar() {
		return btnEliminar;
	}
	
	public JButton getBtnVolver() {
		return btnVolver;
	}
	
	public void limpiarCampos() {
	    txtNombres.setText("");
	    txtApellidos.setText("");
	    txtCelular.setText("");
	    txtEdad.setText("");
	    txtDireccion.setText("");
	    txtIdUsuario.setText("");
	    txtInfoCliente.setText("");
	}
}
