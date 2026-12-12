package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class VistaAgendarCita extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txtDia;
	private JTextField txtMes;
	private JTextField txtAnio;
	private JTextField txtIdPaciente;
	private JTextField txtIdMedico;
	private JTextField txtFolio;
	private JPanel panel;
	private JComboBox cmbMotivo;
	private JButton btnGenerar;
	private JButton btnBuscar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JTextArea txtInfoCita;
	private JButton btnRegresar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaAgendarCita window = new VistaAgendarCita();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VistaAgendarCita() {
		initialize();
	}

	private void initialize() {
		setBounds(100, 100, 750, 501);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setBounds(0, 0, 734, 425);
		splitPane.setResizeWeight(0.5);
		getContentPane().add(splitPane, BorderLayout.CENTER);
		
		panel = new JPanel();
		splitPane.setLeftComponent(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Ingrese fecha de la cita:");
		lblNewLabel.setBounds(10, 44, 141, 14);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Día:");
		lblNewLabel_1.setBounds(10, 73, 46, 14);
		panel.add(lblNewLabel_1);
		
		txtDia = new JTextField();
		txtDia.setBounds(32, 70, 46, 20);
		panel.add(txtDia);
		txtDia.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Mes:");
		lblNewLabel_2.setBounds(88, 73, 32, 14);
		panel.add(lblNewLabel_2);
		
		txtMes = new JTextField();
		txtMes.setBounds(115, 70, 58, 20);
		panel.add(txtMes);
		txtMes.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Año:");
		lblNewLabel_3.setBounds(181, 73, 32, 14);
		panel.add(lblNewLabel_3);
		
		txtAnio = new JTextField();
		txtAnio.setBounds(207, 70, 86, 20);
		panel.add(txtAnio);
		txtAnio.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("ID del paciente:");
		lblNewLabel_4.setBounds(10, 121, 110, 14);
		panel.add(lblNewLabel_4);
		
		txtIdPaciente = new JTextField();
		txtIdPaciente.setBounds(10, 136, 141, 20);
		panel.add(txtIdPaciente);
		txtIdPaciente.setColumns(10);
		
		cmbMotivo = new JComboBox();
		cmbMotivo.setModel(new DefaultComboBoxModel(new String[] {"Seleccione", "Consulta", "Cirugía", "Baño"}));
		cmbMotivo.setBounds(10, 198, 94, 22);
		panel.add(cmbMotivo);
		
		JLabel lblNewLabel_5 = new JLabel("Motivo de la consulta:");
		lblNewLabel_5.setBounds(10, 167, 141, 14);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Médico que le atenderá (ID):");
		lblNewLabel_6.setBounds(10, 231, 141, 14);
		panel.add(lblNewLabel_6);
		
		txtIdMedico = new JTextField();
		txtIdMedico.setBounds(10, 245, 163, 20);
		panel.add(txtIdMedico);
		txtIdMedico.setColumns(10);
		
		btnGenerar = new JButton("Generar");
		btnGenerar.setBounds(229, 244, 89, 23);
		panel.add(btnGenerar);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 295, 307, 14);
		panel.add(separator);
		
		JLabel lblNewLabel_8 = new JLabel("Buscar cita por folio:");
		lblNewLabel_8.setBounds(10, 315, 127, 14);
		panel.add(lblNewLabel_8);
		
		txtFolio = new JTextField();
		txtFolio.setBounds(10, 336, 152, 20);
		panel.add(txtFolio);
		txtFolio.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(174, 335, 89, 23);
		panel.add(btnBuscar);
		
		btnModificar = new JButton("Modificar");
		btnModificar.setBounds(10, 375, 110, 23);
		panel.add(btnModificar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(135, 375, 110, 23);
		panel.add(btnEliminar);
		
		JPanel panel_1 = new JPanel();
		splitPane.setRightComponent(panel_1);
		panel_1.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 55, 354, 357);
		panel_1.add(scrollPane);
		
		txtInfoCita = new JTextArea();
		txtInfoCita.setWrapStyleWord(true);
		txtInfoCita.setLineWrap(true);
		txtInfoCita.setEditable(false);
		scrollPane.setViewportView(txtInfoCita);
		
		JLabel lblNewLabel_7 = new JLabel("Datos de la cita");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_7.setBounds(0, 0, 354, 55);
		panel_1.add(lblNewLabel_7);
		
		btnRegresar = new JButton("Regresar");
		btnRegresar.setBounds(623, 436, 89, 23);
		getContentPane().add(btnRegresar);
	}
	
	public void limpiarCampos() {
		txtDia.setText("");
		txtMes.setText("");
		txtAnio.setText("");
		txtIdPaciente.setText("");
		txtIdMedico.setText("");
		txtFolio.setText("");
		txtInfoCita.setText("");
		cmbMotivo.setSelectedIndex(0);
	}
	
	public String getTxtDia() {
		return txtDia.getText();
	}
	
	public String getTxtMes() {
		return txtMes.getText();
	}
	
	public String getTxtAnio() {
		return txtAnio.getText();
	}
	
	public String getTxtIdPaciente() {
		return txtIdPaciente.getText();
	}
	
	public String getTxtIdMedico() {
		return txtIdMedico.getText();	
	}
	
	public String getTxtFolio() {
		return txtFolio.getText();
	}
	
	public String getCmbMotivo(){
		return (String) cmbMotivo.getSelectedItem();
	}
	
	public void setTxtInfoCita(String infoCita) {
		txtInfoCita.setText(infoCita);
	}
	
	public void setCmbMotivo(String motivo) {
		cmbMotivo.setSelectedItem(motivo);
	}
	
	public void addBtnGenerarListener(ActionListener listener) {
		btnGenerar.addActionListener(listener);
	}
	
	public void addBtnModificarListener(ActionListener listener) {
		btnModificar.addActionListener(listener);
	}
	
	public void addBtnEliminarListener(ActionListener listener) {
		btnEliminar.addActionListener(listener);
	}
	
	public void addBtnBuscarListener(ActionListener listener) {
		btnBuscar.addActionListener(listener);
	}
	
	public void addBtnRegresarListener(ActionListener listener) {
		btnRegresar.addActionListener(listener);
	}
	
	public JButton getBtnregresar() {
		return btnRegresar;
	}
	
	public JButton getBtnBuscar() {
		return btnBuscar;
	}
	
	public JButton getBtnGenerar() {
		return btnGenerar;
	}
	
	public JButton getBtnModificar() {
		return btnModificar;
	}
	
	public JButton getBtnEliminar() {
		return btnEliminar;
	}
	
	public void setTxtDia(String dia) {
	    txtDia.setText(dia);
	}

	public void setTxtMes(String mes) {
	    txtMes.setText(mes);
	}

	public void setTxtAnio(String anio) {
	    txtAnio.setText(anio);
	}

	public void setTxtIdPaciente(String idPaciente) {
	    txtIdPaciente.setText(idPaciente);
	}

	public void setTxtIdMedico(String idMedico) {
	    txtIdMedico.setText(idMedico);
	}

	public void setTxtFolio(String folio) {
	    txtFolio.setText(folio);
	}
}