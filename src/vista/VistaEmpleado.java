package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingConstants;

public class VistaEmpleado extends JFrame{

	private static final long serialVersionUID = 1L;
	private JTextField txtIDEmpleado;
	private JButton btnGenCita;
	private JButton btnClsSesion;
	private JButton btnEmpEnTurno;
	private JComboBox cmbDiaLibre;
	private JButton btnRegBuscarDueno;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaEmpleado window = new VistaEmpleado();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VistaEmpleado() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		setBounds(100, 100, 369, 279);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Empleado:" /* + falta poner el getter del nombre del empleado*/);
		lblNewLabel.setBounds(10, 197, 72, 14);
		getContentPane().add(lblNewLabel);
		
		btnGenCita = new JButton("Generar Cita");
		btnGenCita.setFont(new Font("Tahoma", Font.PLAIN, 20));

		btnGenCita.setBounds(10, 25, 338, 33);
		getContentPane().add(btnGenCita);
		
		btnClsSesion = new JButton("Cerrar sesión");
		btnClsSesion.setBounds(229, 193, 110, 23);
		getContentPane().add(btnClsSesion);
		
		txtIDEmpleado = new JTextField();
		txtIDEmpleado.setEditable(false);
		txtIDEmpleado.setBounds(74, 194, 135, 20);
		getContentPane().add(txtIDEmpleado);
		txtIDEmpleado.setColumns(10);
		cmbDiaLibre = new JComboBox();
		cmbDiaLibre.setModel(new DefaultComboBoxModel(new String[] {"Día libre", "En turno", "En servicio"}));
		cmbDiaLibre.setBounds(54, 113, 103, 22);
		getContentPane().add(cmbDiaLibre);
		
		JLabel lblNewLabel_1 = new JLabel("Estado:");
		lblNewLabel_1.setBounds(10, 117, 46, 14);
		getContentPane().add(lblNewLabel_1);
		
		btnEmpEnTurno = new JButton("Consultar empleados en turno");
		btnEmpEnTurno.setHorizontalAlignment(SwingConstants.LEFT);
		btnEmpEnTurno.setBounds(10, 146, 188, 23);
		getContentPane().add(btnEmpEnTurno);
		
		btnRegBuscarDueno = new JButton("Registrar/ Buscar dueño");
		btnRegBuscarDueno.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnRegBuscarDueno.setBounds(10, 69, 333, 38);
		getContentPane().add(btnRegBuscarDueno);
	}
	
	public void limpiarCampos() {
		txtIDEmpleado.setText("");
		cmbDiaLibre.setSelectedIndex(0);
	}
	
	public void setTxtIDEmpleado(String id) {
		txtIDEmpleado.setText(id);
	}
	
	public void setCmbDiaLibre(String estado) {
		cmbDiaLibre.setSelectedItem(estado);
	}
	
	public void addBtnGenCitaListener (ActionListener listener) {
		btnGenCita.addActionListener(listener);
	}
	
	public void addBtnClsSesionListener (ActionListener listener) {
		btnClsSesion.addActionListener(listener);
	}
	
	public void addBtnEmpEnTurnoListener (ActionListener listener) {
		btnEmpEnTurno.addActionListener(listener);
	}
	
	public void addBtnRegBuscarDuenoListener (ActionListener listener) {
		btnRegBuscarDueno.addActionListener(listener);
	}
	
	public void addCmbDiaLibreListener (ActionListener listener) {
		cmbDiaLibre.addActionListener(listener);
	}
	
	public JButton getBtnGenCita() {
		return btnGenCita;
	}
	
	public JButton getBtnClsSesion() {
		return btnClsSesion;
	}
	
	public JButton getBtnEmpEnTurno() {
		return btnEmpEnTurno;
	}
	
	public JButton getBtnRegBuscarDueno() {
		return btnRegBuscarDueno;
	}
	
	public String getCmbDiaLibre() {
		return (String) cmbDiaLibre.getSelectedItem();
	}
}
