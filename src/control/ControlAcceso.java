package control;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import modelo.*;
import vista.*;
import dao.*;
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
		
		//=====================================
		//APARTADO PARA LA VISTA DEL REGISTRO DE MÉDICOS
		//====================================
		
		//Botón de guardar los datos (Usuario nuevo)
		if(e.getSource() == this.registroMedico.getBtnGuardarDatos()) {
			
			
			try {
				String nombre = this.registroMedico.getTxtNombreMed();
				String apellido = this.registroMedico.getTxtApellidosMed();
				String nombreUsuario = this.registroMedico.getTxtNombreUsuarioMed();
				int edad = Integer.parseInt(this.registroMedico.getTxtEdadMed());
				String celular = this.registroMedico.getTxtCelularMed();
				String direccion = this.registroMedico.getTxtDireccionMed();
				String especialidad = this.registroMedico.getTxtEspecialidadMed();
				String contrasena = this.registroMedico.getTxtContrasenaMed();
				String horario = this.registroMedico.getTxtHorarioMed();
				boolean isCirujano = this.registroMedico.isChkCirujanoMed();
				
				Medico medico = new Medico(nombre, apellido, nombreUsuario, edad,celular,direccion,especialidad,contrasena,horario,isCirujano);
				
				DAOUsuario u = new DAOUsuario();
				
		        if (u.guardar(medico)) {
		        	//Mensaje de confirmación en el apartado de la derecha.
		            this.registroMedico.setTxtInfoMed("Médico registrado con éxito:\nID: " + medico.getIdUsuario()
		                    + "\nNombre: " + medico.getNombre() + " " + medico.getApellidos()
		                    + "\nEspecialidad: " + medico.getEspecialidad());
		            JOptionPane.showMessageDialog(null, "Médico registrado. Su ID de acceso es: " + medico.getIdUsuario());
		        } else {
		            JOptionPane.showMessageDialog(null, "No se pudo guardar el médico.", "Error", JOptionPane.ERROR_MESSAGE);
		        }	
			}catch(NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "La edad debe ser un número entero.", "Error de formato", JOptionPane.ERROR_MESSAGE);
			}catch(IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(null,ex.getMessage(),"Intente de nuevo.", JOptionPane.ERROR_MESSAGE);
			}
			
			// Botón de buscar datos
			if (e.getSource() == this.registroMedico.getBtnBuscar()) {
			    try {
			        int idUsuario = Integer.parseInt(this.registroMedico.getTxtIdMed());

			        DAOUsuario dao = new DAOUsuario();
			        Usuario encontrado = dao.buscarPorId(idUsuario);
			        
			        //El sistema debe devolver los elementos del usuario si lo que encuentra está
			        if (encontrado instanceof Medico && encontrado.getActivo()) {
			            Medico medico = (Medico) encontrado;

			            this.registroMedico.setTxtNombreMed(medico.getNombre());
			            this.registroMedico.setTxtApellidosMed(medico.getApellidos());
			            this.registroMedico.setTxtNombreUsuarioMed(medico.getNombreUsuario());
			            this.registroMedico.setTxtEdadMed(String.valueOf(medico.getEdad()));
			            this.registroMedico.setTxtCelularMed(medico.getCelular());
			            this.registroMedico.setTxtDireccionMed(medico.getDireccion());
			            this.registroMedico.setTxtEspecialidadMed(medico.getEspecialidad());
			            this.registroMedico.setTxtContrasenaMed(medico.getContrasena());
			            this.registroMedico.setTxtHorarioMed(medico.getHorario());
			            this.registroMedico.setChkCirujanoMed(medico.isCirujano());

			            this.registroMedico.setTxtInfoMed("Médico encontrado:\nID: " + medico.getIdUsuario()
			                    + "\nNombre: " + medico.getNombre() + " " + medico.getApellidos()
			                    + "\nEspecialidad: " + medico.getEspecialidad()
			                    + "\nEstado: " + medico.getEstado());
			        } else {
			            JOptionPane.showMessageDialog(null, "No se encontró ningún médico activo con ese ID.",
			                    "Sin resultados", JOptionPane.WARNING_MESSAGE);
			            this.registroMedico.limpiarCampos();
			        }
			    } catch (NumberFormatException ex) {
			        JOptionPane.showMessageDialog(null, "Ingresa un ID numérico válido.",
			                "Error de formato", JOptionPane.ERROR_MESSAGE);
			    }
			}
		}
		

		
	}

}
