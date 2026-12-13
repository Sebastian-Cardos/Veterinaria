package modelo;

public abstract class Mascota {
    private String nombre;
    private String raza;
    private int edad;
    private double peso;
    private double temperatura;
    private int idMascota;
    private int idDueno; // Para que cuando se use el DAO para imprimir las mascotas que le pertenezcan al dueño se pueda saber de quién es cuál.
    private String observaciones;
    private boolean esterilizado;
    private String sexo;
    private boolean activo; //Borrado lógico del sistema.
    private static int contadorMascotas = 0;

    public Mascota(String nombre, String raza, int edad, double peso, double temperatura,
                   int idDueno, String observaciones, boolean esterilizado, String sexo) {
        this.nombre = nombre;
        this.raza = raza;
        setEdad(edad);
        setPeso(peso);
        setTemperatura(temperatura);
        this.idDueno = idDueno;
        this.observaciones = observaciones;
        this.esterilizado = esterilizado;
        this.sexo = sexo;
        this.idMascota = contadorMascotas++;
        this.activo = true;
    }

    public abstract boolean verificarVacunasAlDia();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0.");
        }
        this.peso = peso;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        if (temperatura <= 0) {
            throw new IllegalArgumentException("Temperatura no válida.");
        }
        this.temperatura = temperatura;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdDueno() {
        return idDueno;
    }

    public void setIdDueno(int idDueno) {
        this.idDueno = idDueno;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isEsterilizado() {
        return esterilizado;
    }

    public void setEsterilizado(boolean esterilizado) {
        this.esterilizado = esterilizado;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public static int getContadorMascotas() {
        return contadorMascotas;
    }

    public static void setContadorMascotas(int contadorMascotas) {
        Mascota.contadorMascotas = contadorMascotas;
    }
}