package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import dao.DAOUsuario;
import modelo.Empleado;
import modelo.Medico;
import modelo.Usuario;
import vista.VistaEmpleado;
import vista.VistaIniciarSesion;
import vista.VistaMain;
import vista.VistaMedico;
import vista.VistaRegEmpleado;
import vista.VistaRegMedico;
import vista.VistaRegistro;

public class ControlAcceso implements ActionListener {

	private VistaMain vistaMain;
	private VistaIniciarSesion vistaIniciarSesion;
	private VistaRegistro vistaRegistro;
	private VistaRegMedico vistaRegMedico;
	private VistaRegEmpleado vistaRegEmpleado;
	private VistaMedico vistaMedico;
	private VistaEmpleado vistaEmpleado;
	private ControlPaneles controlPaneles;
	private DAOUsuario daoUsuario;

	public ControlAcceso(VistaMain vistaMain, VistaIniciarSesion vistaIniciarSesion, VistaRegistro vistaRegistro,
			VistaRegMedico vistaRegMedico, VistaRegEmpleado vistaRegEmpleado, VistaMedico vistaMedico,
			VistaEmpleado vistaEmpleado, ControlPaneles controlPaneles, DAOUsuario daoUsuario) {
		this.vistaMain = vistaMain;
		this.vistaIniciarSesion = vistaIniciarSesion;
		this.vistaRegistro = vistaRegistro;
		this.vistaRegMedico = vistaRegMedico;
		this.vistaRegEmpleado = vistaRegEmpleado;
		this.vistaMedico = vistaMedico;
		this.vistaEmpleado = vistaEmpleado;
		this.controlPaneles = controlPaneles;
		this.daoUsuario = daoUsuario;

		//Botones de la vista VistaMain
		this.vistaMain.addBtnInicioSesionListener(this);
		this.vistaMain.addBtnRegistrarseListener(this);

		//Botones de la vista VistaIniciarSesion
		this.vistaIniciarSesion.addBtnAceptarListener(this);
		this.vistaIniciarSesion.addBtnCancelarListener(this);

		//Botones de la vista VistaRegistro
		this.vistaRegistro.addBtnRegistrarMedicoListener(this);
		this.vistaRegistro.addBtnRegistrarEmpleadoListener(this);
		this.vistaRegistro.addBtnCancelarListener(this);

		//Botones de la vista VistaRegMedico
		this.vistaRegMedico.addBtnGuardarDatosListener(this);
		this.vistaRegMedico.addBtnBuscarListener(this);
		this.vistaRegMedico.addBtnModificarListener(this);
		this.vistaRegMedico.addBtnEliminarListener(this);
		this.vistaRegMedico.addBtnCancelarListener(this);

		//Botones de la vista VistaRegEmpleado
		this.vistaRegEmpleado.addBtnGuardarDatosListener(this);
		this.vistaRegEmpleado.addBtnBuscarListener(this);
		this.vistaRegEmpleado.addBtnModificarListener(this);
		this.vistaRegEmpleado.addBtnEliminarListener(this);
		this.vistaRegEmpleado.addBtnCancelarListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();

		//Apartado para navegar desde VistaMain
		if (src == vistaMain.getBtnInicioSesion()) {
			vistaIniciarSesion.limpiarCampos();
			vistaMain.setVisible(false);
			vistaIniciarSesion.setVisible(true);

		} else if (src == vistaMain.getBtnRegistrarse()) {
			vistaMain.setVisible(false);
			vistaRegistro.setVisible(true);

		//Apartado para iniciar sesión en VistaIniciarSesion
		} else if (src == vistaIniciarSesion.getBtnAceptar()) {
			iniciarSesion();

		} else if (src == vistaIniciarSesion.getBtnCancelar()) {
			vistaIniciarSesion.limpiarCampos();
			vistaIniciarSesion.setVisible(false);
			vistaMain.setVisible(true);

		//Apartado para elegir tipo de registro en VistaRegistro
		} else if (src == vistaRegistro.getBtnRegistrarMedico()) {
			vistaRegMedico.limpiarCampos();
			vistaRegistro.setVisible(false);
			vistaRegMedico.setVisible(true);

		} else if (src == vistaRegistro.getBtnRegistrarEmpleado()) {
			vistaRegEmpleado.limpiarCampos();
			vistaRegistro.setVisible(false);
			vistaRegEmpleado.setVisible(true);

		} else if (src == vistaRegistro.getBtnCancelar()) {
			vistaRegistro.setVisible(false);
			vistaMain.setVisible(true);

		//Apartado para gestionar médicos en VistaRegMedico
		} else if (src == vistaRegMedico.getBtnGuardarDatos()) {
			registrarMedico();

		} else if (src == vistaRegMedico.getBtnBuscar()) {
			buscarMedico();

		} else if (src == vistaRegMedico.getBtnModificar()) {
			modificarMedico();

		} else if (src == vistaRegMedico.getBtnEliminar()) {
			eliminarMedico();

		} else if (src == vistaRegMedico.getBtnCancelar()) {
			vistaRegMedico.limpiarCampos();
			vistaRegMedico.setVisible(false);
			vistaMain.setVisible(true);

		//Apartado para gestionar empleados en VistaRegEmpleado
		} else if (src == vistaRegEmpleado.getBtnGuardarDatos()) {
			registrarEmpleado();

		} else if (src == vistaRegEmpleado.getBtnBuscar()) {
			buscarEmpleado();

		} else if (src == vistaRegEmpleado.getBtnModificar()) {
			modificarEmpleado();

		} else if (src == vistaRegEmpleado.getBtnEliminar()) {
			eliminarEmpleado();

		} else if (src == vistaRegEmpleado.getBtnCancelar()) {
			vistaRegEmpleado.limpiarCampos();
			vistaRegEmpleado.setVisible(false);
			vistaMain.setVisible(true);
		}
	}

