package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;

public class VistaRegistro extends JFrame{

	private static final long serialVersionUID = 1L;
	private JButton btnRegistrarMedico;
	private JButton btnRegistrarEmpleado;
	private JButton btnCancelar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaRegistro window = new VistaRegistro();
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
	public VistaRegistro() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setBounds(100, 100, 348, 306);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(null);
		
		btnRegistrarMedico = new JButton("Médico");
		btnRegistrarMedico.setBounds(20, 80, 135, 99);
		getContentPane().add(btnRegistrarMedico);
		
		btnRegistrarEmpleado = new JButton("Empleado");
		btnRegistrarEmpleado.setBounds(176, 80, 135, 99);
		getContentPane().add(btnRegistrarEmpleado);
		
		JLabel lblNewLabel = new JLabel("Registrarse como...");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setLabelFor(this);
		lblNewLabel.setBounds(10, 23, 312, 48);
		getContentPane().add(lblNewLabel);
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(222, 233, 89, 23);
		getContentPane().add(btnCancelar);
	}
	
	public void addBtnRegistrarMedicoListener (ActionListener listener) {
		btnRegistrarMedico.addActionListener(listener);
	}
	
	public void addBtnRegistrarEmpleadoListener(ActionListener listener) {
		btnRegistrarEmpleado.addActionListener(listener);
	}
	
	public void addBtnCancelarListener(ActionListener listener) {
		btnCancelar.addActionListener(listener);
	}
	
	public JButton getBtnRegistrarMedico() {
		return btnRegistrarMedico;
	}
	
	public JButton getBtnRegistrarEmpleado() {
		return btnRegistrarEmpleado;
	}
	
	public JButton getBtnCancelar() {
		return btnCancelar;
	}
}
