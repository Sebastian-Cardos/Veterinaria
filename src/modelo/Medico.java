package modelo;
import java.util.ArrayList;
public class Medico extends Empleado {
	private String especialidad;
	private boolean cirujano;
	private ArrayList<Cita> citas;
	public Medico(String nombre, String apellidos, String nombreUsuario, int edad, String celular, String direccion, String contrasena, String horario, String especialidad, boolean cirujano) {
		super(nombre, apellidos, nombreUsuario, edad, celular, direccion, contrasena, horario);
		this.especialidad = especialidad;
		this.cirujano = cirujano;
		this.citas = new ArrayList<>();
		
	}
	
	public void agendarCita(Cita cita){
		this.citas.add(cita);
	}
	
	public ArrayList<Cita> getCitas(){
		return this.citas;
	}

	public String getEspecialidad(){
		return especialidad;
	}

	public boolean isCirujano(){
		return cirujano;
	}
	
	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
	
	public void setIsCirujano(boolean cirujano) {
		this.cirujano = cirujano;
	}
}
