package dao;
import java.io.*;
import java.util.ArrayList;
import modelo.*;

public interface IDAO<T> {
    boolean guardar(T entidad);
    T buscarPorId(int id);
    ArrayList<T> listarTodos();
    boolean actualizar(T entidad);
    boolean eliminar (T entidad);


}
