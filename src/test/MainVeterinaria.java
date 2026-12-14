package test;

import java.awt.EventQueue;
import control.ControlAcceso;
import control.ControlClinica;
import control.ControlPaneles;
import dao.DAOCita;
import dao.DAOMascota;
import dao.DAOUsuario;
import vista.VistaAgendarCita;
import vista.VistaEmpleado;
import vista.VistaEmpleadosEnTurno;
import vista.VistaIniciarSesion;
import vista.VistaMain;
import vista.VistaMedico;
import vista.VistaRegCliente;
import vista.VistaRegEmpleado;
import vista.VistaRegMedico;
import vista.VistaRegistrarMascota;
import vista.VistaRegistro;

public class MainVeterinaria {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					//Instancias de los DAOs
					DAOUsuario daoUsuario = new DAOUsuario();
					DAOMascota daoMascota = new DAOMascota();
					DAOCita daoCita = new DAOCita();

					//Instancias de las Vistas
					VistaMain vistaMain = new VistaMain();
					VistaIniciarSesion vistaIniciarSesion = new VistaIniciarSesion();
					VistaRegistro vistaRegistro = new VistaRegistro();
					VistaRegMedico vistaRegMedico = new VistaRegMedico();
					VistaRegEmpleado vistaRegEmpleado = new VistaRegEmpleado();
					VistaMedico vistaMedico = new VistaMedico();
					VistaEmpleado vistaEmpleado = new VistaEmpleado();
					VistaEmpleadosEnTurno vistaEmpleadosEnTurno = new VistaEmpleadosEnTurno();
					VistaRegCliente vistaRegCliente = new VistaRegCliente();
					VistaRegistrarMascota vistaRegistrarMascota = new VistaRegistrarMascota();
					VistaAgendarCita vistaAgendarCita = new VistaAgendarCita();

					//Instancias de los Controladores
					ControlPaneles controlPaneles = new ControlPaneles(vistaMedico, vistaEmpleado,
							vistaEmpleadosEnTurno, vistaMain, vistaRegCliente, vistaRegistrarMascota, vistaAgendarCita,
							daoUsuario);

					new ControlAcceso(vistaMain, vistaIniciarSesion, vistaRegistro, vistaRegMedico, vistaRegEmpleado,
							vistaMedico, vistaEmpleado, controlPaneles, daoUsuario);

					new ControlClinica(vistaRegCliente, vistaRegistrarMascota, vistaAgendarCita, controlPaneles,
							daoUsuario, daoMascota, daoCita);

					vistaMain.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}