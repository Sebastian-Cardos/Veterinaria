package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.JTextField;
import javax.swing.JButton;

public class VistainiciarSesion extends JFrame{

	private static final long serialVersionUID = 1L;
	private JTextField txtID;
	private JTextField txtPassWord;
	private JButton btnAceptar;
	private JButton btnCancelar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistainiciarSesion window = new VistainiciarSesion();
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
	public VistainiciarSesion() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setBounds(100, 100, 280, 266);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Iniciar sesión");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setBounds(25, 24, 188, 66);
		getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Ingrese su ID:");
		lblNewLabel_1.setBounds(35, 87, 87, 14);
		getContentPane().add(lblNewLabel_1);
		
		txtID = new JTextField();
		txtID.setBounds(35, 101, 139, 20);
		getContentPane().add(txtID);
		txtID.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Constraseña:");
		lblNewLabel_2.setBounds(35, 125, 87, 14);
		getContentPane().add(lblNewLabel_2);
		
		txtPassWord = new JTextField();
		txtPassWord.setBounds(35, 142, 139, 20);
		getContentPane().add(txtPassWord);
		txtPassWord.setColumns(10);
		
		btnAceptar = new JButton("Aceptar");
		btnAceptar.setBounds(68, 193, 89, 23);
		getContentPane().add(btnAceptar);
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(165, 193, 89, 23);
		getContentPane().add(btnCancelar);
	}
	
	public String getTxtID() {
		return txtID.getText();
	}
	
	public String getTxtPassWord() {
		return txtPassWord.getText();
	}
	
	public void addBtnAceptarListener(ActionListener listener) {
		btnAceptar.addActionListener(listener);
	}
	
	public void addBtnCancelarListener(ActionListener listener) {
		btnCancelar.addActionListener(listener);
	}
	
	public JButton getBtnAceptar() {
		return btnAceptar;
	}
	
	public JButton getBtnCancelar() {
		return btnCancelar;
	}
	
	public void limpiarCampos() {
		txtID.setText("");
		txtPassWord.setText("");
	}
}