	//Apartado para validar credenciales y abrir panel correspondiente
	private void iniciarSesion() {
		try {
			int id = Integer.parseInt(vistaIniciarSesion.getTxtID().trim());
			String pass = vistaIniciarSesion.getTxtPassWord();
			Usuario u = daoUsuario.autenticar(id, pass);

			if (u == null) {
				JOptionPane.showMessageDialog(vistaIniciarSesion, "ID o contraseña incorrectos, o cuenta inactiva.",
						"Error de acceso", JOptionPane.ERROR_MESSAGE);
				return;
			}

			vistaIniciarSesion.limpiarCampos();
			vistaIniciarSesion.setVisible(false);

			if (u instanceof Medico) {
				Medico med = (Medico) u;
				controlPaneles.setMedicoActual(med);
				vistaMedico.setText(med.getNombre() + " " + med.getApellidos());
				vistaMedico.setVisible(true);
			} else if (u instanceof Empleado) {
				Empleado emp = (Empleado) u;
				controlPaneles.setEmpleadoActual(emp);
				vistaEmpleado.setTxtIDEmpleado(emp.getIdUsuario() + " - " + emp.getNombre());
				vistaEmpleado.setCmbDiaLibre(emp.getEstado());
				vistaEmpleado.setVisible(true);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaIniciarSesion, "El ID debe ser un número entero.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	//Apartado para CRUD de Médico
	private void registrarMedico() {
		try {
			daoUsuario.listarTodos();
			String nombre = vistaRegMedico.getTxtNombreMed().trim();
			String apellidos = vistaRegMedico.getTxtApellidosMed().trim();
			String nombreUsuario = vistaRegMedico.getTxtNombreUsuarioMed().trim();
			int edad = Integer.parseInt(vistaRegMedico.getTxtEdadMed().trim());
			String celular = vistaRegMedico.getTxtCelularMed().trim();
			String especialidad = vistaRegMedico.getTxtEspecialidadMed().trim();
			String direccion = vistaRegMedico.getTxtDireccionMed().trim();
			String contrasena = vistaRegMedico.getTxtContrasenaMed();
			String horario = vistaRegMedico.getTxtHorarioMed().trim();
			boolean cirujano = vistaRegMedico.isChkCirujanoMed();

			if (nombre.isEmpty() || apellidos.isEmpty() || nombreUsuario.isEmpty() || especialidad.isEmpty()
					|| direccion.isEmpty() || contrasena.isEmpty() || horario.isEmpty()) {
				JOptionPane.showMessageDialog(vistaRegMedico, "Por favor rellene todos los campos.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Medico med = new Medico(nombre, apellidos, nombreUsuario, edad, celular, direccion, contrasena, horario,
					especialidad, cirujano);

			if (daoUsuario.guardar(med)) {
				vistaRegMedico.setTxtIdMed(String.valueOf(med.getIdUsuario()));
				vistaRegMedico.setTxtInfoMed(formatearInfoMedico(med));
				JOptionPane.showMessageDialog(vistaRegMedico,
						"Médico registrado con éxito. Su ID de acceso es: " + med.getIdUsuario());
			} else {
				JOptionPane.showMessageDialog(vistaRegMedico, "No se pudo guardar el médico.", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegMedico, "La edad debe ser un número entero.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegMedico, ex.getMessage(), "Dato no válido", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarMedico() {
		try {
			int id = Integer.parseInt(vistaRegMedico.getTxtIdMed().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (u instanceof Medico && u.getActivo()) {
				Medico med = (Medico) u;
				vistaRegMedico.setTxtNombreMed(med.getNombre());
				vistaRegMedico.setTxtApellidosMed(med.getApellidos());
				vistaRegMedico.setTxtNombreUsuarioMed(med.getNombreUsuario());
				vistaRegMedico.setTxtEdadMed(String.valueOf(med.getEdad()));
				vistaRegMedico.setTxtCelularMed(med.getCelular());
				vistaRegMedico.setTxtEspecialidadMed(med.getEspecialidad());
				vistaRegMedico.setTxtDireccionMed(med.getDireccion());
				vistaRegMedico.setTxtContrasenaMed(med.getContrasena());
				vistaRegMedico.setTxtHorarioMed(med.getHorario());
				vistaRegMedico.setChkCirujanoMed(med.isCirujano());
				vistaRegMedico.setTxtInfoMed(formatearInfoMedico(med));
			} else {
				JOptionPane.showMessageDialog(vistaRegMedico, "No se encontró un médico activo con ese ID.", "Aviso",
						JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegMedico, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarMedico() {
		try {
			int id = Integer.parseInt(vistaRegMedico.getTxtIdMed().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (!(u instanceof Medico) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegMedico, "Busque primero un médico válido.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Medico med = (Medico) u;
			med.setNombre(vistaRegMedico.getTxtNombreMed().trim());
			med.setApellido(vistaRegMedico.getTxtApellidosMed().trim());
			med.setEdad(Integer.parseInt(vistaRegMedico.getTxtEdadMed().trim()));
			med.setCelular(vistaRegMedico.getTxtCelularMed().trim());
			med.setEspecialidad(vistaRegMedico.getTxtEspecialidadMed().trim());
			med.setDireccion(vistaRegMedico.getTxtDireccionMed().trim());
			med.setContrasena(vistaRegMedico.getTxtContrasenaMed());
			med.setHorario(vistaRegMedico.getTxtHorarioMed().trim());
			med.setIsCirujano(vistaRegMedico.isChkCirujanoMed());

			if (daoUsuario.actualizar(med)) {
				vistaRegMedico.setTxtInfoMed(formatearInfoMedico(med));
				JOptionPane.showMessageDialog(vistaRegMedico, "Datos del médico actualizados.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegMedico, "Verifique los campos numéricos (ID y Edad).", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegMedico, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void eliminarMedico() {
		try {
			int id = Integer.parseInt(vistaRegMedico.getTxtIdMed().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (!(u instanceof Medico) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegMedico, "No se encontró el médico a eliminar.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int confirm = JOptionPane.showConfirmDialog(vistaRegMedico, "¿Desea dar de baja al médico?", "Confirmar",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				u.setActivo(false);
				if (daoUsuario.actualizar(u)) {
					vistaRegMedico.limpiarCampos();
					JOptionPane.showMessageDialog(vistaRegMedico, "Médico dado de baja del sistema.");
				}
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegMedico, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private String formatearInfoMedico(Medico m) {
		return "ID: " + m.getIdUsuario() + "\nNombre: " + m.getNombre() + " " + m.getApellidos() + "\nUsuario: "
				+ m.getNombreUsuario() + "\nEdad: " + m.getEdad() + "\nCelular: " + m.getCelular() + "\nDirección: "
				+ m.getDireccion() + "\nEspecialidad: " + m.getEspecialidad() + "\nCirujano: "
				+ (m.isCirujano() ? "Sí" : "No") + "\nHorario: " + m.getHorario() + "\nEstado: " + m.getEstado();
	}

	//Apartado para CRUD de Empleado
	private void registrarEmpleado() {
		try {
			daoUsuario.listarTodos();
			String nombre = vistaRegEmpleado.getTxtNombreEmp().trim();
			String apellidos = vistaRegEmpleado.getTxtApellidosEmp().trim();
			int edad = Integer.parseInt(vistaRegEmpleado.getTxtEdadEmp().trim());
			String celular = vistaRegEmpleado.getTxtCelularEmp().trim();
			String password = vistaRegEmpleado.getTxtPasswordEmp();
			String horario = vistaRegEmpleado.getTxtHorarioEmp().trim();
			String direccion = vistaRegEmpleado.getTxtDireccionEmp().trim();

			if (nombre.isEmpty() || apellidos.isEmpty() || password.isEmpty() || horario.isEmpty()
					|| direccion.isEmpty()) {
				JOptionPane.showMessageDialog(vistaRegEmpleado, "Por favor rellene todos los campos.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			String nombreUsuario = nombre.toLowerCase().replace(" ", "") + edad;
			Empleado emp = new Empleado(nombre, apellidos, nombreUsuario, edad, celular, direccion, password, horario);

			if (daoUsuario.guardar(emp)) {
				vistaRegEmpleado.setTxtIdEmp(String.valueOf(emp.getIdUsuario()));
				vistaRegEmpleado.setTxtInfoEmp(formatearInfoEmpleado(emp));
				JOptionPane.showMessageDialog(vistaRegEmpleado,
						"Empleado registrado con éxito. Su ID de acceso es: " + emp.getIdUsuario());
			} else {
				JOptionPane.showMessageDialog(vistaRegEmpleado, "No se pudo guardar el empleado.", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegEmpleado, "La edad debe ser un número entero.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegEmpleado, ex.getMessage(), "Dato no válido",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarEmpleado() {
		try {
			int id = Integer.parseInt(vistaRegEmpleado.getTxtIdEmp().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (u instanceof Empleado && !(u instanceof Medico) && u.getActivo()) {
				Empleado emp = (Empleado) u;
				vistaRegEmpleado.setTxtNombreEmp(emp.getNombre());
				vistaRegEmpleado.setTxtApellidosEmp(emp.getApellidos());
				vistaRegEmpleado.setTxtEdadEmp(String.valueOf(emp.getEdad()));
				vistaRegEmpleado.setTxtCelularEmp(emp.getCelular());
				vistaRegEmpleado.setTxtPasswordEmp(emp.getContrasena());
				vistaRegEmpleado.setTxtHorarioEmp(emp.getHorario());
				vistaRegEmpleado.setTxtDireccionEmp(emp.getDireccion());
				vistaRegEmpleado.setTxtInfoEmp(formatearInfoEmpleado(emp));
			} else {
				JOptionPane.showMessageDialog(vistaRegEmpleado, "No se encontró un empleado activo con ese ID.", "Aviso",
						JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegEmpleado, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarEmpleado() {
		try {
			int id = Integer.parseInt(vistaRegEmpleado.getTxtIdEmp().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (!(u instanceof Empleado) || (u instanceof Medico) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegEmpleado, "Busque primero un empleado válido.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Empleado emp = (Empleado) u;
			emp.setNombre(vistaRegEmpleado.getTxtNombreEmp().trim());
			emp.setApellido(vistaRegEmpleado.getTxtApellidosEmp().trim());
			emp.setEdad(Integer.parseInt(vistaRegEmpleado.getTxtEdadEmp().trim()));
			emp.setCelular(vistaRegEmpleado.getTxtCelularEmp().trim());
			emp.setContrasena(vistaRegEmpleado.getTxtPasswordEmp());
			emp.setHorario(vistaRegEmpleado.getTxtHorarioEmp().trim());
			emp.setDireccion(vistaRegEmpleado.getTxtDireccionEmp().trim());

			if (daoUsuario.actualizar(emp)) {
				vistaRegEmpleado.setTxtInfoEmp(formatearInfoEmpleado(emp));
				JOptionPane.showMessageDialog(vistaRegEmpleado, "Datos del empleado actualizados.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegEmpleado, "Verifique los campos numéricos (ID y Edad).", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegEmpleado, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void eliminarEmpleado() {
		try {
			int id = Integer.parseInt(vistaRegEmpleado.getTxtIdEmp().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (!(u instanceof Empleado) || (u instanceof Medico) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegEmpleado, "No se encontró el empleado a eliminar.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int confirm = JOptionPane.showConfirmDialog(vistaRegEmpleado, "¿Desea dar de baja al empleado?", "Confirmar",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				u.setActivo(false);
				if (daoUsuario.actualizar(u)) {
					vistaRegEmpleado.limpiarCampos();
					JOptionPane.showMessageDialog(vistaRegEmpleado, "Empleado dado de baja del sistema.");
				}
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegEmpleado, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private String formatearInfoEmpleado(Empleado e) {
		return "ID: " + e.getIdUsuario() + "\nNombre: " + e.getNombre() + " " + e.getApellidos() + "\nEdad: "
				+ e.getEdad() + "\nCelular: " + e.getCelular() + "\nDirección: " + e.getDireccion() + "\nHorario: "
				+ e.getHorario() + "\nEstado: " + e.getEstado();
	}
}