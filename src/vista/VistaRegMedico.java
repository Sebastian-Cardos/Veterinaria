package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class VistaRegMedico extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtNombreMed;
	private JTextField txtApellidosMed;
	private JTextField txtNombreUsuarioMed;
	private JTextField txtEdadMed;
	private JTextField txtCelularMed;
	private JTextField txtDireccionMed;
	private JTextField txtEspecialidadMed;
	private JPasswordField txtContrasenaMed;
	private JTextField txtHorarioMed;
	private JCheckBox chkCirujanoMed;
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
					VistaRegMedico window = new VistaRegMedico();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VistaRegMedico() {
		initialize();
	}

	private void initialize() {
		setTitle("Gestión de Médicos");
		setBounds(100, 100, 740, 580);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);

		JSplitPane splitPane = new JSplitPane();
		splitPane.setBounds(0, 0, 724, 505);
		splitPane.setResizeWeight(0.52);
		getContentPane().add(splitPane, BorderLayout.CENTER);

		JPanel panel = new JPanel();
		splitPane.setLeftComponent(panel);
		panel.setLayout(null);

		JLabel lblTitulo = new JLabel("Datos del Médico");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblTitulo.setBounds(15, 11, 250, 28);
		panel.add(lblTitulo);

		JLabel lblNombres = new JLabel("Nombre(s):");
		lblNombres.setBounds(15, 48, 100, 14);
		panel.add(lblNombres);

		txtNombreMed = new JTextField();
		txtNombreMed.setBounds(15, 64, 300, 20);
		panel.add(txtNombreMed);
		txtNombreMed.setColumns(10);

		JLabel lblApellidos = new JLabel("Apellido(s):");
		lblApellidos.setBounds(15, 92, 100, 14);
		panel.add(lblApellidos);

		txtApellidosMed = new JTextField();
		txtApellidosMed.setBounds(15, 108, 300, 20);
		panel.add(txtApellidosMed);
		txtApellidosMed.setColumns(10);

		JLabel lblNombreUsuario = new JLabel("Nombre de usuario:");
		lblNombreUsuario.setBounds(15, 136, 130, 14);
		panel.add(lblNombreUsuario);

		txtNombreUsuarioMed = new JTextField();
		txtNombreUsuarioMed.setBounds(15, 152, 155, 20);
		panel.add(txtNombreUsuarioMed);
		txtNombreUsuarioMed.setColumns(10);

		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(185, 136, 46, 14);
		panel.add(lblEdad);

		txtEdadMed = new JTextField();
		txtEdadMed.setBounds(185, 152, 130, 20);
		panel.add(txtEdadMed);
		txtEdadMed.setColumns(10);

		JLabel lblCelular = new JLabel("Celular:");
		lblCelular.setBounds(15, 180, 130, 14);
		panel.add(lblCelular);

		txtCelularMed = new JTextField();
		txtCelularMed.setBounds(15, 196, 135, 20);
		panel.add(txtCelularMed);
		txtCelularMed.setColumns(10);

		JLabel lblEspecialidad = new JLabel("Especialidad:");
		lblEspecialidad.setBounds(165, 180, 100, 14);
		panel.add(lblEspecialidad);

		txtEspecialidadMed = new JTextField();
		txtEspecialidadMed.setBounds(165, 196, 150, 20);
		panel.add(txtEspecialidadMed);
		txtEspecialidadMed.setColumns(10);

		JLabel lblDireccion = new JLabel("Dirección:");
		lblDireccion.setBounds(15, 224, 80, 14);
		panel.add(lblDireccion);

		txtDireccionMed = new JTextField();
		txtDireccionMed.setBounds(15, 240, 300, 20);
		panel.add(txtDireccionMed);
		txtDireccionMed.setColumns(10);

		JLabel lblContrasena = new JLabel("Contraseña:");
		lblContrasena.setBounds(15, 268, 130, 14);
		panel.add(lblContrasena);

		txtContrasenaMed = new JPasswordField();
		txtContrasenaMed.setBounds(15, 284, 140, 20);
		panel.add(txtContrasenaMed);

		JLabel lblHorario = new JLabel("Horario:");
		lblHorario.setBounds(170, 268, 100, 14);
		panel.add(lblHorario);

		txtHorarioMed = new JTextField();
		txtHorarioMed.setBounds(170, 284, 145, 20);
		panel.add(txtHorarioMed);
		txtHorarioMed.setColumns(10);

		chkCirujanoMed = new JCheckBox("Es cirujano");
		chkCirujanoMed.setBounds(15, 315, 130, 23);
		panel.add(chkCirujanoMed);

		btnGuardarDatos = new JButton("Registrar");
		btnGuardarDatos.setBounds(226, 315, 89, 23);
		panel.add(btnGuardarDatos);

		JSeparator separator = new JSeparator();
		separator.setBounds(15, 350, 330, 10);
		panel.add(separator);

		JLabel lblBuscarId = new JLabel("Buscar médico por ID (idUsuario):");
		lblBuscarId.setBounds(15, 365, 220, 14);
		panel.add(lblBuscarId);

		txtIdMed = new JTextField();
		txtIdMed.setBounds(15, 385, 175, 20);
		panel.add(txtIdMed);
		txtIdMed.setColumns(10);

		btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(205, 384, 110, 23);
		panel.add(btnBuscar);

		btnModificar = new JButton("Modificar");
		btnModificar.setBounds(15, 425, 140, 23);
		panel.add(btnModificar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(175, 425, 140, 23);
		panel.add(btnEliminar);

		JPanel panelDerecho = new JPanel();
		splitPane.setRightComponent(panelDerecho);
		panelDerecho.setLayout(null);

		JLabel lblResumen = new JLabel("Información del médico");
		lblResumen.setHorizontalAlignment(SwingConstants.CENTER);
		lblResumen.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblResumen.setBounds(0, 0, 343, 50);
		panelDerecho.add(lblResumen);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 50, 323, 442);
		panelDerecho.add(scrollPane);

		txtInfoMed = new JTextArea();
		txtInfoMed.setWrapStyleWord(true);
		txtInfoMed.setLineWrap(true);
		txtInfoMed.setEditable(false);
		scrollPane.setViewportView(txtInfoMed);

		btnCancelar = new JButton("Regresar");
		btnCancelar.setBounds(615, 513, 99, 23);
		getContentPane().add(btnCancelar);
	}

	public String getTxtNombreMed() {
		return txtNombreMed.getText();
	}

	public String getTxtApellidosMed() {
		return txtApellidosMed.getText();
	}

	public String getTxtNombreUsuarioMed() {
		return txtNombreUsuarioMed.getText();
	}

	public String getTxtEdadMed() {
		return txtEdadMed.getText();
	}

	public String getTxtCelularMed() {
		return txtCelularMed.getText();
	}

	public String getTxtDireccionMed() {
		return txtDireccionMed.getText();
	}

	public String getTxtEspecialidadMed() {
		return txtEspecialidadMed.getText();
	}

	public String getTxtContrasenaMed() {
		return new String(txtContrasenaMed.getPassword());
	}

	public String getTxtHorarioMed() {
		return txtHorarioMed.getText();
	}

	public boolean isChkCirujanoMed() {
		return chkCirujanoMed.isSelected();
	}

	public String getTxtIdMed() {
		return txtIdMed.getText();
	}

	public String getTxtInfoMed() {
		return txtInfoMed.getText();
	}

	public void setTxtNombreMed(String nombre) {
		txtNombreMed.setText(nombre);
	}

	public void setTxtApellidosMed(String apellidos) {
		txtApellidosMed.setText(apellidos);
	}

	public void setTxtNombreUsuarioMed(String nombreUsuario) {
		txtNombreUsuarioMed.setText(nombreUsuario);
	}

	public void setTxtEdadMed(String edad) {
		txtEdadMed.setText(edad);
	}

	public void setTxtCelularMed(String celular) {
		txtCelularMed.setText(celular);
	}

	public void setTxtDireccionMed(String direccion) {
		txtDireccionMed.setText(direccion);
	}

	public void setTxtEspecialidadMed(String especialidad) {
		txtEspecialidadMed.setText(especialidad);
	}

	public void setTxtContrasenaMed(String contrasena) {
		txtContrasenaMed.setText(contrasena);
	}

	public void setTxtHorarioMed(String horario) {
		txtHorarioMed.setText(horario);
	}

	public void setChkCirujanoMed(boolean cirujano) {
		chkCirujanoMed.setSelected(cirujano);
	}

	public void setTxtIdMed(String id) {
		txtIdMed.setText(id);
	}

	public void setTxtInfoMed(String info) {
		txtInfoMed.setText(info);
	}

	public void limpiarCampos() {
		txtNombreMed.setText("");
		txtApellidosMed.setText("");
		txtNombreUsuarioMed.setText("");
		txtEdadMed.setText("");
		txtCelularMed.setText("");
		txtDireccionMed.setText("");
		txtEspecialidadMed.setText("");
		txtContrasenaMed.setText("");
		txtHorarioMed.setText("");
		chkCirujanoMed.setSelected(false);
		txtIdMed.setText("");
		txtInfoMed.setText("");
	}

	public void addBtnModificarListener(ActionListener listener) {
		btnModificar.addActionListener(listener);
	}

	public void addBtnGuardarDatosListener(ActionListener listener) {
		btnGuardarDatos.addActionListener(listener);
	}

	public void addBtnBuscarListener(ActionListener listener) {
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