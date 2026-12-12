package motorsur.repository;

import motorsur.dao.VehiculoDAO;
import motorsur.model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public class VehiculoRepository {

    private final VehiculoDAO dao;

    public VehiculoRepository(VehiculoDAO dao) {
        this.dao = dao;
    }

    public List<Vehiculo> obtenerTodos() throws SQLException {
        return dao.obtenerTodos();
    }

    public void insertar(Vehiculo vehiculo) throws SQLException {
        dao.insertar(vehiculo);
    }

    public void actualizar(Vehiculo vehiculo) throws SQLException {
        dao.actualizar(vehiculo);
    }

    public void eliminar(String patente) throws SQLException {
        dao.eliminar(patente);
    }
}