package dao;

import java.io.*;
import java.util.ArrayList;
import modelo.*;

public class MascotaDAO implements IDAO<Mascota> {
    private final String RutaDeArchivo = "mascotas.txt"; //agregar la ruta bien

    public MascotaDAO() {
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

    // Sobrecarga recomendada para vincular la mascota con el ID de su dueño
    public boolean guardarConDueno(Mascota mascota, int idDueno) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, true))) {
            bw.write(formatearLinea(mascota, idDueno));
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Error al guardar mascota: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean guardar(Mascota mascota) {
        return guardarConDueno(mascota, -1); // -1 si aún no se asocia dueño
    }

    @Override
    public Mascota buscarPorId(int idMascota) {
        for (Mascota m : listarTodos()) {
            if (m.getIdMascota() == idMascota) return m;
        }
        return null;
    }

    // Cumple RF009: Listar todas las mascotas asociadas a un dueño específico
    public ArrayList<Mascota> listarPorDueno(int idDuenoBuscado) {
        ArrayList<Mascota> resultado = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(RutaDeArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split("\\|");
                int idDueno = Integer.parseInt(p[2]);
                if (idDueno == idDuenoBuscado) {
                    Mascota m = parsearLinea(linea);
                    if (m != null) resultado.add(m);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al filtrar mascotas por dueño: " + e.getMessage());
        }
        return resultado;
    }

    @Override
    public ArrayList<Mascota> listarTodos() {
        ArrayList<Mascota> lista = new ArrayList<>();
        int maxId = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(RutaDeArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                Mascota m = parsearLinea(linea);
                if (m != null) {
                    lista.add(m);
                    if (m.getIdMascota() > maxId) maxId = m.getIdMascota();
                }
            }
            Mascota.setContadorMascotas(maxId + 1);
        } catch (IOException e) {
            System.err.println("Error al leer mascotas: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Mascota mascotaActualizada) {
        ArrayList<String> lineas = new ArrayList<>();
        boolean encontrado = false;

        try (BufferedReader br = new BufferedReader(new FileReader(RutaDeArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split("\\|");
                int idActual = Integer.parseInt(p[1]);
                int idDuenoOriginal = Integer.parseInt(p[2]);

                if (idActual == mascotaActualizada.getIdMascota()) {
                    lineas.add(formatearLinea(mascotaActualizada, idDuenoOriginal));
                    encontrado = true;
                } else {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            return false;
        }

        if (!encontrado) return false;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, false))) {
            for (String l : lineas) {
                bw.write(l);
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public boolean eliminar(int idMascota) {
        ArrayList<String> lineas = new ArrayList<>();
        boolean eliminado = false;

        try (BufferedReader br = new BufferedReader(new FileReader(RutaDeArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split("\\|");
                if (Integer.parseInt(p[1]) == idMascota) {
                    eliminado = true;
                } else {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            return false;
        }

        if (!eliminado) return false;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, false))) {
            for (String l : lineas) {
                bw.write(l);
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private String limpiar(String texto) {
        return texto == null ? "" : texto.replace("|", "/").replace("\n", " ");
    }

    private String formatearLinea(Mascota m, int idDueno) {
        String base = m.getIdMascota() + "|" + idDueno + "|" + limpiar(m.getNombre()) + "|" + limpiar(m.getRaza())
                + "|" + m.getEdad() + "|" + m.getPeso() + "|" + m.getTemperatura() + "|"
                + limpiar(m.getObservaciones()) + "|" + m.getEsterilizado() + "|" + limpiar(m.getSexo());

        if (m instanceof Perro) {
            Perro p = (Perro) m;
            return "PERRO|" + base + "|" + limpiar(p.getNvlAgresividad()) + "|" + p.getVacunaAntirrabicaAlDia();
        } else if (m instanceof Gato) {
            Gato g = (Gato) m;
            return "GATO|" + base + "|" + g.getIsCallejero() + "|" + g.getVacunaTripleFelina() + "|"
                    + g.getvacunaTripleFelinaActual() + "|" + g.getTestLeucemiaFelina();
        } else if (m instanceof Ave) {
            Ave a = (Ave) m;
            return "AVE|" + base + "|" + a.getEnvergaduraCM() + "|" + limpiar(a.getEstadoPlumaje());
        }
        return "";
    }

    //este fue un problema, checar luego las funciones de ave
    private Mascota parsearLinea(String linea) {
        String[] p = linea.split("\\|");
        String especie = p[0];
        int idMascota = Integer.parseInt(p[1]);
        // p[2] es idDueno
        String nombre = p[3];
        String raza = p[4];
        int edad = Integer.parseInt(p[5]);
        double peso = Double.parseDouble(p[6]);
        double temperatura = Double.parseDouble(p[7]);
        String observaciones = p[8];
        boolean esterilizado = Boolean.parseBoolean(p[9]);
        String sexo = p[10];

        Mascota m = null;
        switch (especie) {
            case "PERRO":
                m = new Perro(nombre, raza, edad, peso, temperatura, observaciones, esterilizado, sexo,
                        p[11], Boolean.parseBoolean(p[12]));
                break;
            case "GATO":
                m = new Gato(nombre, raza, edad, peso, temperatura, observaciones, esterilizado, sexo,
                        Boolean.parseBoolean(p[11]), Boolean.parseBoolean(p[12]),
                        Integer.parseInt(p[13]), Boolean.parseBoolean(p[14]));
                break;
            case "AVE":
                Ave a = new Ave(nombre, raza, edad, peso, temperatura, observaciones, esterilizado, sexo);
                a.setEnvergaduraCM(Integer.parseInt(p[11]));
                a.setEstadoPlumaje(Integer.parseInt(p[12]));
    break;
        }
        if (m != null) {
            m.setIdMascota(idMascota); // Restaura el ID original guardado en el archivo
        }
        return m;
    }
}