package modelo;

public class Ave extends Mascota {
    private double envergaduraCm;
    private String estadoPlumaje;

    public Ave(String nombre, String raza, int edad, double peso, double temperatura, int idDueno,
               String observaciones, boolean esterilizado, String sexo, double envergaduraCm,
               int opcionPlumaje) {
        super(nombre, raza, edad, peso, temperatura, idDueno, observaciones, esterilizado, sexo);
        setEnvergaduraCm(envergaduraCm);
        setEstadoPlumaje(opcionPlumaje);
    }

    public void setEstadoPlumaje(int opcion) {
        switch (opcion) {
            case 0:
                this.estadoPlumaje = "Normal";
                break;
            case 1:
                this.estadoPlumaje = "Opaco";
                break;
            case 2:
                this.estadoPlumaje = "Faltante";
                break;
            default:
                throw new IllegalArgumentException("Estado de plumaje no válido.");
        }
    }

    //Pasar toda la información a texto (DAO)
    public void setEstadoPlumajeTexto(String estadoPlumaje) {
        if (estadoPlumaje != null && (estadoPlumaje.equals("Normal") || estadoPlumaje.equals("Opaco")
                || estadoPlumaje.equals("Faltante"))) {
            this.estadoPlumaje = estadoPlumaje;
        } else {
            throw new IllegalArgumentException("Estado de plumaje no válido en archivo.");
        }
    }

    @Override
    public boolean verificarVacunasAlDia() { //No usaremos este método pero lo puse en la clase mascota, así que hay que implementarlo xd
        return true;
    }

    public double getEnvergaduraCm() { //debe ser privado? lo cambie a public, me dicen
        return envergaduraCm;
    }

    public void setEnvergaduraCm(double envergaduraCm) {
        if (envergaduraCm <= 0) {
            throw new IllegalArgumentException("La envergadura debe ser mayor a 0 cm.");
        }
        this.envergaduraCm = envergaduraCm;
    }

    public String getEstadoPlumaje() {
        return estadoPlumaje;
    }
}