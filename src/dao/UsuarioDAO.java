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
        ArrayList<Usuario> lista = listarTodos()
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
        int maxId;

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_ARCHIVO))) {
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
            // Sincroniza el contador estático para no repetir IDs (RNF004)
            Usuario.setContadorUsuarios(maxId + 1);
        } catch (IOException e) {
            System.err.println("Error al leer usuarios: " + e.getMessage());
        }
        return lista;
    }
    // falta agregar algunas funciones.
}
