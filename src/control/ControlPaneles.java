package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import dao.DAOUsuario;
import modelo.Empleado;
import modelo.Medico;
import modelo.Usuario;
import vista.VistaAgendarCita;
import vista.VistaEmpleado;
import vista.VistaEmpleadosEnTurno;
import vista.VistaMain;
import vista.VistaMedico;
import vista.VistaRegCliente;
import vista.VistaRegistrarMascota;

public class ControlPaneles implements ActionListener {

	private VistaMedico vistaMedico;
	private VistaEmpleado vistaEmpleado;
	private VistaEmpleadosEnTurno vistaEmpleadosEnTurno;
	private VistaMain vistaMain;
	private VistaRegCliente vistaRegCliente;
	private VistaRegistrarMascota vistaRegistrarMascota;
	private VistaAgendarCita vistaAgendarCita;
	private DAOUsuario daoUsuario;

	private Medico medicoActual;
	private Empleado empleadoActual;

	public ControlPaneles(VistaMedico vistaMedico, VistaEmpleado vistaEmpleado,
			VistaEmpleadosEnTurno vistaEmpleadosEnTurno, VistaMain vistaMain, VistaRegCliente vistaRegCliente,
			VistaRegistrarMascota vistaRegistrarMascota, VistaAgendarCita vistaAgendarCita, DAOUsuario daoUsuario) {
		this.vistaMedico = vistaMedico;
		this.vistaEmpleado = vistaEmpleado;
		this.vistaEmpleadosEnTurno = vistaEmpleadosEnTurno;
		this.vistaMain = vistaMain;
		this.vistaRegCliente = vistaRegCliente;
		this.vistaRegistrarMascota = vistaRegistrarMascota;
		this.vistaAgendarCita = vistaAgendarCita;
		this.daoUsuario = daoUsuario;

		//Botones de la vista VistaMedico
		this.vistaMedico.addBtnSrchCitaListener(this);
		this.vistaMedico.addBtnConsExpListener(this);
		this.vistaMedico.addBtnNewPet(this);
		this.vistaMedico.addBtnClsSesionListener(this);

		//Botones de la vista VistaEmpleado
		this.vistaEmpleado.addBtnGenCitaListener(this);
		this.vistaEmpleado.addBtnRegBuscarDuenoListener(this);
		this.vistaEmpleado.addBtnEmpEnTurnoListener(this);
		this.vistaEmpleado.addCmbDiaLibreListener(this);
		this.vistaEmpleado.addBtnClsSesionListener(this);
	}

	public void setMedicoActual(Medico medicoActual) {
		this.medicoActual = medicoActual;
		this.empleadoActual = null;
	}

	public void setEmpleadoActual(Empleado empleadoActual) {
		this.empleadoActual = empleadoActual;
		this.medicoActual = null;
	}

	public void regresarPanelActivo() {
		if (medicoActual != null) {
			vistaMedico.setVisible(true);
		} else if (empleadoActual != null) {
			vistaEmpleado.setVisible(true);
		} else {
			vistaMain.setVisible(true);
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();

		//Apartado de acciones en VistaMedico
		if (src == vistaMedico.getBtnSrchCita()) {
			vistaAgendarCita.limpiarCampos();
			vistaMedico.setVisible(false);
			vistaAgendarCita.setVisible(true);

		} else if (src == vistaMedico.getBtnConsExp() || src == vistaMedico.getBtnNewPet()) {
			vistaRegistrarMascota.limpiarCamposPerro();
			vistaRegistrarMascota.limpiarCamposGato();
			vistaRegistrarMascota.limpiarCamposAve();
			vistaMedico.setVisible(false);
			vistaRegistrarMascota.setVisible(true);

		} else if (src == vistaMedico.getBtnClsSesion()) {
			this.medicoActual = null;
			vistaMedico.setVisible(false);
			vistaMain.setVisible(true);

		//Apartado de acciones en VistaEmpleado
		} else if (src == vistaEmpleado.getBtnGenCita()) {
			vistaAgendarCita.limpiarCampos();
			vistaEmpleado.setVisible(false);
			vistaAgendarCita.setVisible(true);

		} else if (src == vistaEmpleado.getBtnRegBuscarDueno()) {
			vistaRegCliente.limpiarCampos();
			vistaEmpleado.setVisible(false);
			vistaRegCliente.setVisible(true);

		} else if (src == vistaEmpleado.getBtnEmpEnTurno()) {
			mostrarEmpleadosEnTurno();

		} else if (src == vistaEmpleado.getBtnClsSesion()) {
			this.empleadoActual = null;
			vistaEmpleado.limpiarCampos();
			vistaEmpleado.setVisible(false);
			vistaMain.setVisible(true);

		//Apartado para cambio de estado de turno en VistaEmpleado
		} else {
			actualizarEstadoEmpleado();
		}
	}

	//Apartado para actualizar estado del empleado activo
	private void actualizarEstadoEmpleado() {
		if (empleadoActual == null) {
			return;
		}
		String nuevoEstado = vistaEmpleado.getCmbDiaLibre();
		if (nuevoEstado != null && !nuevoEstado.equals(empleadoActual.getEstado())) {
			empleadoActual.setEstado(nuevoEstado);
			daoUsuario.actualizar(empleadoActual);
		}
	}

	//Apartado para consultar personal en turno en VistaEmpleadosEnTurno
	private void mostrarEmpleadosEnTurno() {
		ArrayList<Usuario> usuarios = daoUsuario.listarTodos();
		StringBuilder sb = new StringBuilder();
		boolean hayEmpleados = false;

		for (Usuario u : usuarios) {
			if (u instanceof Empleado && u.getActivo()) {
				Empleado emp = (Empleado) u;
				if (emp.estaEnTurno()) {
					String rol = (emp instanceof Medico) ? "Médico" : "Empleado";
					sb.append("[").append(rol).append("] ").append(emp.getNombre()).append(" ")
							.append(emp.getApellidos()).append(" - ").append(emp.getEstado()).append("\n");
					hayEmpleados = true;
				}
			}
		}

		if (!hayEmpleados) {
			sb.append("No hay empleados ni médicos en turno actualmente.");
		}

		vistaEmpleadosEnTurno.setTxtTurnos(sb.toString());
		vistaEmpleadosEnTurno.setVisible(true);
	}
}