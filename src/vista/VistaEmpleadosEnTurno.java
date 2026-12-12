package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import javax.swing.JTextArea;

public class VistaEmpleadosEnTurno extends JFrame{

	private static final long serialVersionUID = 1L;
	private JTextArea txtTurnos;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaEmpleadosEnTurno window = new VistaEmpleadosEnTurno();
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
	public VistaEmpleadosEnTurno() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
	
		setBounds(100, 100, 303, 376);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JScrollPane scrollPane = new JScrollPane();
		getContentPane().add(scrollPane, BorderLayout.CENTER);
		
		txtTurnos = new JTextArea();
		txtTurnos.setText("Andre - En turno" + "\n"
				+ "Kevin - Día libre" + "\n"
				+ "Julián - En servicio" + "\n"
				+ "Sebastián - En servicio");
		txtTurnos.setWrapStyleWord(true);
		txtTurnos.setLineWrap(true);
		txtTurnos.setEditable(false);
		scrollPane.setViewportView(txtTurnos);
	}
	
	public void setTxtTurnos(String turnos) {
		txtTurnos.setText(turnos);
	}
	
	public void limpiarCampos() {
		txtTurnos.setText("");
	}
}
