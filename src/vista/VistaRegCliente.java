package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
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

public class VistaRegCliente {

	private JFrame frame;
	private JTextField txtNombres;
	private JTextField txtApellidos;
	private JTextField txtEdad;
	private JTextField txtCelular;
	private JTextField txtDireccion;
	private JTextField txtIdUsuarioBuscar;
	private JTextArea textArea;
	private JButton btnAceptar;
	private JButton btnBuscar;
	private JButton btnModificar;
	private JButton btnEliminar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaRegCliente window = new VistaRegCliente();
					window.frame.setVisible(true);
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
		frame = new JFrame();
		frame.setTitle("Gestión de Clientes");
		frame.setBounds(100, 100, 720, 470);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setBounds(0, 0, 704, 395);
		splitPane.setResizeWeight(0.52);
		frame.getContentPane().add(splitPane, BorderLayout.CENTER);
		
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
		
		btnAceptar = new JButton("Registrar");
		btnAceptar.setBounds(211, 231, 89, 23);
		panel.add(btnAceptar);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(15, 268, 320, 10);
		panel.add(separator);
		
		JLabel lblBuscarId = new JLabel("Buscar cliente por ID (idUsuario):");
		lblBuscarId.setBounds(15, 282, 200, 14);
		panel.add(lblBuscarId);
		
		txtIdUsuarioBuscar = new JTextField();
		txtIdUsuarioBuscar.setBounds(15, 302, 165, 20);
		panel.add(txtIdUsuarioBuscar);
		txtIdUsuarioBuscar.setColumns(10);
		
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
		
		textArea = new JTextArea();
		textArea.setWrapStyleWord(true);
		textArea.setLineWrap(true);
		textArea.setEditable(false);
		scrollPane.setViewportView(textArea);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.setBounds(595, 403, 99, 23);
		frame.getContentPane().add(btnVolver);
	}
}