package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;


public class VistaMedico extends JFrame{
	
	private static final long serialVersionUID = 1L;
	private JButton btnSrchCita;
	private JButton btnClsSesion;
	private JButton btnConsExp;
	private JButton btnNewPet;
	private JLabel lblBienvenida;
	private JLabel lblNombreMed;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaMedico window = new VistaMedico();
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
	public VistaMedico() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setBounds(100, 100, 259, 297);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		btnSrchCita = new JButton("Buscar citas");
		btnSrchCita.setBounds(28, 73, 177, 23);
		getContentPane().add(btnSrchCita);
		
		btnClsSesion = new JButton("Cerrar sesión");
		btnClsSesion.setBounds(95, 233, 110, 17);
		getContentPane().add(btnClsSesion);
		
		btnConsExp = new JButton("Consultar expediente");
		btnConsExp.setBounds(28, 111, 177, 23);
		getContentPane().add(btnConsExp);
		
		lblBienvenida = new JLabel("Bienvenido de vuelta,");
		lblBienvenida.setBounds(28, 25, 141, 23);
		getContentPane().add(lblBienvenida);
		
		lblNombreMed = new JLabel("Jhon Méndez");
		lblNombreMed.setBounds(28, 44, 141, 14);
		getContentPane().add(lblNombreMed);
		
		btnNewPet = new JButton("Registrar un nuevo paciente");
		btnNewPet.setBounds(28, 145, 177, 23);
		getContentPane().add(btnNewPet);
	}
	
	public void addBtnSrchCitaListener (ActionListener listener) {
		btnSrchCita.addActionListener(listener);
	}
	
	public void addBtnClsSesionListener(ActionListener listener) {
		btnClsSesion.addActionListener(listener);
	}
	
	public void addBtnConsExpListener(ActionListener listener) {
		btnConsExp.addActionListener(listener);
	}
	
	public void addBtnNewPet(ActionListener listener) {
		btnNewPet.addActionListener(listener);
	}
	
	public JButton getBtnSrchCita() {
		return btnSrchCita;
	}
	
	public JButton getBtnClsSesion() {
		return btnClsSesion;
	}
	
	public JButton getBtnConsExp() {
		return btnConsExp;
	}
	
	public JButton getBtnNewPet() {
		return btnNewPet;
	}
	
	public void setText(String nombre) {
		lblNombreMed.setText(nombre);
	}
}
