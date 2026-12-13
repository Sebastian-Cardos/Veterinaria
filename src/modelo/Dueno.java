package modelo;
import java.util.ArrayList;
public class Dueno extends Usuario{
	private int cantPets = 0; //¿Cuántas mascotas tiene el dueño?
	private ArrayList<Perro> perros;
	private ArrayList<Gato> gatos;
	private ArrayList<Ave> aves;
	
	public Dueno(String nombre, String apellidos, String nombreUsuario, int edad, String celular, String direccion) {
		super(nombre, apellidos, nombreUsuario, edad, celular, direccion);
		
		this.perros = new ArrayList<>();
		this.gatos = new ArrayList<>();
		this.aves = new ArrayList<>();
	}
	
	public void addPerro(Perro perro) {
		this.cantPets++;
		this.perros.add(perro);
		
	}
	
	public ArrayList<Perro> getPerros(){
		return this.perros;
	}
	
	public void addGato(Gato gato) {
		this.cantPets++;
		this.gatos.add(gato);
	}
	
	public ArrayList<Gato> getGatos(){
		return this.gatos;
	}
	
	public void addAve(Ave ave) {
		this.cantPets++;
		this.aves.add(ave);
	}
	
	public ArrayList<Ave> getAves(){
		return this.aves;
	}

	public int getCantPets() {
		return cantPets;
	}
	
}
