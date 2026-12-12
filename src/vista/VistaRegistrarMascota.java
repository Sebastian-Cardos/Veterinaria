package vista;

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
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class VistaRegistrarMascota extends JFrame{


	private static final long serialVersionUID = 1L;
	//VistaPerro
	private JTextField txtBuscarIdPerro;
	private JTextField txtNombrePerro;
	private JTextField txtRazaPerro;
	private JTextField txtEdadPerro;
	private JTextField txtPesoPerro;
	private JTextField txtTempPerro;
	private JTextField txtIdDuenoPerro;
	private JComboBox<String> cmbSexoPerro;
	private JComboBox<String> cmbEsterilizadoPerro;
	private JTextField txtAgresividadPerro;
	private JComboBox<String> cmbAntirrabicaPerro;
	private JTextArea txtObsPerro;
	private JTextArea txtExpedientePerro;
	private JTextField txtBuscarIdGato;
	private JTextField txtNombreGato;
	private JTextField txtRazaGato;
	private JTextField txtEdadGato;
	private JTextField txtPesoGato;
	private JTextField txtTempGato;
	private JTextField txtIdDuenoGato;
	private JComboBox<String> cmbSexoGato;
	private JComboBox<String> cmbEsterilizadoGato;
	private JComboBox<String> cmbCallejeroGato;
	private JComboBox<String> cmbTripleFelinaGato;
	private JTextField txtDosisTripleGato;
	private JComboBox<String> cmbLeucemiaGato;
	private JTextArea txtObsGato;
	private JTextArea txtExpedienteGato;
	private JTextField txtBuscarIdAve;
	private JTextField txtNombreAve;
	private JTextField txtRazaAve;
	private JTextField txtEdadAve;
	private JTextField txtPesoAve;
	private JTextField txtTempAve;
	private JTextField txtIdDuenoAve;
	private JComboBox<String> cmbSexoAve;
	private JComboBox<String> cmbEsterilizadoAve;
	private JTextField txtEnvergaduraAve;
	private JComboBox<String> cmbPlumajeAve;
	private JTextArea txtObsAve;
	private JTextArea txtExpedienteAve;
	private JButton btnEliminarPerro;
	private JButton btnModificarPerro;
	private JButton btnBuscarPerro;
	private JButton btnGenerarPerro;
	private JButton btnModificarGato;
	private JButton btnBuscarGato;
	private JButton btnEliminarGato;
	private JButton btnGenerarGato;
	private JButton btnRegresar;
	private JButton btnBuscarAve;
	private JButton btnEliminarAve;
	private JButton btnModificarAve;
	private JButton btnGenerarAve;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VistaRegistrarMascota window = new VistaRegistrarMascota();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public VistaRegistrarMascota() {
		initialize();
	}

	private void initialize() {
		
		setTitle("Registro de Pacientes");
		setBounds(100, 100, 820, 680);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);

		JLabel lblTituloPrincipal = new JLabel("Registro de pacientes");
		lblTituloPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
		lblTituloPrincipal.setFont(new Font("Tahoma", Font.PLAIN, 28));
		lblTituloPrincipal.setBounds(10, 10, 784, 40);
		getContentPane().add(lblTituloPrincipal);

		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(15, 55, 774, 545);
		getContentPane().add(tabbedPane);

		JSplitPane splitPerro = new JSplitPane();
		splitPerro.setResizeWeight(0.52);
		tabbedPane.addTab("Perro", null, splitPerro, null);

		JPanel panelIzqPerro = new JPanel();
		splitPerro.setLeftComponent(panelIzqPerro);
		panelIzqPerro.setLayout(null);

		JLabel lblBuscarPerro = new JLabel("Buscar por ID:");
		lblBuscarPerro.setBounds(15, 14, 90, 14);
		panelIzqPerro.add(lblBuscarPerro);

		txtBuscarIdPerro = new JTextField();
		txtBuscarIdPerro.setBounds(105, 11, 155, 20);
		panelIzqPerro.add(txtBuscarIdPerro);
		txtBuscarIdPerro.setColumns(10);

		btnBuscarPerro = new JButton("Buscar");
		btnBuscarPerro.setBounds(270, 10, 89, 23);
		panelIzqPerro.add(btnBuscarPerro);

		btnModificarPerro = new JButton("Modificar");
		btnModificarPerro.setBounds(105, 38, 120, 23);
		panelIzqPerro.add(btnModificarPerro);

		btnEliminarPerro = new JButton("Eliminar");
		btnEliminarPerro.setBounds(239, 38, 120, 23);
		panelIzqPerro.add(btnEliminarPerro);

		JSeparator sepPerro = new JSeparator();
		sepPerro.setBounds(15, 70, 355, 8);
		panelIzqPerro.add(sepPerro);

		JLabel lblSubPerro = new JLabel("Registrar perro:");
		lblSubPerro.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblSubPerro.setBounds(15, 80, 150, 22);
		panelIzqPerro.add(lblSubPerro);

		JLabel lblNomP = new JLabel("Nombre:");
		lblNomP.setBounds(15, 112, 60, 14);
		panelIzqPerro.add(lblNomP);

		txtNombrePerro = new JTextField();
		txtNombrePerro.setBounds(75, 109, 130, 20);
		panelIzqPerro.add(txtNombrePerro);

		JLabel lblRazaP = new JLabel("Raza:");
		lblRazaP.setBounds(215, 112, 40, 14);
		panelIzqPerro.add(lblRazaP);

		txtRazaPerro = new JTextField();
		txtRazaPerro.setBounds(255, 109, 115, 20);
		panelIzqPerro.add(txtRazaPerro);

		JLabel lblEdadP = new JLabel("Edad:");
		lblEdadP.setBounds(15, 142, 45, 14);
		panelIzqPerro.add(lblEdadP);

		txtEdadPerro = new JTextField();
		txtEdadPerro.setBounds(55, 139, 55, 20);
		panelIzqPerro.add(txtEdadPerro);

		JLabel lblPesoP = new JLabel("Peso (kg):");
		lblPesoP.setBounds(120, 142, 65, 14);
		panelIzqPerro.add(lblPesoP);

		txtPesoPerro = new JTextField();
		txtPesoPerro.setBounds(185, 139, 55, 20);
		panelIzqPerro.add(txtPesoPerro);

		JLabel lblTempP = new JLabel("Temp:");
		lblTempP.setBounds(250, 142, 45, 14);
		panelIzqPerro.add(lblTempP);

		txtTempPerro = new JTextField();
		txtTempPerro.setBounds(295, 139, 75, 20);
		panelIzqPerro.add(txtTempPerro);

		JLabel lblDuenoP = new JLabel("ID Dueño:");
		lblDuenoP.setBounds(15, 172, 65, 14);
		panelIzqPerro.add(lblDuenoP);

		txtIdDuenoPerro = new JTextField();
		txtIdDuenoPerro.setBounds(80, 169, 95, 20);
		panelIzqPerro.add(txtIdDuenoPerro);

		JLabel lblSexoP = new JLabel("Sexo:");
		lblSexoP.setBounds(190, 172, 45, 14);
		panelIzqPerro.add(lblSexoP);

		cmbSexoPerro = new JComboBox<String>();
		cmbSexoPerro.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Macho", "Hembra"}));
		cmbSexoPerro.setBounds(235, 168, 135, 22);
		panelIzqPerro.add(cmbSexoPerro);

		JLabel lblEstP = new JLabel("¿Está esterilizado?");
		lblEstP.setBounds(15, 204, 120, 14);
		panelIzqPerro.add(lblEstP);

		cmbEsterilizadoPerro = new JComboBox<String>();
		cmbEsterilizadoPerro.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Sí", "No"}));
		cmbEsterilizadoPerro.setBounds(140, 200, 110, 22);
		panelIzqPerro.add(cmbEsterilizadoPerro);

		JLabel lblAgresP = new JLabel("Nivel de agresividad:");
		lblAgresP.setBounds(15, 236, 130, 14);
		panelIzqPerro.add(lblAgresP);

		txtAgresividadPerro = new JTextField();
		txtAgresividadPerro.setBounds(145, 233, 225, 20);
		panelIzqPerro.add(txtAgresividadPerro);

		JLabel lblAntiP = new JLabel("¿Vacuna antirrábica al día?");
		lblAntiP.setBounds(15, 268, 165, 14);
		panelIzqPerro.add(lblAntiP);

		cmbAntirrabicaPerro = new JComboBox<String>();
		cmbAntirrabicaPerro.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Sí", "No"}));
		cmbAntirrabicaPerro.setBounds(185, 264, 115, 22);
		panelIzqPerro.add(cmbAntirrabicaPerro);

		JLabel lblObsP = new JLabel("Observaciones:");
		lblObsP.setBounds(15, 298, 110, 14);
		panelIzqPerro.add(lblObsP);

		JScrollPane scrollObsPerro = new JScrollPane();
		scrollObsPerro.setBounds(15, 318, 355, 140);
		panelIzqPerro.add(scrollObsPerro);

		txtObsPerro = new JTextArea();
		txtObsPerro.setLineWrap(true);
		txtObsPerro.setWrapStyleWord(true);
		scrollObsPerro.setViewportView(txtObsPerro);

		btnGenerarPerro = new JButton("Generar Expediente");
		btnGenerarPerro.setBounds(215, 470, 155, 25);
		panelIzqPerro.add(btnGenerarPerro);

		JPanel panelDerPerro = new JPanel();
		splitPerro.setRightComponent(panelDerPerro);
		panelDerPerro.setLayout(null);

		JLabel lblExpPerro = new JLabel("Expediente:");
		lblExpPerro.setHorizontalAlignment(SwingConstants.CENTER);
		lblExpPerro.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblExpPerro.setBounds(0, 0, 365, 50);
		panelDerPerro.add(lblExpPerro);

		JScrollPane scrollExpPerro = new JScrollPane();
		scrollExpPerro.setBounds(5, 50, 355, 455);
		panelDerPerro.add(scrollExpPerro);

		txtExpedientePerro = new JTextArea();
		txtExpedientePerro.setEditable(false);
		txtExpedientePerro.setLineWrap(true);
		txtExpedientePerro.setWrapStyleWord(true);
		scrollExpPerro.setViewportView(txtExpedientePerro);

		JSplitPane splitGato = new JSplitPane();
		splitGato.setResizeWeight(0.52);
		tabbedPane.addTab("Gato", null, splitGato, null);

		JPanel panelIzqGato = new JPanel();
		splitGato.setLeftComponent(panelIzqGato);
		panelIzqGato.setLayout(null);

		JLabel lblBuscarGato = new JLabel("Buscar por ID:");
		lblBuscarGato.setBounds(15, 14, 90, 14);
		panelIzqGato.add(lblBuscarGato);

		txtBuscarIdGato = new JTextField();
		txtBuscarIdGato.setBounds(105, 11, 155, 20);
		panelIzqGato.add(txtBuscarIdGato);

		btnBuscarGato = new JButton("Buscar");
		btnBuscarGato.setBounds(270, 10, 89, 23);
		panelIzqGato.add(btnBuscarGato);

		btnModificarGato = new JButton("Modificar");
		btnModificarGato.setBounds(105, 38, 120, 23);
		panelIzqGato.add(btnModificarGato);

		btnEliminarGato = new JButton("Eliminar");
		btnEliminarGato.setBounds(239, 38, 120, 23);
		panelIzqGato.add(btnEliminarGato);

		JSeparator sepGato = new JSeparator();
		sepGato.setBounds(15, 70, 355, 8);
		panelIzqGato.add(sepGato);

		JLabel lblSubGato = new JLabel("Registrar gato:");
		lblSubGato.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblSubGato.setBounds(15, 80, 150, 22);
		panelIzqGato.add(lblSubGato);

		JLabel lblNomG = new JLabel("Nombre:");
		lblNomG.setBounds(15, 112, 60, 14);
		panelIzqGato.add(lblNomG);

		txtNombreGato = new JTextField();
		txtNombreGato.setBounds(75, 109, 130, 20);
		panelIzqGato.add(txtNombreGato);

		JLabel lblRazaG = new JLabel("Raza:");
		lblRazaG.setBounds(215, 112, 40, 14);
		panelIzqGato.add(lblRazaG);

		txtRazaGato = new JTextField();
		txtRazaGato.setBounds(255, 109, 115, 20);
		panelIzqGato.add(txtRazaGato);

		JLabel lblEdadG = new JLabel("Edad:");
		lblEdadG.setBounds(15, 142, 45, 14);
		panelIzqGato.add(lblEdadG);

		txtEdadGato = new JTextField();
		txtEdadGato.setBounds(55, 139, 55, 20);
		panelIzqGato.add(txtEdadGato);

		JLabel lblPesoG = new JLabel("Peso (kg):");
		lblPesoG.setBounds(120, 142, 65, 14);
		panelIzqGato.add(lblPesoG);

		txtPesoGato = new JTextField();
		txtPesoGato.setBounds(185, 139, 55, 20);
		panelIzqGato.add(txtPesoGato);

		JLabel lblTempG = new JLabel("Temp:");
		lblTempG.setBounds(250, 142, 45, 14);
		panelIzqGato.add(lblTempG);

		txtTempGato = new JTextField();
		txtTempGato.setBounds(295, 139, 75, 20);
		panelIzqGato.add(txtTempGato);

		JLabel lblDuenoG = new JLabel("ID Dueño:");
		lblDuenoG.setBounds(15, 172, 65, 14);
		panelIzqGato.add(lblDuenoG);

		txtIdDuenoGato = new JTextField();
		txtIdDuenoGato.setBounds(80, 169, 95, 20);
		panelIzqGato.add(txtIdDuenoGato);

		JLabel lblSexoG = new JLabel("Sexo:");
		lblSexoG.setBounds(190, 172, 45, 14);
		panelIzqGato.add(lblSexoG);

		cmbSexoGato = new JComboBox<String>();
		cmbSexoGato.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Macho", "Hembra"}));
		cmbSexoGato.setBounds(235, 168, 135, 22);
		panelIzqGato.add(cmbSexoGato);

		JLabel lblEstG = new JLabel("¿Esterilizado?:");
		lblEstG.setBounds(15, 204, 90, 14);
		panelIzqGato.add(lblEstG);

		cmbEsterilizadoGato = new JComboBox<String>();
		cmbEsterilizadoGato.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Sí", "No"}));
		cmbEsterilizadoGato.setBounds(105, 200, 90, 22);
		panelIzqGato.add(cmbEsterilizadoGato);

		JLabel lblCallG = new JLabel("¿Callejero?:");
		lblCallG.setBounds(205, 204, 70, 14);
		panelIzqGato.add(lblCallG);

		cmbCallejeroGato = new JComboBox<String>();
		cmbCallejeroGato.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Sí", "No"}));
		cmbCallejeroGato.setBounds(275, 200, 95, 22);
		panelIzqGato.add(cmbCallejeroGato);

		JLabel lblTripleG = new JLabel("¿Triple felina?:");
		lblTripleG.setBounds(15, 236, 90, 14);
		panelIzqGato.add(lblTripleG);

		cmbTripleFelinaGato = new JComboBox<String>();
		cmbTripleFelinaGato.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Sí", "No"}));
		cmbTripleFelinaGato.setBounds(105, 232, 90, 22);
		panelIzqGato.add(cmbTripleFelinaGato);

		JLabel lblDosisG = new JLabel("Dosis actuales:");
		lblDosisG.setBounds(205, 236, 95, 14);
		panelIzqGato.add(lblDosisG);

		txtDosisTripleGato = new JTextField();
		txtDosisTripleGato.setBounds(300, 233, 70, 20);
		panelIzqGato.add(txtDosisTripleGato);

		JLabel lblLeucG = new JLabel("¿Test leucemia felina?:");
		lblLeucG.setBounds(15, 268, 145, 14);
		panelIzqGato.add(lblLeucG);

		cmbLeucemiaGato = new JComboBox<String>();
		cmbLeucemiaGato.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Positivo", "Negativo"}));
		cmbLeucemiaGato.setBounds(165, 264, 115, 22);
		panelIzqGato.add(cmbLeucemiaGato);

		JLabel lblObsG = new JLabel("Observaciones:");
		lblObsG.setBounds(15, 298, 110, 14);
		panelIzqGato.add(lblObsG);

		JScrollPane scrollObsGato = new JScrollPane();
		scrollObsGato.setBounds(15, 318, 355, 140);
		panelIzqGato.add(scrollObsGato);

		txtObsGato = new JTextArea();
		txtObsGato.setLineWrap(true);
		txtObsGato.setWrapStyleWord(true);
		scrollObsGato.setViewportView(txtObsGato);

		btnGenerarGato = new JButton("Generar Expediente");
		btnGenerarGato.setBounds(215, 470, 155, 25);
		panelIzqGato.add(btnGenerarGato);

		JPanel panelDerGato = new JPanel();
		splitGato.setRightComponent(panelDerGato);
		panelDerGato.setLayout(null);

		JLabel lblExpGato = new JLabel("Expediente:");
		lblExpGato.setHorizontalAlignment(SwingConstants.CENTER);
		lblExpGato.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblExpGato.setBounds(0, 0, 365, 50);
		panelDerGato.add(lblExpGato);

		JScrollPane scrollExpGato = new JScrollPane();
		scrollExpGato.setBounds(5, 50, 355, 455);
		panelDerGato.add(scrollExpGato);

		txtExpedienteGato = new JTextArea();
		txtExpedienteGato.setEditable(false);
		txtExpedienteGato.setLineWrap(true);
		txtExpedienteGato.setWrapStyleWord(true);
		scrollExpGato.setViewportView(txtExpedienteGato);

		JSplitPane splitAve = new JSplitPane();
		splitAve.setResizeWeight(0.52);
		tabbedPane.addTab("Ave", null, splitAve, null);

		JPanel panelIzqAve = new JPanel();
		splitAve.setLeftComponent(panelIzqAve);
		panelIzqAve.setLayout(null);

		JLabel lblBuscarAve = new JLabel("Buscar por ID:");
		lblBuscarAve.setBounds(15, 14, 90, 14);
		panelIzqAve.add(lblBuscarAve);

		txtBuscarIdAve = new JTextField();
		txtBuscarIdAve.setBounds(105, 11, 155, 20);
		panelIzqAve.add(txtBuscarIdAve);

		btnBuscarAve = new JButton("Buscar");
		btnBuscarAve.setBounds(270, 10, 89, 23);
		panelIzqAve.add(btnBuscarAve);

		btnModificarAve = new JButton("Modificar");
		btnModificarAve.setBounds(105, 38, 120, 23);
		panelIzqAve.add(btnModificarAve);

		btnEliminarAve = new JButton("Eliminar");
		btnEliminarAve.setBounds(239, 38, 120, 23);
		panelIzqAve.add(btnEliminarAve);

		JSeparator sepAve = new JSeparator();
		sepAve.setBounds(15, 70, 355, 8);
		panelIzqAve.add(sepAve);

		JLabel lblSubAve = new JLabel("Registrar ave:");
		lblSubAve.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblSubAve.setBounds(15, 80, 150, 22);
		panelIzqAve.add(lblSubAve);

		JLabel lblNomA = new JLabel("Nombre:");
		lblNomA.setBounds(15, 112, 60, 14);
		panelIzqAve.add(lblNomA);

		txtNombreAve = new JTextField();
		txtNombreAve.setBounds(75, 109, 130, 20);
		panelIzqAve.add(txtNombreAve);

		JLabel lblRazaA = new JLabel("Raza/Especie:");
		lblRazaA.setBounds(215, 112, 85, 14);
		panelIzqAve.add(lblRazaA);

		txtRazaAve = new JTextField();
		txtRazaAve.setBounds(295, 109, 75, 20);
		panelIzqAve.add(txtRazaAve);

		JLabel lblEdadA = new JLabel("Edad:");
		lblEdadA.setBounds(15, 142, 45, 14);
		panelIzqAve.add(lblEdadA);

		txtEdadAve = new JTextField();
		txtEdadAve.setBounds(55, 139, 55, 20);
		panelIzqAve.add(txtEdadAve);

		JLabel lblPesoA = new JLabel("Peso (kg):");
		lblPesoA.setBounds(120, 142, 65, 14);
		panelIzqAve.add(lblPesoA);

		txtPesoAve = new JTextField();
		txtPesoAve.setBounds(185, 139, 55, 20);
		panelIzqAve.add(txtPesoAve);

		JLabel lblTempA = new JLabel("Temp:");
		lblTempA.setBounds(250, 142, 45, 14);
		panelIzqAve.add(lblTempA);

		txtTempAve = new JTextField();
		txtTempAve.setBounds(295, 139, 75, 20);
		panelIzqAve.add(txtTempAve);

		JLabel lblDuenoA = new JLabel("ID Dueño:");
		lblDuenoA.setBounds(15, 172, 65, 14);
		panelIzqAve.add(lblDuenoA);

		txtIdDuenoAve = new JTextField();
		txtIdDuenoAve.setBounds(80, 169, 95, 20);
		panelIzqAve.add(txtIdDuenoAve);

		JLabel lblSexoA = new JLabel("Sexo:");
		lblSexoA.setBounds(190, 172, 45, 14);
		panelIzqAve.add(lblSexoA);

		cmbSexoAve = new JComboBox<String>();
		cmbSexoAve.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Macho", "Hembra"}));
		cmbSexoAve.setBounds(235, 168, 135, 22);
		panelIzqAve.add(cmbSexoAve);

		JLabel lblEstA = new JLabel("¿Está esterilizada?");
		lblEstA.setBounds(15, 204, 120, 14);
		panelIzqAve.add(lblEstA);

		cmbEsterilizadoAve = new JComboBox<String>();
		cmbEsterilizadoAve.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Sí", "No"}));
		cmbEsterilizadoAve.setBounds(140, 200, 110, 22);
		panelIzqAve.add(cmbEsterilizadoAve);

		JLabel lblEnvA = new JLabel("Envergadura (cm):");
		lblEnvA.setBounds(15, 236, 120, 14);
		panelIzqAve.add(lblEnvA);

		txtEnvergaduraAve = new JTextField();
		txtEnvergaduraAve.setBounds(140, 233, 95, 20);
		panelIzqAve.add(txtEnvergaduraAve);

		JLabel lblPlumA = new JLabel("Estado del plumaje:");
		lblPlumA.setBounds(15, 268, 125, 14);
		panelIzqAve.add(lblPlumA);

		cmbPlumajeAve = new JComboBox<String>();
		cmbPlumajeAve.setModel(new DefaultComboBoxModel<String>(new String[] {"Seleccionar", "Normal", "Opaco", "Faltante"}));
		cmbPlumajeAve.setBounds(140, 264, 130, 22);
		panelIzqAve.add(cmbPlumajeAve);

		JLabel lblObsA = new JLabel("Observaciones:");
		lblObsA.setBounds(15, 298, 110, 14);
		panelIzqAve.add(lblObsA);

		JScrollPane scrollObsAve = new JScrollPane();
		scrollObsAve.setBounds(15, 318, 355, 140);
		panelIzqAve.add(scrollObsAve);

		txtObsAve = new JTextArea();
		txtObsAve.setLineWrap(true);
		txtObsAve.setWrapStyleWord(true);
		scrollObsAve.setViewportView(txtObsAve);

		btnGenerarAve = new JButton("Generar Expediente");
		btnGenerarAve.setBounds(215, 470, 155, 25);
		panelIzqAve.add(btnGenerarAve);

		JPanel panelDerAve = new JPanel();
		splitAve.setRightComponent(panelDerAve);
		panelDerAve.setLayout(null);

		JLabel lblExpAve = new JLabel("Expediente:");
		lblExpAve.setHorizontalAlignment(SwingConstants.CENTER);
		lblExpAve.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblExpAve.setBounds(0, 0, 365, 50);
		panelDerAve.add(lblExpAve);

		JScrollPane scrollExpAve = new JScrollPane();
		scrollExpAve.setBounds(5, 50, 355, 455);
		panelDerAve.add(scrollExpAve);

		txtExpedienteAve = new JTextArea();
		txtExpedienteAve.setEditable(false);
		txtExpedienteAve.setLineWrap(true);
		txtExpedienteAve.setWrapStyleWord(true);
		scrollExpAve.setViewportView(txtExpedienteAve);

		btnRegresar = new JButton("Regresar");
		btnRegresar.setBounds(689, 610, 100, 23);
		getContentPane().add(btnRegresar);
	}
	
	
	public String getTxtBuscarIdPerro() {
		return txtBuscarIdPerro.getText();
	}

	public void setTxtBuscarIdPerro(String id) {
		txtBuscarIdPerro.setText(id);
	}

	public String getTxtNombrePerro() {
		return txtNombrePerro.getText();
	}

	public void setTxtNombrePerro(String nombre) {
		txtNombrePerro.setText(nombre);
	}

	public String getTxtRazaPerro() {
		return txtRazaPerro.getText();
	}

	public void setTxtRazaPerro(String raza) {
		txtRazaPerro.setText(raza);
	}

	public String getTxtEdadPerro() {
		return txtEdadPerro.getText();
	}

	public void setTxtEdadPerro(String edad) {
		txtEdadPerro.setText(edad);
	}

	public String getTxtPesoPerro() {
		return txtPesoPerro.getText();
	}

	public void setTxtPesoPerro(String peso) {
		txtPesoPerro.setText(peso);
	}

	public String getTxtTempPerro() {
		return txtTempPerro.getText();
	}

	public void setTxtTempPerro(String temp) {
		txtTempPerro.setText(temp);
	}

	public String getTxtIdDuenoPerro() {
		return txtIdDuenoPerro.getText();
	}

	public void setTxtIdDuenoPerro(String idDueno) {
		txtIdDuenoPerro.setText(idDueno);
	}

	public String getCmbSexoPerro() {
		return (String) cmbSexoPerro.getSelectedItem();
	}

	public void setCmbSexoPerro(String sexo) {
		cmbSexoPerro.setSelectedItem(sexo);
	}

	public String getCmbEsterilizadoPerro() {
		return (String) cmbEsterilizadoPerro.getSelectedItem();
	}

	public void setCmbEsterilizadoPerro(String est) {
		cmbEsterilizadoPerro.setSelectedItem(est);
	}

	public String getTxtAgresividadPerro() {
		return txtAgresividadPerro.getText();
	}

	public void setTxtAgresividadPerro(String agresividad) {
		txtAgresividadPerro.setText(agresividad);
	}

	public String getCmbAntirrabicaPerro() {
		return (String) cmbAntirrabicaPerro.getSelectedItem();
	}

	public void setCmbAntirrabicaPerro(String anti) {
		cmbAntirrabicaPerro.setSelectedItem(anti);
	}

	public String getTxtObsPerro() {
		return txtObsPerro.getText();
	}

	public void setTxtObsPerro(String obs) {
		txtObsPerro.setText(obs);
	}

	public void setTxtExpedientePerro(String texto) {
		txtExpedientePerro.setText(texto);
	}

	public void limpiarCamposPerro() {
		txtBuscarIdPerro.setText("");
		txtNombrePerro.setText("");
		txtRazaPerro.setText("");
		txtEdadPerro.setText("");
		txtPesoPerro.setText("");
		txtTempPerro.setText("");
		txtIdDuenoPerro.setText("");
		cmbSexoPerro.setSelectedIndex(0);
		cmbEsterilizadoPerro.setSelectedIndex(0);
		txtAgresividadPerro.setText("");
		cmbAntirrabicaPerro.setSelectedIndex(0);
		txtObsPerro.setText("");
		txtExpedientePerro.setText("");
	}

	//Gato
	public String getTxtBuscarIdGato() {
		return txtBuscarIdGato.getText();
	}

	public void setTxtBuscarIdGato(String id) {
		txtBuscarIdGato.setText(id);
	}

	public String getTxtNombreGato() {
		return txtNombreGato.getText();
	}

	public void setTxtNombreGato(String nombre) {
		txtNombreGato.setText(nombre);
	}

	public String getTxtRazaGato() {
		return txtRazaGato.getText();
	}

	public void setTxtRazaGato(String raza) {
		txtRazaGato.setText(raza);
	}

	public String getTxtEdadGato() {
		return txtEdadGato.getText();
	}

	public void setTxtEdadGato(String edad) {
		txtEdadGato.setText(edad);
	}

	public String getTxtPesoGato() {
		return txtPesoGato.getText();
	}

	public void setTxtPesoGato(String peso) {
		txtPesoGato.setText(peso);
	}

	public String getTxtTempGato() {
		return txtTempGato.getText();
	}

	public void setTxtTempGato(String temp) {
			txtTempGato.setText(temp);
	}

	public String getTxtIdDuenoGato() {
		return txtIdDuenoGato.getText();
	}

	public void setTxtIdDuenoGato(String idDueno) {
		txtIdDuenoGato.setText(idDueno);
	}

	public String getCmbSexoGato() {
		return (String) cmbSexoGato.getSelectedItem();
	}

	public void setCmbSexoGato(String sexo) {
		cmbSexoGato.setSelectedItem(sexo);
	}

	public String getCmbEsterilizadoGato() {
		return (String) cmbEsterilizadoGato.getSelectedItem();
	}

	public void setCmbEsterilizadoGato(String est) {
		cmbEsterilizadoGato.setSelectedItem(est);
	}

	public String getCmbCallejeroGato() {
		return (String) cmbCallejeroGato.getSelectedItem();
	}

	public void setCmbCallejeroGato(String callejero) {
		cmbCallejeroGato.setSelectedItem(callejero);
	}

	public String getCmbTripleFelinaGato() {
		return (String) cmbTripleFelinaGato.getSelectedItem();
	}

	public void setCmbTripleFelinaGato(String triple) {
		cmbTripleFelinaGato.setSelectedItem(triple);
	}

	public String getTxtDosisTripleGato() {
		return txtDosisTripleGato.getText();
	}

	public void setTxtDosisTripleGato(String dosis) {
		txtDosisTripleGato.setText(dosis);
	}

	public String getCmbLeucemiaGato() {
		return (String) cmbLeucemiaGato.getSelectedItem();
	}

	public void setCmbLeucemiaGato(String leucemia) {
		cmbLeucemiaGato.setSelectedItem(leucemia);
	}

	public String getTxtObsGato() {
		return txtObsGato.getText();
	}

	public void setTxtObsGato(String obs) {
		txtObsGato.setText(obs);
	}

	public void setTxtExpedienteGato(String texto) {
		txtExpedienteGato.setText(texto);
	}

	public void limpiarCamposGato() {
		txtBuscarIdGato.setText("");
		txtNombreGato.setText("");
		txtRazaGato.setText("");
		txtEdadGato.setText("");
		txtPesoGato.setText("");
		txtTempGato.setText("");
		txtIdDuenoGato.setText("");
		cmbSexoGato.setSelectedIndex(0);
		cmbEsterilizadoGato.setSelectedIndex(0);
		cmbCallejeroGato.setSelectedIndex(0);
		cmbTripleFelinaGato.setSelectedIndex(0);
		txtDosisTripleGato.setText("");
		cmbLeucemiaGato.setSelectedIndex(0);
		txtObsGato.setText("");
		txtExpedienteGato.setText("");
	}

	//Ave
	public String getTxtBuscarIdAve() {
		return txtBuscarIdAve.getText();
	}

	public void setTxtBuscarIdAve(String id) {
		txtBuscarIdAve.setText(id);
	}

	public String getTxtNombreAve() {
		return txtNombreAve.getText();
	}

	public void setTxtNombreAve(String nombre) {
		txtNombreAve.setText(nombre);
	}

	public String getTxtRazaAve() {
		return txtRazaAve.getText();
	}

	public void setTxtRazaAve(String raza) {
		txtRazaAve.setText(raza);
	}

	public String getTxtEdadAve() {
		return txtEdadAve.getText();
	}

	public void setTxtEdadAve(String edad) {
		txtEdadAve.setText(edad);
	}

	public String getTxtPesoAve() {
		return txtPesoAve.getText();
	}

	public void setTxtPesoAve(String peso) {
		txtPesoAve.setText(peso);
	}

	public String getTxtTempAve() {
		return txtTempAve.getText();
	}

	public void setTxtTempAve(String temp) {
		txtTempAve.setText(temp);
	}

	public String getTxtIdDuenoAve() {
		return txtIdDuenoAve.getText();
	}

	public void setTxtIdDuenoAve(String idDueno) {
		txtIdDuenoAve.setText(idDueno);
	}

	public String getCmbSexoAve() {
		return (String) cmbSexoAve.getSelectedItem();
	}

	public void setCmbSexoAve(String sexo) {
		cmbSexoAve.setSelectedItem(sexo);
	}

	public String getCmbEsterilizadoAve() {
		return (String) cmbEsterilizadoAve.getSelectedItem();
	}

	public void setCmbEsterilizadoAve(String est) {
	cmbEsterilizadoAve.setSelectedItem(est);
	}

	public String getTxtEnvergaduraAve() {
		return txtEnvergaduraAve.getText();
	}

	public void setTxtEnvergaduraAve(String env) {
		txtEnvergaduraAve.setText(env);
	}

	public String getCmbPlumajeAve() {
		return (String) cmbPlumajeAve.getSelectedItem();
	}

	public void setCmbPlumajeAve(String plumaje) {
		cmbPlumajeAve.setSelectedItem(plumaje);
	}

	public String getTxtObsAve() {
		return txtObsAve.getText();
	}

	public void setTxtObsAve(String obs) {
		txtObsAve.setText(obs);
	}

	public void setTxtExpedienteAve(String texto) {
		txtExpedienteAve.setText(texto);
	}

	public void limpiarCamposAve() {
		txtBuscarIdAve.setText("");
		txtNombreAve.setText("");
		txtRazaAve.setText("");
		txtEdadAve.setText("");
		txtPesoAve.setText("");
		txtTempAve.setText("");
		txtIdDuenoAve.setText("");
		cmbSexoAve.setSelectedIndex(0);
		cmbEsterilizadoAve.setSelectedIndex(0);
		txtEnvergaduraAve.setText("");
		cmbPlumajeAve.setSelectedIndex(0);
		txtObsAve.setText("");
		txtExpedienteAve.setText("");
	}


	// Perro
	public void addBtnBuscarPerroListener(ActionListener listener) {
		btnBuscarPerro.addActionListener(listener);
	}

	public void addBtnModificarPerroListener(ActionListener listener) {
		btnModificarPerro.addActionListener(listener);
	}

	public void addBtnEliminarPerroListener(ActionListener listener) {
		btnEliminarPerro.addActionListener(listener);
	}

	public void addBtnGenerarPerroListener(ActionListener listener) {
		btnGenerarPerro.addActionListener(listener);
	}

	public JButton getBtnBuscarPerro() {
		return btnBuscarPerro;
	}

	public JButton getBtnModificarPerro() {
		return btnModificarPerro;
	}

	public JButton getBtnEliminarPerro() {
		return btnEliminarPerro;
	}

	public JButton getBtnGenerarPerro() {
		return btnGenerarPerro;
	}

	// Gato
	public void addBtnBuscarGatoListener(ActionListener listener) {
		btnBuscarGato.addActionListener(listener);
	}

	public void addBtnModificarGatoListener(ActionListener listener) {
		btnModificarGato.addActionListener(listener);
	}

	public void addBtnEliminarGatoListener(ActionListener listener) {
		btnEliminarGato.addActionListener(listener);
	}

	public void addBtnGenerarGatoListener(ActionListener listener) {
		btnGenerarGato.addActionListener(listener);
	}

	public JButton getBtnBuscarGato() {
		return btnBuscarGato;
	}

	public JButton getBtnModificarGato() {
		return btnModificarGato;
	}

	public JButton getBtnEliminarGato() {
		return btnEliminarGato;
	}

	public JButton getBtnGenerarGato() {
		return btnGenerarGato;
	}

	// Ave
	public void addBtnBuscarAveListener(ActionListener listener) {
		btnBuscarAve.addActionListener(listener);
	}

	public void addBtnModificarAveListener(ActionListener listener) {
		btnModificarAve.addActionListener(listener);
	}

	public void addBtnEliminarAveListener(ActionListener listener) {
		btnEliminarAve.addActionListener(listener);
	}

	public void addBtnGenerarAveListener(ActionListener listener) {
		btnGenerarAve.addActionListener(listener);
	}

	public JButton getBtnBuscarAve() {
		return btnBuscarAve;
	}

	public JButton getBtnModificarAve() {
		return btnModificarAve;
	}

	public JButton getBtnEliminarAve() {
		return btnEliminarAve;
	}

	public JButton getBtnGenerarAve() {
		return btnGenerarAve;
	}

	// Regresar
	public void addBtnRegresarListener(ActionListener listener) {
		btnRegresar.addActionListener(listener);
	}

	public JButton getBtnRegresar() {
		return btnRegresar;
	}
}