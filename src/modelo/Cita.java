package modelo;

public class Cita {
	private int folio;
	private int dia;
	private int mes;
	private int anio;
	private String hora;
	private int pacienteId;
	private int medicoId;
	private String motivo;
	private double tarifa;
	private boolean pagada;
	private static int contadorFolio = 0;

	public Cita(int dia, int mes, int anio, String hora, int pacienteId, int medicoId, String motivo, double tarifa) {
		setDia(dia);
		setMes(mes);
		setAnio(anio);
		this.hora = hora;
		this.pacienteId = pacienteId;
		this.medicoId = medicoId;
		this.motivo = motivo;
		setTarifa(tarifa);
		this.pagada = false;
		this.folio = contadorFolio++;
	}

	public int getFolio() {
		return folio;
	}

	public void setFolio(int folio) {
		this.folio = folio;
	}

	public int getDia() {
		return dia;
	}

	public void setDia(int dia) {
		if (dia < 1 || dia > 31) {
			throw new IllegalArgumentException("Día no válido.");
		}
		this.dia = dia;
	}

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		if (mes < 1 || mes > 12) {
			throw new IllegalArgumentException("Mes no válido.");
		}
		this.mes = mes;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		if (anio < 2020) {
			throw new IllegalArgumentException("Año no válido.");
		}
		this.anio = anio;
	}

	public String getHora() {
		return hora;
	}

	public void setHora(String hora) {
		this.hora = hora;
	}

	public int getPacienteId() {
		return pacienteId;
	}

	public void setPacienteId(int pacienteId) {
		this.pacienteId = pacienteId;
	}

	public int getMedicoId() {
		return medicoId;
	}

	public void setMedicoId(int medicoId) {
		this.medicoId = medicoId;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public double getTarifa() {
		return tarifa;
	}

	public void setTarifa(double tarifa) {
		if (tarifa < 0) {
			throw new IllegalArgumentException("La tarifa no puede ser negativa.");
		}
		this.tarifa = tarifa;
	}

	public boolean isPagada() {
		return pagada;
	}

	public void setPagada(boolean pagada) {
		this.pagada = pagada;
	}

	public static int getContadorFolio() {
		return contadorFolio;
	}

	public static void setContadorFolio(int contadorFolio) {
		Cita.contadorFolio = contadorFolio;
	}

	@Override
	public String toString() { //Método para el DAIO
		String estadoPago = pagada ? "Pagada" : "Pendiente";
		return "Folio #" + folio + " | " + dia + "/" + mes + "/" + anio + " (" + hora + ") | Paciente ID: "
				+ pacienteId + " | Médico ID: " + medicoId + " | " + motivo + " | $" + tarifa + " [" + estadoPago + "]";
	}
}