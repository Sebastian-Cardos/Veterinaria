package modelo;

public class Empleado extends Usuario{
	private String estado;
	private String contrasena;
	private String horario;
	public Empleado(String nombre, String apellidos, String nombreUsuario, int edad, String celular, String direccion, String contrasena, String horario) {
		super(nombre, apellidos, nombreUsuario, edad, celular, direccion);
		setContrasena(contrasena);
		this.estado = "En turno";
		setHorario(horario);
	}
	public String getEstado() {
		return this.estado;
	}
	public void setEstado(int estado) {
		switch(estado) {
		case 0:
			this.estado = "En turno";
			break;
		case 1:
			this.estado = "En servicio";
			break;
		case 2:
			this.estado = "Día libre";
			break;
		default:
			throw new IllegalArgumentException("Dato no válido. Intente de nuevo");
		}
	}
	
	public String getContrasena(){
		return contrasena;
	}
	
	public String getHorario() {
		return this.horario;
	}
	
	public void setContrasena(String contrasena) {
		if(contrasena == null) {
			throw new IllegalArgumentException("Error. La contraseña no puede estar vacía");
		}
		this.contrasena = contrasena;
	}

	public void setHorario(String horario) {
		if(horario == null) {
			throw new IllegalArgumentException("Error. Por favor rellene el campo.");
		}
		this.horario = horario;
	}
	
	public boolean estaEnTurno() { //Va a servir para la vista de empleado. No quitar.
		return this.estado.equals("En turno") || this.estado.equals("En servicio");
	}
	
	//setter para que el DAO lo pueda convertir en texto
	public void setEstadoTexto(String estado) {
    if (estado != null && (estado.equals("En turno") || estado.equals("En servicio") || estado.equals("Día libre"))) {
        this.estado = estado;
        
    }else {
    	throw new IllegalArgumentException("Estado no válido.");
    	
    	}
	}

}
