package dao;

import java.io.*;
import java.util.ArrayList;
import modelo.*;

public class DAOUsuario implements IDAO<Usuario> {

    private final String RutaDeArchivo = "usuarios.txt";

    public DAOUsuario() {
        asegurarArchivo();
    }

    private void asegurarArchivo() {
        try {
            File archivo = new File(RutaDeArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Error al crear " + RutaDeArchivo + ": " + e.getMessage());
        }
    }

    @Override
    public boolean guardar(Usuario usuario) {
        if (buscarPorId(usuario.getIdUsuario()) != null) {
            return false;
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, true))) {
            bw.write(formatearLinea(usuario));
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Error al guardar usuario: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Usuario buscarPorId(int id) {
        ArrayList<Usuario> lista = listarTodos();
        for (int i = 0; i < lista.size(); i++) {
            Usuario u = lista.get(i);
            if (u.getIdUsuario() == id) {
                return u;
            }
        }
        return null;
    }

    public Usuario autenticar(int id, String contrasena) {
        Usuario u = buscarPorId(id);
        if (u instanceof Empleado && u.getActivo()) {
            Empleado a = (Empleado) u;
            if (a.getContrasena().equals(contrasena)) {
                return a;
            }
        }
        return null;
    }

    @Override
    public ArrayList<Usuario> listarTodos() {
        ArrayList<Usuario> lista = new ArrayList<>();
        int maxId = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(RutaDeArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                Usuario u = parsearLinea(linea);
                if (u != null) {
                    lista.add(u);
                    if (u.getIdUsuario() > maxId) {
                        maxId = u.getIdUsuario();
                    }
                }
            }
            Usuario.setContadorUsuarios(maxId + 1);
        } catch (IOException e) {
            System.err.println("Error al leer usuarios: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Usuario usuarioActualizado) {
        ArrayList<Usuario> lista = listarTodos();
        boolean existe = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getIdUsuario() == usuarioActualizado.getIdUsuario()) {
                lista.set(i, usuarioActualizado);
                existe = true;
                break;
            }
        }
        return existe && reescribirArchivo(lista);
    }

    @Override
    public boolean eliminar(int id) {
        ArrayList<Usuario> lista = listarTodos();
        boolean eliminado = lista.removeIf(u -> u.getIdUsuario() == id);
        return eliminado && reescribirArchivo(lista);
    }

    private boolean reescribirArchivo(ArrayList<Usuario> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, false))) {
            for (Usuario u : lista) {
                bw.write(formatearLinea(u));
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error al sobrescribir usuarios: " + e.getMessage());
            return false;
        }
    }

    private String limpiar(String letras) {
        return letras == null ? "" : letras.replace("|", "/").replace("\n", " ");
    }

    private String formatearLinea(Usuario u) {
        String base = u.getIdUsuario() + "|" + limpiar(u.getNombre()) + "|" + limpiar(u.getApellidos()) + "|"
                + limpiar(u.getNombreUsuario()) + "|" + u.getEdad() + "|" + limpiar(u.getCelular()) + "|"
                + limpiar(u.getDireccion()) + "|" + u.getActivo();

        if (u instanceof Medico) {
            Medico m = (Medico) u;
            return "Medico|" + base + "|" + limpiar(m.getContrasena()) + "|" + limpiar(m.getEstado())
                    + "|" + limpiar(m.getHorario()) + "|" + limpiar(m.getEspecialidad()) + "|" + m.isCirujano();
        } else if (u instanceof Empleado) {
            Empleado e = (Empleado) u;
            return "Empleado|" + base + "|" + limpiar(e.getContrasena()) + "|" + limpiar(e.getEstado())
                    + "|" + limpiar(e.getHorario());
        } else if (u instanceof Dueno) {
            Dueno d = (Dueno) u;
            return "Dueno|" + base + "|" + d.getCantPets();
        }
        return "";
    }

    private Usuario parsearLinea(String linea) {
        String[] p = linea.split("\\|");
        String tipo = p[0];
        int id = Integer.parseInt(p[1]);
        String nombre = p[2];
        String apellidos = p[3];
        String nombreUsuario = p[4];
        int edad = Integer.parseInt(p[5]);
        String celular = p[6];
        String direccion = p[7];
        boolean activo = Boolean.parseBoolean(p[8]);

        switch (tipo) {
            case "Medico":
                Medico m = new Medico(nombre, apellidos, nombreUsuario, edad, celular, direccion,
                        p[9], p[11], p[12], Boolean.parseBoolean(p[13]));
                m.setIdUsuario(id);
                m.setActivo(activo);
                m.setEstadoTexto(p[10]);
                return m;
            case "Empleado":
                Empleado e = new Empleado(nombre, apellidos, nombreUsuario, edad, celular, direccion,
                        p[9], p[11]);
                e.setIdUsuario(id);
                e.setActivo(activo);
                e.setEstadoTexto(p[10]);
                return e;
            case "Dueno":
                Dueno d = new Dueno(nombre, apellidos, nombreUsuario, edad, celular, direccion);
                d.setIdUsuario(id);
                d.setActivo(activo);
                return d;
            default:
                return null;
        }
    }
}