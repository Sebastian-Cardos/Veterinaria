package dao;

import java.io.*;
import java.util.ArrayList;
import modelo.Cita;


public class CitaDAO implements IDAO<Cita> {
    private final String RutaDeArchivo = "citas.txt"; //agregar ruta real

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

    @Override
    public ArrayList<Cita> listarTodos() {
        ArrayList<Cita> lista = new ArrayList<>();
        int maxFolio = 0;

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
            Cita.setContadorFolio(maxFolio);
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
            return false;
        }
    }

    private String formatearLinea(Cita c) {
        return c.getFolio() + "|" + c.getDia() + "|" + c.getMes() + "|" + c.getAnio() + "|"
                + c.getFechaHora().replace("|", "/") + "|" + c.getPacienteId() + "|" + c.getTarifa();
    }

    private Cita parsearLinea(String linea) {
        String[] p = linea.split("\\|");
        int folio = Integer.parseInt(p[0]);
        int dia = Integer.parseInt(p[1]);
        int mes = Integer.parseInt(p[2]);
        int anio = Integer.parseInt(p[3]);
        String fechaHora = p[4];
        int pacienteId = Integer.parseInt(p[5]);
        double tarifa = Double.parseDouble(p[6]);

        return new Cita(dia, mes, anio, fechaHora, pacienteId, folio, tarifa);
    }
}