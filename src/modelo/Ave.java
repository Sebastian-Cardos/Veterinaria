package modelo;

public class Ave extends Mascota {
    private int envergaduraCM;
    private String estadoPlumaje;

    public Ave(String nombre, String raza, int edad, double peso, double temperatura, String observaciones,
    boolean esterilzado, String sexo) {
    	
        super(nombre, raza, edad, peso, temperatura, observaciones, esterilzado, sexo);
    }


    public void setEstadoPlumaje(int estado) {
    	
    	switch (estado) {
    	case 1:
    		this.estadoPlumaje = "Normal";
    		break;
    	case 2:
    		this.estadoPlumaje = "Opaco";
    		break;
    	case 3:
    		this.estadoPlumaje = "Faltante";
    		break;
    	default: 
    		throw new IllegalArgumentException("Dato no válido. Intente de nuevo");
    	}
    }
    public String getEstadoPlumaje() {
        return this.estadoPlumaje;
    }
    
    //@SuppressWarnings("unused")
	public void setEnvergaduraCM(int centimetros) { 
    	if(centimetros <= 0) {
    		throw new IllegalArgumentException("Error. La envergadura debe ser mayor a 0");
    	}
    	this.envergaduraCM = centimetros;
    }
    
    //@SuppressWarnings("unused")
	public int getEnvergaduraCM() { //debe ser privado? lo cambie a public, me dicen
    	return this.envergaduraCM;
    }
}
