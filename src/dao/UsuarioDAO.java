package dao;
import java.io.*;
import java.util.ArrayList;
import modelo.*;

public class UsuarioDAO implements IDAO<Usuario> {
    
    private final String RutaDeArchivo = "Insertar ruta quien lo vaya a probar";

    public UsuarioDAO(){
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
        // Evitar duplicados de ID o nombreUsuario (RF001)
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
    public Usuario buscarPorId(int id){
        ArrayList<Usuario> lista = listarTodos();
        for (int i = 0; i < lista.size(); i++) {
            Usuario u = lista.get(i);
            if (u.getIdUsuario() == id){
                return u;
            }
        }
        return null;
    }

    public Usuario autenticar (int id, String contrasena){
        Usuario u = buscarPorId(id);
        if(u instanceof Empleado){
            Empleado a = (Empleado) u;
            if (a.getContrasena().equals(contrasena)){
                return a;
            }
        }
        return null; //Esto en la parte de control tiene que interpretar cuando recibe null o acepta la contraseña.
    }

    public ArrayList<Usuario> listarTodos(){
        ArrayList<Usuario> lista = new ArrayList<>();
        int maxId = 0;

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
            // para que no se omitan ids
            Usuario.setContadorUsuarios(maxId + 1);
        } catch (IOException e) {
            System.err.println("Error al leer usuarios: " + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public boolean actualizar(Usuario usuarioActualizado){
        ArrayList<Usuario> lista = listarTodos();
        boolean existe = false;
        int i;

        for (i=0; i < lista.size(); i++){
            if(lista.get(i).getIdUsuario() == usuarioActualizado.getIdUsuario()){
                lista.set(i, usuarioActualizado);
                existe = true;
                break;
            }
        }
        return existe && reescribirArchivo(lista);
    }

    @Override 
    public boolean eliminar (int id) {
        ArrayList<Usuario> lista = listarTodos();
        boolean eliminado = lista.removeIf(u -> u.getIdUsuario() == id);
        return eliminado && reescribirArchivo(lista);
    }

    private boolean reescribirArchivo(ArrayList<Usuario> lista){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(RutaDeArchivo, false))){
            for (Usuario u : lista){
                bw.write(formatearLinea(u));
                bw.newLine();
            }
            return true;
        }catch(IOException e){
            System.err.println("Error al sobrescribir usuarios:" + e.getMessage());
            return false;
        }
    }

    private String limpiar(String letras){
        return letras == null ? "" : letras.replace("|","/" ).replace("\n", " ");
    }

    private String formatearLinea(Usuario u){
        String base = u.getIdUsuario() + "|" + limpiar(u.getNombre()) + "|" + limpiar(u.getApellidos()) + "|" + 
        limpiar(u.getNombreUsuario()) + "|" + u.getEdad() + "|" + limpiar(u.getCelular()) + "|" + limpiar(u.getDireccion());
        //Esta parte de acá agarra los atibutos de la clase padre, los que tiene en común

        if (u instanceof Medico){
            Medico m = (Medico) u;
            return "Medico|" + base + limpiar(m.getContrasena()) + "|" + limpiar(m.getEstado()) 
            + "|" + limpiar(m.getEspecialidad()) + "|" + m.isCirujano();
        } else if (u instanceof Empleado) {
            Empleado e = (Empleado) u;
            return "Empleado|" + base + "|" + limpiar(e.getContrasena()) + "|" + limpiar(e.getEstado());
        }else if (u instanceof Dueno){
            Dueno d = (Dueno) u;
            return "Dueno" + base + "|" + d.getCantPets();
        }
        return "";
    }
    //revisar luego esta función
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

        switch (tipo) {
            case "MEDICO":
                Medico m = new Medico(nombre, apellidos, nombreUsuario, edad, celular, direccion,
                        id, p[8], p[10], Boolean.parseBoolean(p[11]), new ArrayList<>());
                m.setEstadoTexto(p[9]); // Setter auxiliar para restaurar "En turno", "En servicio", etc.
                return m;
            case "EMPLEADO":
                Empleado e = new Empleado(nombre, apellidos, nombreUsuario, edad, celular, direccion, id, p[8]);
                e.setEstadoTexto(p[9]);
                return e;
            case "DUENO":
                int cantPets = Integer.parseInt(p[8]);
                return new Dueno(nombre, apellidos, nombreUsuario, edad, celular, direccion,
                        id, cantPets, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            default:
                return null;
        }
    }

}
