package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import dao.DAOCita;
import dao.DAOMascota;
import dao.DAOUsuario;
import modelo.Ave;
import modelo.Cita;
import modelo.Dueno;
import modelo.Gato;
import modelo.Mascota;
import modelo.Medico;
import modelo.Perro;
import modelo.Usuario;
import vista.VistaAgendarCita;
import vista.VistaRegCliente;
import vista.VistaRegistrarMascota;

public class ControlClinica implements ActionListener {

	private VistaRegCliente vistaRegCliente;
	private VistaRegistrarMascota vistaRegistrarMascota;
	private VistaAgendarCita vistaAgendarCita;
	private ControlPaneles controlPaneles;
	private DAOUsuario daoUsuario;
	private DAOMascota daoMascota;
	private DAOCita daoCita;

	public ControlClinica(VistaRegCliente vistaRegCliente, VistaRegistrarMascota vistaRegistrarMascota,
			VistaAgendarCita vistaAgendarCita, ControlPaneles controlPaneles, DAOUsuario daoUsuario,
			DAOMascota daoMascota, DAOCita daoCita) {
		this.vistaRegCliente = vistaRegCliente;
		this.vistaRegistrarMascota = vistaRegistrarMascota;
		this.vistaAgendarCita = vistaAgendarCita;
		this.controlPaneles = controlPaneles;
		this.daoUsuario = daoUsuario;
		this.daoMascota = daoMascota;
		this.daoCita = daoCita;

		//Botones de la vista VistaRegCliente
		this.vistaRegCliente.addBtnRegistrarListener(this);
		this.vistaRegCliente.addBtnBuscarListener(this);
		this.vistaRegCliente.addBtnModificarListener(this);
		this.vistaRegCliente.addBtnEliminarListener(this);
		this.vistaRegCliente.addBtnVolverListener(this);

		//Botones de la vista VistaRegistrarMascota (Perro)
		this.vistaRegistrarMascota.addBtnGenerarPerroListener(this);
		this.vistaRegistrarMascota.addBtnBuscarPerroListener(this);
		this.vistaRegistrarMascota.addBtnModificarPerroListener(this);
		this.vistaRegistrarMascota.addBtnEliminarPerroListener(this);

		//Botones de la vista VistaRegistrarMascota (Gato)
		this.vistaRegistrarMascota.addBtnGenerarGatoListener(this);
		this.vistaRegistrarMascota.addBtnBuscarGatoListener(this);
		this.vistaRegistrarMascota.addBtnModificarGatoListener(this);
		this.vistaRegistrarMascota.addBtnEliminarGatoListener(this);

		//Botones de la vista VistaRegistrarMascota (Ave)
		this.vistaRegistrarMascota.addBtnGenerarAveListener(this);
		this.vistaRegistrarMascota.addBtnBuscarAveListener(this);
		this.vistaRegistrarMascota.addBtnModificarAveListener(this);
		this.vistaRegistrarMascota.addBtnEliminarAveListener(this);

		//Botón regresar de VistaRegistrarMascota
		this.vistaRegistrarMascota.addBtnRegresarListener(this);

		//Botones de la vista VistaAgendarCita
		this.vistaAgendarCita.addBtnGenerarListener(this);
		this.vistaAgendarCita.addBtnBuscarListener(this);
		this.vistaAgendarCita.addBtnModificarListener(this);
		this.vistaAgendarCita.addBtnEliminarListener(this);
		this.vistaAgendarCita.addBtnRegresarListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();

		//Apartado de clientes en VistaRegCliente
		if (src == vistaRegCliente.getBtnRegistrar()) {
			registrarCliente();

		} else if (src == vistaRegCliente.getBtnBuscar()) {
			buscarCliente();

		} else if (src == vistaRegCliente.getBtnModificar()) {
			modificarCliente();

		} else if (src == vistaRegCliente.getBtnEliminar()) {
			eliminarCliente();

		} else if (src == vistaRegCliente.getBtnVolver()) {
			vistaRegCliente.limpiarCampos();
			vistaRegCliente.setVisible(false);
			controlPaneles.regresarPanelActivo();

		//Apartado de pacientes Perro en VistaRegistrarMascota
		} else if (src == vistaRegistrarMascota.getBtnGenerarPerro()) {
			registrarPerro();

		} else if (src == vistaRegistrarMascota.getBtnBuscarPerro()) {
			buscarPerro();

		} else if (src == vistaRegistrarMascota.getBtnModificarPerro()) {
			modificarPerro();

		} else if (src == vistaRegistrarMascota.getBtnEliminarPerro()) {
			eliminarMascota(vistaRegistrarMascota.getTxtBuscarIdPerro(), "Perro");

		//Apartado de pacientes Gato en VistaRegistrarMascota
		} else if (src == vistaRegistrarMascota.getBtnGenerarGato()) {
			registrarGato();

		} else if (src == vistaRegistrarMascota.getBtnBuscarGato()) {
			buscarGato();

		} else if (src == vistaRegistrarMascota.getBtnModificarGato()) {
			modificarGato();

		} else if (src == vistaRegistrarMascota.getBtnEliminarGato()) {
			eliminarMascota(vistaRegistrarMascota.getTxtBuscarIdGato(), "Gato");

		//Apartado de pacientes Ave en VistaRegistrarMascota
		} else if (src == vistaRegistrarMascota.getBtnGenerarAve()) {
			registrarAve();

		} else if (src == vistaRegistrarMascota.getBtnBuscarAve()) {
			buscarAve();

		} else if (src == vistaRegistrarMascota.getBtnModificarAve()) {
			modificarAve();

		} else if (src == vistaRegistrarMascota.getBtnEliminarAve()) {
			eliminarMascota(vistaRegistrarMascota.getTxtBuscarIdAve(), "Ave");

		} else if (src == vistaRegistrarMascota.getBtnRegresar()) {
			vistaRegistrarMascota.limpiarCamposPerro();
			vistaRegistrarMascota.limpiarCamposGato();
			vistaRegistrarMascota.limpiarCamposAve();
			vistaRegistrarMascota.setVisible(false);
			controlPaneles.regresarPanelActivo();

		//Apartado de citas en VistaAgendarCita
		} else if (src == vistaAgendarCita.getBtnGenerar()) {
			generarCita();

		} else if (src == vistaAgendarCita.getBtnBuscar()) {
			buscarCita();

		} else if (src == vistaAgendarCita.getBtnModificar()) {
			modificarCita();

		} else if (src == vistaAgendarCita.getBtnEliminar()) {
			eliminarCita();

		} else if (src == vistaAgendarCita.getBtnregresar()) {
			vistaAgendarCita.limpiarCampos();
			vistaAgendarCita.setVisible(false);
			controlPaneles.regresarPanelActivo();
		}
	}

