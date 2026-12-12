package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;

public class VistaMain extends JFrame{

	private static final long serialVersionUID = 1L;
	private JButton btnInicioSesion;
	private JButton btnRegistrarse;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaMain window = new VistaMain();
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
	public VistaMain() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
	
		setTitle("Inicio");
		setBounds(100, 100, 420, 368);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(null);
		
		btnInicioSesion = new JButton("Iniciar Sesión");
		btnInicioSesion.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnInicioSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnInicioSesion.setBounds(10, 80, 164, 176);
		getContentPane().add(btnInicioSesion);
		
		btnRegistrarse = new JButton("Registrarse");
		btnRegistrarse.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnRegistrarse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnRegistrarse.setBounds(224, 80, 164, 176);
		getContentPane().add(btnRegistrarse);
		
		JLabel lblNewLabel = new JLabel("Bienvenido");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setBounds(124, 36, 151, 32);
		getContentPane().add(lblNewLabel);
	}
	
	public void addBtnInicioSesionListener(ActionListener listener) {
		btnInicioSesion.addActionListener(listener);
	}
	
	public void addBtnRegistrarseListener (ActionListener listener) {
		btnRegistrarse.addActionListener(listener);
	}
	
	public JButton getBtnInicioSesion() {
		return btnInicioSesion;
	}
	
	public JButton getBtnRegistrarse() {
		return btnRegistrarse;
	}
}
