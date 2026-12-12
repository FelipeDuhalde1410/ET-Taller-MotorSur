package motorsur.dao;

import motorsur.model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public interface VehiculoDAO {

    List<Vehiculo> obtenerTodos() throws SQLException;

    void insertar(Vehiculo vehiculo) throws SQLException;

    void actualizar(Vehiculo vehiculo) throws SQLException;

    void eliminar(String patente) throws SQLException;
}