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

public class VistaRegEmpleado extends JFrame{

	private static final long serialVersionUID = 1L;
	private JTextField txtNombresMed;
	private JTextField txtApellidosMed;
	private JTextField txtEdadMed;
	private JTextField txtCelularMed;
	private JTextField txtPasswordMed;
	private JTextField txtHorarioMed;
	private JTextField txtDireccionMed;
	private JTextField txtIdMed;
	private JTextArea txtInfoMed;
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
					window.setVisible(true);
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
		
		setTitle("Gestión de Empleados");
		setBounds(100, 100, 740, 520);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setBounds(0, 0, 724, 445);
		splitPane.setResizeWeight(0.52);
		getContentPane().add(splitPane, BorderLayout.CENTER);
		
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
		
		txtIdMed = new JTextField();
		txtIdMed.setBounds(15, 340, 175, 20);
		panel.add(txtIdMed);
		txtIdMed.setColumns(10);
		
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
		
		txtInfoMed = new JTextArea();
		txtInfoMed.setWrapStyleWord(true);
		txtInfoMed.setLineWrap(true);
		txtInfoMed.setEditable(false);
		scrollPane.setViewportView(txtInfoMed);
		
		btnCancelar = new JButton("Regresar");
		btnCancelar.setBounds(615, 453, 99, 23);
		getContentPane().add(btnCancelar);
	}
	
	public String getTxtNombresMed() {
		return txtNombresMed.getText();
	}
	
	public String getTxtapellidosMed() {
		return txtApellidosMed.getText();
	}
	
	public String getTxtEdadMed() {
		return txtEdadMed.getText();
	}
	
	public String getTxtCelularMed() {
		return txtCelularMed.getText();
	}
	
	public String getTxtPassWordMed() {
		return txtPasswordMed.getText();
	}
	
	public String getTxtHorarioMed() {
		return txtHorarioMed.getText();
	}
	
	public String getTxtDireccionMed() {
		return txtDireccionMed.getText();
	}
	
	public String getTxtIdMed() {
		return txtIdMed.getText();
	}
	
	public void setTxtInfoMed(String info) {
		txtInfoMed.setText(info);
	}
	
	public void addBtnModificarListener(ActionListener listener) {
		btnModificar.addActionListener(listener);
	}
	
	public void addBtnGuardarDatosListener(ActionListener listener) {
		btnGuardarDatos.addActionListener(listener);
	}
	
	public void addBtnbuscarListener(ActionListener listener) {
		btnBuscar.addActionListener(listener);
	}
	
	public void addBtnEliminarListener(ActionListener listener) {
		btnEliminar.addActionListener(listener);
	}
	
	public void addBtnCancelarListener(ActionListener listener) {
		btnCancelar.addActionListener(listener);
	}
	
	public JButton getBtnModificar() {
		return btnModificar;
	}
	
	public JButton getBtnGuardarDatos() {
		return btnGuardarDatos;
	}
	
	public JButton getBtnBuscar() {
		return btnBuscar;
	}
	
	public JButton getBtnEliminar() {
		return btnEliminar;
	}
	
	public JButton getBtnCancelar() {
		return btnCancelar;
	}
}