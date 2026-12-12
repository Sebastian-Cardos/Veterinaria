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
	private JTextField txtNombreEmp;
	private JTextField txtApellidosEmp;
	private JTextField txtEdadEmp;
	private JTextField txtCelularEmp;
	private JTextField txtPasswordEmp;
	private JTextField txtHorarioEmp;
	private JTextField txtDireccionEmp;
	private JTextField txtIdEmp;
	private JTextArea txtInfoEmp;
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
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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
		
		txtNombreEmp = new JTextField();
		txtNombreEmp.setBounds(15, 64, 300, 20);
		panel.add(txtNombreEmp);
		txtNombreEmp.setColumns(10);
		
		JLabel lblApellidos = new JLabel("Apellido(s):");
		lblApellidos.setBounds(15, 92, 100, 14);
		panel.add(lblApellidos);
		
		txtApellidosEmp = new JTextField();
		txtApellidosEmp.setColumns(10);
		txtApellidosEmp.setBounds(15, 108, 300, 20);
		panel.add(txtApellidosEmp);
		
		JLabel lblEdad = new JLabel("Edad:");
		lblEdad.setBounds(15, 136, 46, 14);
		panel.add(lblEdad);
		
		txtEdadEmp = new JTextField();
		txtEdadEmp.setBounds(15, 152, 65, 20);
		panel.add(txtEdadEmp);
		txtEdadEmp.setColumns(10);
		
		JLabel lblCelular = new JLabel("Celular:");
		lblCelular.setBounds(100, 136, 80, 14);
		panel.add(lblCelular);
		
		txtCelularEmp = new JTextField();
		txtCelularEmp.setBounds(100, 152, 215, 20);
		panel.add(txtCelularEmp);
		txtCelularEmp.setColumns(10);
		
		JLabel lblPassword = new JLabel("Contraseña:");
		lblPassword.setBounds(15, 180, 120, 14);
		panel.add(lblPassword);
		
		txtPasswordEmp = new JTextField();
		txtPasswordEmp.setBounds(15, 196, 140, 20);
		panel.add(txtPasswordEmp);
		txtPasswordEmp.setColumns(10);
		
		JLabel lblHorario = new JLabel("Horario:");
		lblHorario.setBounds(170, 180, 100, 14);
		panel.add(lblHorario);
		
		txtHorarioEmp = new JTextField();
		txtHorarioEmp.setBounds(170, 196, 145, 20);
		panel.add(txtHorarioEmp);
		txtHorarioEmp.setColumns(10);
		
		JLabel lblDireccion = new JLabel("Dirección:");
		lblDireccion.setBounds(15, 224, 80, 14);
		panel.add(lblDireccion);
		
		txtDireccionEmp = new JTextField();
		txtDireccionEmp.setBounds(15, 240, 300, 20);
		panel.add(txtDireccionEmp);
		txtDireccionEmp.setColumns(10);
		
		btnGuardarDatos = new JButton("Registrar");
		btnGuardarDatos.setBounds(226, 271, 89, 23);
		panel.add(btnGuardarDatos);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(15, 305, 330, 10);
		panel.add(separator);
		
		JLabel lblBuscarId = new JLabel("Buscar empleado por ID (idUsuario):");
		lblBuscarId.setBounds(15, 320, 220, 14);
		panel.add(lblBuscarId);
		
		txtIdEmp = new JTextField();
		txtIdEmp.setBounds(15, 340, 175, 20);
		panel.add(txtIdEmp);
		txtIdEmp.setColumns(10);
		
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
		
		txtInfoEmp = new JTextArea();
		txtInfoEmp.setWrapStyleWord(true);
		txtInfoEmp.setLineWrap(true);
		txtInfoEmp.setEditable(false);
		scrollPane.setViewportView(txtInfoEmp);
		
		btnCancelar = new JButton("Regresar");
		btnCancelar.setBounds(615, 453, 99, 23);
		getContentPane().add(btnCancelar);
	}
	
	public String getTxtNombreEmp() {
		return txtNombreEmp.getText();
	}
	
	public String getTxtApellidosEmp() {
		return txtApellidosEmp.getText();
	}
	
	public String getTxtEdadEmp() {
		return txtEdadEmp.getText();
	}
	
	public String getTxtCelularEmp() {
		return txtCelularEmp.getText();
	}
	
	public String getTxtPasswordEmp() {
		return txtPasswordEmp.getText();
	}
	
	public String getTxtHorarioEmp() {
		return txtHorarioEmp.getText();
	}
	
	public String getTxtDireccionEmp() {
		return txtDireccionEmp.getText();
	}
	
	public String getTxtIdEmp() {
		return txtIdEmp.getText();
	}
	
	public void setTxtInfoEmp(String info) {
		txtInfoEmp.setText(info);
	}
	
	public void setTxtNombreEmp(String nombre) {
	    txtNombreEmp.setText(nombre);
	}

	public void setTxtApellidosEmp(String apellidos) {
	    txtApellidosEmp.setText(apellidos);
	}

	public void setTxtEdadEmp(String edad) {
	    txtEdadEmp.setText(edad);
	}

	public void setTxtCelularEmp(String celular) {
	    txtCelularEmp.setText(celular);
	}

	public void setTxtPasswordEmp(String password) {
	    txtPasswordEmp.setText(password);
	}

	public void setTxtHorarioEmp(String horario) {
	    txtHorarioEmp.setText(horario);
	}

	public void setTxtDireccionEmp(String direccion) {
	    txtDireccionEmp.setText(direccion);
	}

	public void setTxtIdEmp(String id) {
	    txtIdEmp.setText(id);
	}
	
	public void limpiarCampos() {
		txtNombreEmp.setText("");
		txtApellidosEmp.setText("");
		txtEdadEmp.setText("");
		txtCelularEmp.setText("");
		txtPasswordEmp.setText("");
		txtHorarioEmp.setText("");
		txtDireccionEmp.setText("");
		txtIdEmp.setText("");
		txtInfoEmp.setText("");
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