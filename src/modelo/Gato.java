package modelo;

public class Gato extends Mascota {
    private boolean isCallejero;
    private boolean vacunaTripleFelina;
    private int vacunaTripleFelinaActual;
    private boolean testLeucemiaFelina;

    public Gato(String nombre, String raza, int edad, double peso, double temperatura, int idDueno, String observaciones, boolean esterilizado, String sexo, boolean isCallejero,
                boolean vacunaTripleFelina, int vacunaTripleFelinaActual, boolean testLeucemiaFelina) {
        super(nombre, raza, edad, peso, temperatura, idDueno, observaciones, esterilizado, sexo);
        
        this.isCallejero = isCallejero;
        setVacunaTripleFelinaActual(vacunaTripleFelinaActual);
        if (vacunaTripleFelina) {
            this.vacunaTripleFelina = true;
        }
        this.testLeucemiaFelina = testLeucemiaFelina;
    }

    public void aplicarVacunaFelina() {
        this.vacunaTripleFelinaActual++;
        if (this.vacunaTripleFelinaActual >= 3) {
            this.vacunaTripleFelina = true;
        }
    }

    @Override
    public boolean verificarVacunasAlDia() {
        return this.vacunaTripleFelina;
    }

    public int getVacunaTripleFelinaActual() {
        return vacunaTripleFelinaActual;
    }

    public void setVacunaTripleFelinaActual(int vacunaTripleFelinaActual) {
        if (vacunaTripleFelinaActual < 0) {
            throw new IllegalArgumentException("Las dosis aplicadas no pueden ser negativas.");
        }
        this.vacunaTripleFelinaActual = vacunaTripleFelinaActual;
        
        if(vacunaTripleFelinaActual >=3) { //Para afirmar que tiene la vacuna hay que saber que sí tiene efecto la vacuna, por lo que se hace sólo cuando tiene 3 o más acumulados
        	this.vacunaTripleFelina = true;
        }
    }

    public boolean getIsCallejero() {
        return isCallejero;
    }

    public void setCallejero(boolean isCallejero) {
        this.isCallejero = isCallejero;
    }

    public boolean getVacunaTripleFelina() {
        return vacunaTripleFelina;
    }

    public void setVacunaTripleFelina(boolean vacunaTripleFelina) {
        this.vacunaTripleFelina = vacunaTripleFelina;
    }

    public boolean getTestLeucemiaFelina() {
        return testLeucemiaFelina;
    }

    public void setTestLeucemiaFelina(boolean testLeucemiaFelina) {
        this.testLeucemiaFelina = testLeucemiaFelina;
    }
}