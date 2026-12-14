package dao;

import java.io.*;
import java.util.ArrayList;
import modelo.Cita;

public class CitaDAO implements IDAO<Cita> {
    private final String RutaDeArchivo = "citas.txt"; //agregar ruta real.

    public CitaDAO() {
        asegurarArchivo();
    }

    private void asegurarArchivo() {
        try {
            File archivo = new File(RutaDeArchivo);
            if (!archivo.exists()) archivo.createNewFile();
        } catch (IOException e) {
            System.err.println("Error al crear " + RutaDeArchivo + ": " + e.getMessage());
        }
    }

    @Override
    public boolean guardar(Cita cita) {
        if (buscarPorId(cita.getFolio()) != null) {
            return false;
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, true))) {
            bw.write(formatearLinea(cita));
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Error al guardar cita: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Cita buscarPorId(int folio) {
        for (Cita c : listarTodos()) {
            if (c.getFolio() == folio) return c;
        }
        return null;
    }

    public ArrayList<Cita> listarPorPaciente(int pacienteId) {
        ArrayList<Cita> resultado = new ArrayList<>();
        for (Cita c : listarTodos()) {
            if (c.getPacienteId() == pacienteId) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public ArrayList<Cita> listarPorMedico(int medicoId) {
        ArrayList<Cita> resultado = new ArrayList<>();
        for (Cita c : listarTodos()) {
            if (c.getMedicoId() == medicoId) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    @Override
    public ArrayList<Cita> listarTodos() {
        ArrayList<Cita> lista = new ArrayList<>();
        int maxFolio = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(RutaDeArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                Cita c = parsearLinea(linea);
                if (c != null) {
                    lista.add(c);
                    if (c.getFolio() > maxFolio) maxFolio = c.getFolio();
                }
            }
            Cita.setContadorFolio(maxFolio + 1);
        } catch (IOException e) {
            System.err.println("Error al leer citas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Cita citaActualizada) {
        ArrayList<Cita> lista = listarTodos();
        boolean encontrado = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getFolio() == citaActualizada.getFolio()) {
                lista.set(i, citaActualizada);
                encontrado = true;
                break;
            }
        }
        return encontrado && reescribirArchivo(lista);
    }

    @Override
    public boolean eliminar(int folio) {
        ArrayList<Cita> lista = listarTodos();
        boolean eliminado = lista.removeIf(c -> c.getFolio() == folio);
        return eliminado && reescribirArchivo(lista);
    }

    private boolean reescribirArchivo(ArrayList<Cita> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, false))) {
            for (Cita c : lista) {
                bw.write(formatearLinea(c));
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error al sobrescribir citas: " + e.getMessage());
            return false;
        }
    }

    private String limpiar(String texto) {
        return texto == null ? "" : texto.replace("|", "/").replace("\n", " ");
    }

    private String formatearLinea(Cita c) {
        return c.getFolio() + "|" + c.getDia() + "|" + c.getMes() + "|" + c.getAnio() + "|"
                + limpiar(c.getHora()) + "|" + c.getPacienteId() + "|" + c.getMedicoId() + "|"
                + limpiar(c.getMotivo()) + "|" + c.getTarifa() + "|" + c.isPagada();
    }

    private Cita parsearLinea(String linea) {
        String[] p = linea.split("\\|");
        int folio = Integer.parseInt(p[0]);
        int dia = Integer.parseInt(p[1]);
        int mes = Integer.parseInt(p[2]);
        int anio = Integer.parseInt(p[3]);
        String hora = p[4];
        int pacienteId = Integer.parseInt(p[5]);
        int medicoId = Integer.parseInt(p[6]);
        String motivo = p[7];
        double tarifa = Double.parseDouble(p[8]);
        boolean pagada = Boolean.parseBoolean(p[9]);

        Cita c = new Cita(dia, mes, anio, hora, pacienteId, medicoId, motivo, tarifa);
        c.setFolio(folio);
        c.setPagada(pagada);
        return c;
    }
}