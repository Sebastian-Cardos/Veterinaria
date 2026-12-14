package control;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



import modelo.*;
import vista.*;
public class ControlAcceso implements ActionListener{
	private Medico modMedico;
	private Empleado modEmpleado;
	private VistaMain vistaMain;
	private VistaRegMedico registroMedico;
	private VistaRegistro registro;
	private VistaRegEmpleado registroEmpleado;
	private VistaIniciarSesion inicioSesion;

	
	
	public ControlAcceso(Medico modMedico, Empleado modEmpleado, VistaMain vistaMain, VistaRegMedico registroMedico,
			VistaRegistro registro, VistaRegEmpleado registroEmpleado, VistaIniciarSesion inicioSesion) {
		this.modMedico = modMedico;
		this.modEmpleado = modEmpleado;
		this.vistaMain = vistaMain;
		this.registroMedico = registroMedico;
		this.registro = registro;
		this.registroEmpleado = registroEmpleado;
		this.inicioSesion = inicioSesion;
		
		//Botones del vistaMain
		this.vistaMain.getBtnInicioSesion().addActionListener(this);
		this.vistaMain.getBtnRegistrarse().addActionListener(this);
		//Vista para elegir a quién vas a registrar
		this.registro.getBtnRegistrarMedico().addActionListener(this);
		this.registro.getBtnRegistrarEmpleado().addActionListener(this);
		this.registro.getBtnCancelar().addActionListener(this);
		//Vista para iniciar sesión
		this.inicioSesion.getBtnAceptar().addActionListener(this);
		this.inicioSesion.getBtnCancelar().addActionListener(this);
		//Botones para registrar a un médico
		this.registroMedico.getBtnModificar().addActionListener(this);
		this.registroMedico.getBtnGuardarDatos().addActionListener(this);
		this.registroMedico.getBtnBuscar().addActionListener(this);
		this.registroMedico.getBtnEliminar().addActionListener(this);
		this.registroMedico.getBtnCancelar().addActionListener(this);
		//Botones para registrar a un empleado
		this.registroEmpleado.getBtnModificar().addActionListener(this);
		this.registroEmpleado.getBtnGuardarDatos().addActionListener(this);
		this.registroEmpleado.getBtnBuscar().addActionListener(this);
		this.registroEmpleado.getBtnEliminar().addActionListener(this);
		this.registroEmpleado.getBtnCancelar().addActionListener(this);
		
		}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		//==================================
		//APARTADO PARA EL CONTROL DE LA VISTA MAIN
		//=================================
		
		if(e.getSource() == this.vistaMain.getBtnInicioSesion()) {
			this.inicioSesion.setVisible(true);
			this.inicioSesion.dispose();
		}else if(e.getSource() == this.vistaMain.getBtnRegistrarse()) {
			this.registro.setVisible(true);
			this.inicioSesion.dispose();
		}
		
		//====================================
		//APARTADO PARA EL CONTROL DE LA VISTA REGISTRO
		//====================================
		
		if(e.getSource() == this.registro.getBtnRegistrarMedico()) {
			this.registroMedico.setVisible(true);
			this.registro.dispose();	
		}else if(e.getSource() == this.registro.getBtnRegistrarEmpleado()) {
			this.registroEmpleado.setVisible(true);
		}else if(e.getSource() == this.registro.getBtnCancelar()) {
			this.registro.dispose();
			this.vistaMain.setVisible(false);
		}
	}

}
