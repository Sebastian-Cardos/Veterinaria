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

public class VistaRegEmpleado {

	private JFrame frame;
	private JTextField txtNombresMed;
	private JTextField txtApellidosMed;
	private JTextField txtEdadMed;
	private JTextField txtCelularMed;
	private JTextField txtPasswordMed;
	private JTextField txtHorarioMed;
	private JTextField txtDireccionMed;
	private JTextField txtIdUsuarioBuscar;
	private JTextArea textArea;
	private JButton btnModificar;
	private JButton btnGuardarDatos;
	private JButton btnBuscar;
	private JButton btnEliminar;
	private JButton btnCancelar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaRegEmpleado window = new VistaRegEmpleado();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VistaRegEmpleado() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Gestión de Empleados");
		frame.setBounds(100, 100, 740, 520);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setBounds(0, 0, 724, 445);
		splitPane.setResizeWeight(0.52);
		frame.getContentPane().add(splitPane, BorderLayout.CENTER);
		
		JPanel panel = new JPanel();
		splitPane.setLeftComponent(panel);
		panel.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Datos del Empleado");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblTitulo.setBounds(15, 11, 250, 28);
		panel.add(lblTitulo);
		
		JLabel lblNombres = new JLabel("Nombre(s):");
		lblNombres.setBounds(15, 48, 100, 14);
		panel.add(lblNombres);
		
		txtNombresMed = new JTextField();
		txtNombresMed.setBounds(15, 64, 300, 20);
		panel.add(txtNombresMed);
		txtNombresMed.setColumns(10);
		
		JLabel lblApellidos = new JLabel("Apellido(s):");
		lblApellidos.setBounds(15, 92, 100, 14);
		panel.add(lblApellidos);
		
		txtApellidosMed = new JTextField();
		txtApellidosMed.setColumns(10);
		txtApellidosMed.setBounds(15, 108, 300, 20);
		panel.add(txtApellidosMed);
		
		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(15, 136, 46, 14);
		panel.add(lblEdad);
		
		txtEdadMed = new JTextField();
		txtEdadMed.setBounds(15, 152, 65, 20);
		panel.add(txtEdadMed);
		txtEdadMed.setColumns(10);
		
		JLabel lblCelular = new JLabel("Celular:");
		lblCelular.setBounds(100, 136, 80, 14);
		panel.add(lblCelular);
		
		txtCelularMed = new JTextField();
		txtCelularMed.setBounds(100, 152, 215, 20);
		panel.add(txtCelularMed);
		txtCelularMed.setColumns(10);
		
		JLabel lblPassword = new JLabel("Contraseña:");
		lblPassword.setBounds(15, 180, 120, 14);
		panel.add(lblPassword);
		
		txtPasswordMed = new JTextField();
		txtPasswordMed.setBounds(15, 196, 140, 20);
		panel.add(txtPasswordMed);
		txtPasswordMed.setColumns(10);
		
		JLabel lblHorario = new JLabel("Horario:");
		lblHorario.setBounds(170, 180, 100, 14);
		panel.add(lblHorario);
		
		txtHorarioMed = new JTextField();
		txtHorarioMed.setBounds(170, 196, 145, 20);
		panel.add(txtHorarioMed);
		txtHorarioMed.setColumns(10);
		
		JLabel lblDireccion = new JLabel("Dirección:");
		lblDireccion.setBounds(15, 224, 80, 14);
		panel.add(lblDireccion);
		
		txtDireccionMed = new JTextField();
		txtDireccionMed.setBounds(15, 240, 300, 20);
		panel.add(txtDireccionMed);
		txtDireccionMed.setColumns(10);
		
		btnGuardarDatos = new JButton("Registrar");
		btnGuardarDatos.setBounds(226, 271, 89, 23);
		panel.add(btnGuardarDatos);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(15, 305, 330, 10);
		panel.add(separator);
		
		JLabel lblBuscarId = new JLabel("Buscar empleado por ID (idUsuario):");
		lblBuscarId.setBounds(15, 320, 220, 14);
		panel.add(lblBuscarId);
		
		txtIdUsuarioBuscar = new JTextField();
		txtIdUsuarioBuscar.setBounds(15, 340, 175, 20);
		panel.add(txtIdUsuarioBuscar);
		txtIdUsuarioBuscar.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(205, 339, 110, 23);
		panel.add(btnBuscar);
		
		btnModificar = new JButton("Modificar");
		btnModificar.setBounds(15, 380, 140, 23);
		panel.add(btnModificar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(175, 380, 140, 23);
		panel.add(btnEliminar);
		
		JPanel panelDerecho = new JPanel();
		splitPane.setRightComponent(panelDerecho);
		panelDerecho.setLayout(null);
		
		JLabel lblResumen = new JLabel("Información del empleado");
		lblResumen.setHorizontalAlignment(SwingConstants.CENTER);
		lblResumen.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblResumen.setBounds(0, 0, 343, 50);
		panelDerecho.add(lblResumen);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 50, 323, 382);
		panelDerecho.add(scrollPane);
		
		textArea = new JTextArea();
		textArea.setWrapStyleWord(true);
		textArea.setLineWrap(true);
		textArea.setEditable(false);
		scrollPane.setViewportView(textArea);
		
		btnCancelar = new JButton("Regresar");
		btnCancelar.setBounds(615, 453, 99, 23);
		frame.getContentPane().add(btnCancelar);
	}
}