	//Apartado para CRUD de Dueño (Cliente)
	private void registrarCliente() {
		try {
			daoUsuario.listarTodos();
			String nombres = vistaRegCliente.getTxtNombres().trim();
			String apellidos = vistaRegCliente.getTxtApellidos().trim();
			int edad = Integer.parseInt(vistaRegCliente.getTxtEdad().trim());
			String celular = vistaRegCliente.getTxtCelular().trim();
			String direccion = vistaRegCliente.getTxtDireccion().trim();

			if (nombres.isEmpty() || apellidos.isEmpty() || direccion.isEmpty()) {
				JOptionPane.showMessageDialog(vistaRegCliente, "Por favor rellene todos los campos.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			String nombreUsuario = nombres.toLowerCase().replace(" ", "") + edad;
			Dueno dueno = new Dueno(nombres, apellidos, nombreUsuario, edad, celular, direccion);

			if (daoUsuario.guardar(dueno)) {
				vistaRegCliente.setTxtIdUsuario(String.valueOf(dueno.getIdUsuario()));
				vistaRegCliente.setTxtInfoCliente(formatearInfoDueno(dueno));
				JOptionPane.showMessageDialog(vistaRegCliente,
						"Cliente registrado con éxito. ID asignado: " + dueno.getIdUsuario());
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegCliente, "La edad debe ser un número entero.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegCliente, ex.getMessage(), "Dato no válido",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarCliente() {
		try {
			int id = Integer.parseInt(vistaRegCliente.getTxtIdUsuario().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (u instanceof Dueno && u.getActivo()) {
				Dueno dueno = (Dueno) u;
				vistaRegCliente.setTxtNombres(dueno.getNombre());
				vistaRegCliente.setTxtApellidos(dueno.getApellidos());
				vistaRegCliente.setTxtEdad(String.valueOf(dueno.getEdad()));
				vistaRegCliente.setTxtCelular(dueno.getCelular());
				vistaRegCliente.setTxtDireccion(dueno.getDireccion());
				vistaRegCliente.setTxtInfoCliente(formatearInfoDueno(dueno));
			} else {
				JOptionPane.showMessageDialog(vistaRegCliente, "No se encontró un cliente activo con ese ID.", "Aviso",
						JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegCliente, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarCliente() {
		try {
			int id = Integer.parseInt(vistaRegCliente.getTxtIdUsuario().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (!(u instanceof Dueno) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegCliente, "Busque primero un cliente válido.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Dueno dueno = (Dueno) u;
			dueno.setNombre(vistaRegCliente.getTxtNombres().trim());
			dueno.setApellido(vistaRegCliente.getTxtApellidos().trim());
			dueno.setEdad(Integer.parseInt(vistaRegCliente.getTxtEdad().trim()));
			dueno.setCelular(vistaRegCliente.getTxtCelular().trim());
			dueno.setDireccion(vistaRegCliente.getTxtDireccion().trim());

			if (daoUsuario.actualizar(dueno)) {
				vistaRegCliente.setTxtInfoCliente(formatearInfoDueno(dueno));
				JOptionPane.showMessageDialog(vistaRegCliente, "Datos del cliente actualizados.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegCliente, "Verifique los campos numéricos (ID y Edad).", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegCliente, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void eliminarCliente() {
		try {
			int id = Integer.parseInt(vistaRegCliente.getTxtIdUsuario().trim());
			Usuario u = daoUsuario.buscarPorId(id);

			if (!(u instanceof Dueno) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegCliente, "No se encontró el cliente a eliminar.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int confirm = JOptionPane.showConfirmDialog(vistaRegCliente, "¿Desea dar de baja al cliente?", "Confirmar",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				u.setActivo(false);
				if (daoUsuario.actualizar(u)) {
					vistaRegCliente.limpiarCampos();
					JOptionPane.showMessageDialog(vistaRegCliente, "Cliente dado de baja del sistema.");
				}
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegCliente, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private String formatearInfoDueno(Dueno d) {
		ArrayList<Mascota> mascotas = daoMascota.listarPorDueno(d.getIdUsuario());
		StringBuilder sb = new StringBuilder();
		sb.append("ID Cliente: ").append(d.getIdUsuario()).append("\nNombre: ").append(d.getNombre()).append(" ")
				.append(d.getApellidos()).append("\nEdad: ").append(d.getEdad()).append("\nCelular: ")
				.append(d.getCelular()).append("\nDirección: ").append(d.getDireccion())
				.append("\n\n--- Mascotas Registradas ---\n");

		int activas = 0;
		for (Mascota m : mascotas) {
			if (m.isActivo()) {
				sb.append("• ID #").append(m.getIdMascota()).append(" - ").append(m.getNombre()).append(" (")
						.append(m.getClass().getSimpleName()).append(")\n");
				activas++;
			}
		}
		if (activas == 0) {
			sb.append("Sin mascotas activas registradas.");
		}
		return sb.toString();
	}

	//Apartado para CRUD de Perro
	private void registrarPerro() {
		try {
			daoMascota.listarTodos();
			String nombre = vistaRegistrarMascota.getTxtNombrePerro().trim();
			String raza = vistaRegistrarMascota.getTxtRazaPerro().trim();
			int edad = Integer.parseInt(vistaRegistrarMascota.getTxtEdadPerro().trim());
			double peso = Double.parseDouble(vistaRegistrarMascota.getTxtPesoPerro().trim());
			double temp = Double.parseDouble(vistaRegistrarMascota.getTxtTempPerro().trim());
			int idDueno = Integer.parseInt(vistaRegistrarMascota.getTxtIdDuenoPerro().trim());
			String sexo = vistaRegistrarMascota.getCmbSexoPerro();
			String estTexto = vistaRegistrarMascota.getCmbEsterilizadoPerro();
			String agresividad = vistaRegistrarMascota.getTxtAgresividadPerro().trim();
			String antiTexto = vistaRegistrarMascota.getCmbAntirrabicaPerro();
			String obs = vistaRegistrarMascota.getTxtObsPerro().trim();

			if (nombre.isEmpty() || raza.isEmpty() || agresividad.isEmpty() || sexo.equals("Seleccionar")
					|| estTexto.equals("Seleccionar") || antiTexto.equals("Seleccionar")) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Complete todos los campos obligatorios.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Usuario u = daoUsuario.buscarPorId(idDueno);
			if (!(u instanceof Dueno) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No existe un dueño activo con el ID: " + idDueno,
						"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			boolean esterilizado = estTexto.equals("Sí");
			boolean antirrabica = antiTexto.equals("Sí");

			Perro perro = new Perro(nombre, raza, edad, peso, temp, idDueno, obs, esterilizado, sexo, agresividad,
					antirrabica);

			if (daoMascota.guardar(perro)) {
				((Dueno) u).addPerro(perro);
				vistaRegistrarMascota.setTxtBuscarIdPerro(String.valueOf(perro.getIdMascota()));
				vistaRegistrarMascota.setTxtExpedientePerro(generarTextoExpediente(perro, (Dueno) u));
				JOptionPane.showMessageDialog(vistaRegistrarMascota,
						"Perro registrado. ID Paciente: " + perro.getIdMascota());
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Edad, Peso, Temperatura e ID Dueño deben ser números.",
					"Error", JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarPerro() {
		try {
			int id = Integer.parseInt(vistaRegistrarMascota.getTxtBuscarIdPerro().trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (m instanceof Perro && m.isActivo()) {
				Perro p = (Perro) m;
				vistaRegistrarMascota.setTxtNombrePerro(p.getNombre());
				vistaRegistrarMascota.setTxtRazaPerro(p.getRaza());
				vistaRegistrarMascota.setTxtEdadPerro(String.valueOf(p.getEdad()));
				vistaRegistrarMascota.setTxtPesoPerro(String.valueOf(p.getPeso()));
				vistaRegistrarMascota.setTxtTempPerro(String.valueOf(p.getTemperatura()));
				vistaRegistrarMascota.setTxtIdDuenoPerro(String.valueOf(p.getIdDueno()));
				vistaRegistrarMascota.setCmbSexoPerro(p.getSexo());
				vistaRegistrarMascota.setCmbEsterilizadoPerro(p.isEsterilizado() ? "Sí" : "No");
				vistaRegistrarMascota.setTxtAgresividadPerro(p.getNvlAgresividad());
				vistaRegistrarMascota.setCmbAntirrabicaPerro(p.getVacunaAntirrabicaAlDia() ? "Sí" : "No");
				vistaRegistrarMascota.setTxtObsPerro(p.getObservaciones());

				Usuario u = daoUsuario.buscarPorId(p.getIdDueno());
				Dueno d = (u instanceof Dueno) ? (Dueno) u : null;
				vistaRegistrarMascota.setTxtExpedientePerro(generarTextoExpediente(p, d));
			} else {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No se encontró un perro activo con ese ID.",
						"Aviso", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Ingrese un ID de mascota válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarPerro() {
		try {
			int id = Integer.parseInt(vistaRegistrarMascota.getTxtBuscarIdPerro().trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (!(m instanceof Perro) || !m.isActivo()) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Busque primero un perro válido.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Perro p = (Perro) m;
			p.setNombre(vistaRegistrarMascota.getTxtNombrePerro().trim());
			p.setRaza(vistaRegistrarMascota.getTxtRazaPerro().trim());
			p.setEdad(Integer.parseInt(vistaRegistrarMascota.getTxtEdadPerro().trim()));
			p.setPeso(Double.parseDouble(vistaRegistrarMascota.getTxtPesoPerro().trim()));
			p.setTemperatura(Double.parseDouble(vistaRegistrarMascota.getTxtTempPerro().trim()));
			p.setSexo(vistaRegistrarMascota.getCmbSexoPerro());
			p.setEsterilizado(vistaRegistrarMascota.getCmbEsterilizadoPerro().equals("Sí"));
			p.setNvlAgresividad(vistaRegistrarMascota.getTxtAgresividadPerro().trim());
			p.setVacunaAntirrabicaAlDia(vistaRegistrarMascota.getCmbAntirrabicaPerro().equals("Sí"));
			p.setObservaciones(vistaRegistrarMascota.getTxtObsPerro().trim());

			if (daoMascota.actualizar(p)) {
				Usuario u = daoUsuario.buscarPorId(p.getIdDueno());
				Dueno d = (u instanceof Dueno) ? (Dueno) u : null;
				vistaRegistrarMascota.setTxtExpedientePerro(generarTextoExpediente(p, d));
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Expediente del perro actualizado.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Verifique los campos numéricos.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	//Apartado para CRUD de Gato
	private void registrarGato() {
		try {
			daoMascota.listarTodos();
			String nombre = vistaRegistrarMascota.getTxtNombreGato().trim();
			String raza = vistaRegistrarMascota.getTxtRazaGato().trim();
			int edad = Integer.parseInt(vistaRegistrarMascota.getTxtEdadGato().trim());
			double peso = Double.parseDouble(vistaRegistrarMascota.getTxtPesoGato().trim());
			double temp = Double.parseDouble(vistaRegistrarMascota.getTxtTempGato().trim());
			int idDueno = Integer.parseInt(vistaRegistrarMascota.getTxtIdDuenoGato().trim());
			String sexo = vistaRegistrarMascota.getCmbSexoGato();
			String estTexto = vistaRegistrarMascota.getCmbEsterilizadoGato();
			String callTexto = vistaRegistrarMascota.getCmbCallejeroGato();
			String tripleTexto = vistaRegistrarMascota.getCmbTripleFelinaGato();
			int dosis = Integer.parseInt(vistaRegistrarMascota.getTxtDosisTripleGato().trim());
			String leucemiaTexto = vistaRegistrarMascota.getCmbLeucemiaGato();
			String obs = vistaRegistrarMascota.getTxtObsGato().trim();

			if (nombre.isEmpty() || raza.isEmpty() || sexo.equals("Seleccionar") || estTexto.equals("Seleccionar")
					|| callTexto.equals("Seleccionar") || tripleTexto.equals("Seleccionar")
					|| leucemiaTexto.equals("Seleccionar")) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Complete todos los campos obligatorios.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Usuario u = daoUsuario.buscarPorId(idDueno);
			if (!(u instanceof Dueno) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No existe un dueño activo con el ID: " + idDueno,
						"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			boolean esterilizado = estTexto.equals("Sí");
			boolean callejero = callTexto.equals("Sí");
			boolean tripleFelina = tripleTexto.equals("Sí");
			boolean testLeucemia = leucemiaTexto.equals("Positivo");

			Gato gato = new Gato(nombre, raza, edad, peso, temp, idDueno, obs, esterilizado, sexo, callejero,
					tripleFelina, dosis, testLeucemia);

			if (daoMascota.guardar(gato)) {
				((Dueno) u).addGato(gato);
				vistaRegistrarMascota.setTxtBuscarIdGato(String.valueOf(gato.getIdMascota()));
				vistaRegistrarMascota.setTxtExpedienteGato(generarTextoExpediente(gato, (Dueno) u));
				JOptionPane.showMessageDialog(vistaRegistrarMascota,
						"Gato registrado. ID Paciente: " + gato.getIdMascota());
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota,
					"Edad, Peso, Temperatura, ID Dueño y Dosis deben ser números.", "Error", JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarGato() {
		try {
			int id = Integer.parseInt(vistaRegistrarMascota.getTxtBuscarIdGato().trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (m instanceof Gato && m.isActivo()) {
				Gato g = (Gato) m;
				vistaRegistrarMascota.setTxtNombreGato(g.getNombre());
				vistaRegistrarMascota.setTxtRazaGato(g.getRaza());
				vistaRegistrarMascota.setTxtEdadGato(String.valueOf(g.getEdad()));
				vistaRegistrarMascota.setTxtPesoGato(String.valueOf(g.getPeso()));
				vistaRegistrarMascota.setTxtTempGato(String.valueOf(g.getTemperatura()));
				vistaRegistrarMascota.setTxtIdDuenoGato(String.valueOf(g.getIdDueno()));
				vistaRegistrarMascota.setCmbSexoGato(g.getSexo());
				vistaRegistrarMascota.setCmbEsterilizadoGato(g.isEsterilizado() ? "Sí" : "No");
				vistaRegistrarMascota.setCmbCallejeroGato(g.getIsCallejero() ? "Sí" : "No");
				vistaRegistrarMascota.setCmbTripleFelinaGato(g.getVacunaTripleFelina() ? "Sí" : "No");
				vistaRegistrarMascota.setTxtDosisTripleGato(String.valueOf(g.getVacunaTripleFelinaActual()));
				vistaRegistrarMascota.setCmbLeucemiaGato(g.getTestLeucemiaFelina() ? "Positivo" : "Negativo");
				vistaRegistrarMascota.setTxtObsGato(g.getObservaciones());

				Usuario u = daoUsuario.buscarPorId(g.getIdDueno());
				Dueno d = (u instanceof Dueno) ? (Dueno) u : null;
				vistaRegistrarMascota.setTxtExpedienteGato(generarTextoExpediente(g, d));
			} else {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No se encontró un gato activo con ese ID.",
						"Aviso", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Ingrese un ID de mascota válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarGato() {
		try {
			int id = Integer.parseInt(vistaRegistrarMascota.getTxtBuscarIdGato().trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (!(m instanceof Gato) || !m.isActivo()) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Busque primero un gato válido.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Gato g = (Gato) m;
			g.setNombre(vistaRegistrarMascota.getTxtNombreGato().trim());
			g.setRaza(vistaRegistrarMascota.getTxtRazaGato().trim());
			g.setEdad(Integer.parseInt(vistaRegistrarMascota.getTxtEdadGato().trim()));
			g.setPeso(Double.parseDouble(vistaRegistrarMascota.getTxtPesoGato().trim()));
			g.setTemperatura(Double.parseDouble(vistaRegistrarMascota.getTxtTempGato().trim()));
			g.setSexo(vistaRegistrarMascota.getCmbSexoGato());
			g.setEsterilizado(vistaRegistrarMascota.getCmbEsterilizadoGato().equals("Sí"));
			g.setCallejero(vistaRegistrarMascota.getCmbCallejeroGato().equals("Sí"));
			g.setVacunaTripleFelina(vistaRegistrarMascota.getCmbTripleFelinaGato().equals("Sí"));
			g.setVacunaTripleFelinaActual(Integer.parseInt(vistaRegistrarMascota.getTxtDosisTripleGato().trim()));
			g.setTestLeucemiaFelina(vistaRegistrarMascota.getCmbLeucemiaGato().equals("Positivo"));
			g.setObservaciones(vistaRegistrarMascota.getTxtObsGato().trim());

			if (daoMascota.actualizar(g)) {
				Usuario u = daoUsuario.buscarPorId(g.getIdDueno());
				Dueno d = (u instanceof Dueno) ? (Dueno) u : null;
				vistaRegistrarMascota.setTxtExpedienteGato(generarTextoExpediente(g, d));
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Expediente del gato actualizado.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Verifique los campos numéricos.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	//Apartado para CRUD de Ave
	private void registrarAve() {
		try {
			daoMascota.listarTodos();
			String nombre = vistaRegistrarMascota.getTxtNombreAve().trim();
			String raza = vistaRegistrarMascota.getTxtRazaAve().trim();
			int edad = Integer.parseInt(vistaRegistrarMascota.getTxtEdadAve().trim());
			double peso = Double.parseDouble(vistaRegistrarMascota.getTxtPesoAve().trim());
			double temp = Double.parseDouble(vistaRegistrarMascota.getTxtTempAve().trim());
			int idDueno = Integer.parseInt(vistaRegistrarMascota.getTxtIdDuenoAve().trim());
			String sexo = vistaRegistrarMascota.getCmbSexoAve();
			String estTexto = vistaRegistrarMascota.getCmbEsterilizadoAve();
			double envergadura = Double.parseDouble(vistaRegistrarMascota.getTxtEnvergaduraAve().trim());
			String plumajeTexto = vistaRegistrarMascota.getCmbPlumajeAve();
			String obs = vistaRegistrarMascota.getTxtObsAve().trim();

			if (nombre.isEmpty() || raza.isEmpty() || sexo.equals("Seleccionar") || estTexto.equals("Seleccionar")
					|| plumajeTexto.equals("Seleccionar")) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Complete todos los campos obligatorios.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Usuario u = daoUsuario.buscarPorId(idDueno);
			if (!(u instanceof Dueno) || !u.getActivo()) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No existe un dueño activo con el ID: " + idDueno,
						"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			int opcionPlumaje = plumajeTexto.equals("Normal") ? 0 : (plumajeTexto.equals("Opaco") ? 1 : 2);
			boolean esterilizado = estTexto.equals("Sí");

			Ave ave = new Ave(nombre, raza, edad, peso, temp, idDueno, obs, esterilizado, sexo, envergadura,
					opcionPlumaje);

			if (daoMascota.guardar(ave)) {
				((Dueno) u).addAve(ave);
				vistaRegistrarMascota.setTxtBuscarIdAve(String.valueOf(ave.getIdMascota()));
				vistaRegistrarMascota.setTxtExpedienteAve(generarTextoExpediente(ave, (Dueno) u));
				JOptionPane.showMessageDialog(vistaRegistrarMascota,
						"Ave registrada. ID Paciente: " + ave.getIdMascota());
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota,
					"Edad, Peso, Temperatura, ID Dueño y Envergadura deben ser números.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarAve() {
		try {
			int id = Integer.parseInt(vistaRegistrarMascota.getTxtBuscarIdAve().trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (m instanceof Ave && m.isActivo()) {
				Ave a = (Ave) m;
				vistaRegistrarMascota.setTxtNombreAve(a.getNombre());
				vistaRegistrarMascota.setTxtRazaAve(a.getRaza());
				vistaRegistrarMascota.setTxtEdadAve(String.valueOf(a.getEdad()));
				vistaRegistrarMascota.setTxtPesoAve(String.valueOf(a.getPeso()));
				vistaRegistrarMascota.setTxtTempAve(String.valueOf(a.getTemperatura()));
				vistaRegistrarMascota.setTxtIdDuenoAve(String.valueOf(a.getIdDueno()));
				vistaRegistrarMascota.setCmbSexoAve(a.getSexo());
				vistaRegistrarMascota.setCmbEsterilizadoAve(a.isEsterilizado() ? "Sí" : "No");
				vistaRegistrarMascota.setTxtEnvergaduraAve(String.valueOf(a.getEnvergaduraCm()));
				vistaRegistrarMascota.setCmbPlumajeAve(a.getEstadoPlumaje());
				vistaRegistrarMascota.setTxtObsAve(a.getObservaciones());

				Usuario u = daoUsuario.buscarPorId(a.getIdDueno());
				Dueno d = (u instanceof Dueno) ? (Dueno) u : null;
				vistaRegistrarMascota.setTxtExpedienteAve(generarTextoExpediente(a, d));
			} else {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No se encontró un ave activa con ese ID.", "Aviso",
						JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Ingrese un ID de mascota válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarAve() {
		try {
			int id = Integer.parseInt(vistaRegistrarMascota.getTxtBuscarIdAve().trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (!(m instanceof Ave) || !m.isActivo()) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Busque primero un ave válida.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Ave a = (Ave) m;
			a.setNombre(vistaRegistrarMascota.getTxtNombreAve().trim());
			a.setRaza(vistaRegistrarMascota.getTxtRazaAve().trim());
			a.setEdad(Integer.parseInt(vistaRegistrarMascota.getTxtEdadAve().trim()));
			a.setPeso(Double.parseDouble(vistaRegistrarMascota.getTxtPesoAve().trim()));
			a.setTemperatura(Double.parseDouble(vistaRegistrarMascota.getTxtTempAve().trim()));
			a.setSexo(vistaRegistrarMascota.getCmbSexoAve());
			a.setEsterilizado(vistaRegistrarMascota.getCmbEsterilizadoAve().equals("Sí"));
			a.setEnvergaduraCm(Double.parseDouble(vistaRegistrarMascota.getTxtEnvergaduraAve().trim()));
			a.setEstadoPlumajeTexto(vistaRegistrarMascota.getCmbPlumajeAve());
			a.setObservaciones(vistaRegistrarMascota.getTxtObsAve().trim());

			if (daoMascota.actualizar(a)) {
				Usuario u = daoUsuario.buscarPorId(a.getIdDueno());
				Dueno d = (u instanceof Dueno) ? (Dueno) u : null;
				vistaRegistrarMascota.setTxtExpedienteAve(generarTextoExpediente(a, d));
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "Expediente del ave actualizado.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Verifique los campos numéricos.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	//Apartado para dar de baja lógica a cualquier mascota
	private void eliminarMascota(String idTexto, String especie) {
		try {
			int id = Integer.parseInt(idTexto.trim());
			Mascota m = daoMascota.buscarPorId(id);

			if (m == null || !m.isActivo() || !m.getClass().getSimpleName().equals(especie)) {
				JOptionPane.showMessageDialog(vistaRegistrarMascota, "No se encontró el paciente a eliminar.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int confirm = JOptionPane.showConfirmDialog(vistaRegistrarMascota,
					"¿Desea dar de baja el expediente de " + m.getNombre() + "?", "Confirmar",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				m.setActivo(false);
				if (daoMascota.actualizar(m)) {
					if (especie.equals("Perro")) {
						vistaRegistrarMascota.limpiarCamposPerro();
					} else if (especie.equals("Gato")) {
						vistaRegistrarMascota.limpiarCamposGato();
					} else {
						vistaRegistrarMascota.limpiarCamposAve();
					}
					JOptionPane.showMessageDialog(vistaRegistrarMascota, "Expediente dado de baja.");
				}
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaRegistrarMascota, "Ingrese un ID numérico válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	//Apartado para formatear el expediente clínico con polimorfismo
	private String generarTextoExpediente(Mascota m, Dueno d) {
		StringBuilder sb = new StringBuilder();
		sb.append("=== EXPEDIENTE CLÍNICO ===\n");
		sb.append("ID Paciente: ").append(m.getIdMascota()).append("\n");
		sb.append("Especie: ").append(m.getClass().getSimpleName()).append("\n");
		sb.append("Nombre: ").append(m.getNombre()).append("\n");
		sb.append("Raza: ").append(m.getRaza()).append("\n");
		sb.append("Edad: ").append(m.getEdad()).append(" años | Sexo: ").append(m.getSexo()).append("\n");
		sb.append("Peso: ").append(m.getPeso()).append(" kg | Temp: ").append(m.getTemperatura()).append(" °C\n");
		sb.append("Esterilizado: ").append(m.isEsterilizado() ? "Sí" : "No").append("\n");
		sb.append("Vacunas al día: ").append(m.verificarVacunasAlDia() ? "Sí (Vigente)" : "No / Requiere refuerzo")
				.append("\n");

		if (d != null) {
			sb.append("Dueño: ").append(d.getNombre()).append(" ").append(d.getApellidos()).append(" (ID: ")
					.append(d.getIdUsuario()).append(")\n");
		} else {
			sb.append("ID Dueño: ").append(m.getIdDueno()).append("\n");
		}

		if (m instanceof Perro) {
			Perro p = (Perro) m;
			sb.append("Nivel de agresividad: ").append(p.getNvlAgresividad()).append("\n");
			sb.append("Antirrábica al día: ").append(p.getVacunaAntirrabicaAlDia() ? "Sí" : "No").append("\n");
		} else if (m instanceof Gato) {
			Gato g = (Gato) m;
			sb.append("Callejero: ").append(g.getIsCallejero() ? "Sí" : "No").append("\n");
			sb.append("Triple felina: ").append(g.getVacunaTripleFelina() ? "Completa" : "Incompleta").append(" (")
					.append(g.getVacunaTripleFelinaActual()).append(" dosis)\n");
			sb.append("Test leucemia: ").append(g.getTestLeucemiaFelina() ? "Positivo" : "Negativo").append("\n");
		} else if (m instanceof Ave) {
			Ave a = (Ave) m;
			sb.append("Envergadura: ").append(a.getEnvergaduraCm()).append(" cm\n");
			sb.append("Estado del plumaje: ").append(a.getEstadoPlumaje()).append("\n");
		}

		sb.append("\nObservaciones:\n").append(m.getObservaciones()).append("\n");

		ArrayList<Cita> historial = daoCita.listarPorPaciente(m.getIdMascota());
		sb.append("\n--- Historial de Citas (").append(historial.size()).append(") ---\n");
		for (Cita c : historial) {
			sb.append("• ").append(c.toString()).append("\n");
		}
		return sb.toString();
	}

	//Apartado para CRUD de Citas y cálculo de tarifas
	private double calcularTarifa(Mascota m, String motivo) {
		double base = 250.0;
		if (motivo.equals("Cirugía")) {
			base = 1200.0;
		} else if (motivo.equals("Baño")) {
			base = 180.0;
		}

		if (m instanceof Perro) {
			return base + 50.0;
		} else if (m instanceof Gato) {
			return base + 30.0;
		} else {
			return base + 40.0;
		}
	}

	private void generarCita() {
		try {
			daoCita.listarTodos();
			int dia = Integer.parseInt(vistaAgendarCita.getTxtDia().trim());
			int mes = Integer.parseInt(vistaAgendarCita.getTxtMes().trim());
			int anio = Integer.parseInt(vistaAgendarCita.getTxtAnio().trim());
			int idPaciente = Integer.parseInt(vistaAgendarCita.getTxtIdPaciente().trim());
			int idMedico = Integer.parseInt(vistaAgendarCita.getTxtIdMedico().trim());
			String motivo = vistaAgendarCita.getCmbMotivo();

			if (motivo.equals("Seleccione")) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "Seleccione un motivo para la cita.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Mascota paciente = daoMascota.buscarPorId(idPaciente);
			if (paciente == null || !paciente.isActivo()) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "No existe un paciente activo con ID: " + idPaciente,
						"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Usuario uMed = daoUsuario.buscarPorId(idMedico);
			if (!(uMed instanceof Medico) || !uMed.getActivo()) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "No existe un médico activo con ID: " + idMedico,
						"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Medico medico = (Medico) uMed;
			if (motivo.equals("Cirugía") && !medico.isCirujano()) {
				JOptionPane.showMessageDialog(vistaAgendarCita,
						"El médico seleccionado no es cirujano y no puede atender cirugías.", "Regla clínica",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			String horaActual = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
			double tarifa = calcularTarifa(paciente, motivo);
			Cita cita = new Cita(dia, mes, anio, horaActual, idPaciente, idMedico, motivo, tarifa);

			if (daoCita.guardar(cita)) {
				medico.agendarCita(cita);
				if (paciente instanceof Perro && motivo.equals("Consulta")) {
					Perro perro = (Perro) paciente;
					perro.setVacunaAntirrabicaAlDia(cita);
					daoMascota.actualizar(perro);
				}

				vistaAgendarCita.setTxtFolio(String.valueOf(cita.getFolio()));
				vistaAgendarCita.setTxtInfoCita(formatearDetalleCita(cita, paciente, medico));
				JOptionPane.showMessageDialog(vistaAgendarCita,
						"Cita agendada con éxito. Folio: " + cita.getFolio());
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaAgendarCita, "Día, Mes, Año, ID Paciente e ID Médico deben ser números.",
					"Error", JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaAgendarCita, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void buscarCita() {
		try {
			int folio = Integer.parseInt(vistaAgendarCita.getTxtFolio().trim());
			Cita c = daoCita.buscarPorId(folio);

			if (c != null) {
				vistaAgendarCita.setTxtDia(String.valueOf(c.getDia()));
				vistaAgendarCita.setTxtMes(String.valueOf(c.getMes()));
				vistaAgendarCita.setTxtAnio(String.valueOf(c.getAnio()));
				vistaAgendarCita.setTxtIdPaciente(String.valueOf(c.getPacienteId()));
				vistaAgendarCita.setTxtIdMedico(String.valueOf(c.getMedicoId()));
				vistaAgendarCita.setCmbMotivo(c.getMotivo());

				Mascota paciente = daoMascota.buscarPorId(c.getPacienteId());
				Usuario uMed = daoUsuario.buscarPorId(c.getMedicoId());
				Medico medico = (uMed instanceof Medico) ? (Medico) uMed : null;
				vistaAgendarCita.setTxtInfoCita(formatearDetalleCita(c, paciente, medico));
			} else {
				JOptionPane.showMessageDialog(vistaAgendarCita, "No se encontró ninguna cita con el folio: " + folio,
						"Aviso", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaAgendarCita, "Ingrese un número de folio válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void modificarCita() {
		try {
			int folio = Integer.parseInt(vistaAgendarCita.getTxtFolio().trim());
			Cita c = daoCita.buscarPorId(folio);

			if (c == null) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "Busque primero una cita válida por folio.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int dia = Integer.parseInt(vistaAgendarCita.getTxtDia().trim());
			int mes = Integer.parseInt(vistaAgendarCita.getTxtMes().trim());
			int anio = Integer.parseInt(vistaAgendarCita.getTxtAnio().trim());
			int idPaciente = Integer.parseInt(vistaAgendarCita.getTxtIdPaciente().trim());
			int idMedico = Integer.parseInt(vistaAgendarCita.getTxtIdMedico().trim());
			String motivo = vistaAgendarCita.getCmbMotivo();

			if (motivo.equals("Seleccione")) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "Seleccione un motivo válido.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Mascota paciente = daoMascota.buscarPorId(idPaciente);
			Usuario uMed = daoUsuario.buscarPorId(idMedico);
			if (paciente == null || !paciente.isActivo() || !(uMed instanceof Medico) || !uMed.getActivo()) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "Verifique que el paciente y el médico estén activos.",
						"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			Medico medico = (Medico) uMed;
			if (motivo.equals("Cirugía") && !medico.isCirujano()) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "El médico seleccionado no es cirujano.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			c.setDia(dia);
			c.setMes(mes);
			c.setAnio(anio);
			c.setPacienteId(idPaciente);
			c.setMedicoId(idMedico);
			c.setMotivo(motivo);
			c.setTarifa(calcularTarifa(paciente, motivo));

			if (daoCita.actualizar(c)) {
				vistaAgendarCita.setTxtInfoCita(formatearDetalleCita(c, paciente, medico));
				JOptionPane.showMessageDialog(vistaAgendarCita, "Cita actualizada correctamente.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaAgendarCita, "Verifique los campos numéricos.", "Error",
					JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException ex) {
			JOptionPane.showMessageDialog(vistaAgendarCita, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void eliminarCita() {
		try {
			int folio = Integer.parseInt(vistaAgendarCita.getTxtFolio().trim());
			Cita c = daoCita.buscarPorId(folio);

			if (c == null) {
				JOptionPane.showMessageDialog(vistaAgendarCita, "No se encontró la cita a eliminar.", "Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int confirm = JOptionPane.showConfirmDialog(vistaAgendarCita,
					"¿Desea cancelar y eliminar la cita con folio #" + folio + "?", "Confirmar",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				if (daoCita.eliminar(folio)) {
					vistaAgendarCita.limpiarCampos();
					JOptionPane.showMessageDialog(vistaAgendarCita, "Cita eliminada del sistema.");
				}
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(vistaAgendarCita, "Ingrese un número de folio válido.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private String formatearDetalleCita(Cita c, Mascota paciente, Medico medico) {
		String nomPaciente = (paciente != null) ? paciente.getNombre() + " (" + paciente.getClass().getSimpleName() + ")"
				: "ID " + c.getPacienteId();
		String nomMedico = (medico != null) ? "Dr(a). " + medico.getNombre() + " " + medico.getApellidos()
				: "ID " + c.getMedicoId();

		return "=== COMPROBANTE DE CITA ===\n" + "Folio: #" + c.getFolio() + "\n" + "Fecha: " + c.getDia() + "/"
				+ c.getMes() + "/" + c.getAnio() + "\n" + "Hora registro: " + c.getHora() + "\n" + "Paciente: "
				+ nomPaciente + "\n" + "Médico asignado: " + nomMedico + "\n" + "Motivo: " + c.getMotivo() + "\n"
				+ "Tarifa calculada: $" + c.getTarifa() + "\n" + "Estado de pago: "
				+ (c.isPagada() ? "Pagada" : "Pendiente");
	}
}