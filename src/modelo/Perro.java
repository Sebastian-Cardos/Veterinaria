package modelo;
import java.time.LocalDate;

public class Perro extends Mascota {
    private String nvlAgresividad;
    private boolean vacunaAntirrabicaAlDia;

    public Perro(String nombre, String raza, int edad, double peso, double temperatura, int idDueno,
                 String observaciones, boolean esterilizado, String sexo, String nvlAgresividad,
                 boolean vacunaAntirrabicaAlDia) {
        super(nombre, raza, edad, peso, temperatura, idDueno, observaciones, esterilizado, sexo);
        this.nvlAgresividad = nvlAgresividad;
        this.vacunaAntirrabicaAlDia = vacunaAntirrabicaAlDia;
    }

    public void setVacunaAntirrabicaAlDia(Cita consulta) {
        if (consulta == null) {
            this.vacunaAntirrabicaAlDia = false;
            return;
        }
        LocalDate fechaAplicacion = LocalDate.of(consulta.getAnio(), consulta.getMes(), consulta.getDia());
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaVencimiento = fechaAplicacion.plusMonths(3); // Criterio para que digamos si la vacuna ya expiró o no.

        this.vacunaAntirrabicaAlDia = !fechaActual.isAfter(fechaVencimiento); 
        //Si se pasa de la fecha entonces se vuelve falso el atributo de vacuna al día, como "isAfter" es booleano se puede devolver su valor directamente al atributo.
    }

    public void setVacunaAntirrabicaAlDia(boolean vacunaAntirrabicaAlDia) {
        this.vacunaAntirrabicaAlDia = vacunaAntirrabicaAlDia;
    }

    @Override
    public boolean verificarVacunasAlDia() {
		// TODO Auto-generated method stubpackage modelo;
    	
        return this.vacunaAntirrabicaAlDia;
    }

    public String getNvlAgresividad() {
        return nvlAgresividad;
    }

    public void setNvlAgresividad(String nvlAgresividad) {
        this.nvlAgresividad = nvlAgresividad;
    }

    public boolean getVacunaAntirrabicaAlDia() {
        return vacunaAntirrabicaAlDia;
    }
}