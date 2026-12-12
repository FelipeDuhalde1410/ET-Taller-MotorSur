package motorsur.dao;

import motorsur.conexion.ConexionBD;
import motorsur.model.Automovil;
import motorsur.model.Camion;
import motorsur.model.Motocicleta;
import motorsur.model.Propietario;
import motorsur.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOJdbc implements VehiculoDAO {

    @Override
    public List<Vehiculo> obtenerTodos() throws SQLException {
        List<Vehiculo> vehiculos = new ArrayList<>();

        String sql = """
                SELECT v.*, p.nombre_completo, p.telefono
                FROM vehiculo v
                JOIN propietario p ON v.rut_propietario = p.rut
                ORDER BY v.patente
                """;

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                Propietario propietario = new Propietario(
                        resultado.getString("rut_propietario"),
                        resultado.getString("nombre_completo"),
                        resultado.getString("telefono")
                );

                String marca = resultado.getString("marca");
                String modelo = resultado.getString("modelo");
                int ano = resultado.getInt("ano_fabricacion");
                int kilometraje = resultado.getInt("kilometraje");
                String patente = resultado.getString("patente");

                Vehiculo vehiculo;

                switch (resultado.getInt("id_tipo")) {
                    case 1:
                        vehiculo = new Automovil(
                                marca, modelo, ano, kilometraje,
                                resultado.getInt("cantidad_puertas"),
                                resultado.getString("combustible"),
                                propietario, patente
                        );
                        break;

                    case 2:
                        vehiculo = new Motocicleta(
                                marca, modelo, ano, kilometraje,
                                resultado.getInt("cilindrada"),
                                resultado.getString("tipo_uso"),
                                propietario, patente
                        );
                        break;

                    case 3:
                        vehiculo = new Camion(
                                marca, modelo, ano, kilometraje,
                                resultado.getDouble("capacidad_carga"),
                                resultado.getInt("cantidad_ejes"),
                                propietario, patente
                        );
                        break;

                    default:
                        throw new SQLException(
                                "Tipo desconocido para la patente " + patente
                        );
                }

                vehiculo.recuperarEstado(resultado.getString("estado"));
                vehiculos.add(vehiculo);
            }
        }

        return vehiculos;
    }

    @Override
    public void insertar(Vehiculo vehiculo) throws SQLException {
        String sql = """
                INSERT INTO vehiculo (
                    id_tipo, rut_propietario, marca, modelo,
                    ano_fabricacion, kilometraje, estado,
                    cantidad_puertas, combustible,
                    cilindrada, tipo_uso, capacidad_carga,
                    cantidad_ejes, patente
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.getConnection()) {
            conexion.setAutoCommit(false);

            try {
                prepararPropietario(conexion, vehiculo.getPropietario());
                comprobarLimite(conexion, vehiculo);

                try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
                    asignarDatos(sentencia, vehiculo);

                    if (sentencia.executeUpdate() != 1) {
                        throw new SQLException("No se pudo registrar el vehículo.");
                    }
                }

                conexion.commit();
            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }
        }
    }

    @Override
    public void actualizar(Vehiculo vehiculo) throws SQLException {
        String sql = """
                UPDATE vehiculo SET
                    id_tipo = ?, rut_propietario = ?, marca = ?, modelo = ?,
                    ano_fabricacion = ?, kilometraje = ?, estado = ?,
                    cantidad_puertas = ?, combustible = ?,
                    cilindrada = ?, tipo_uso = ?, capacidad_carga = ?,
                    cantidad_ejes = ?
                WHERE patente = ?
                """;

        try (Connection conexion = ConexionBD.getConnection()) {
            conexion.setAutoCommit(false);

            try {
                prepararPropietario(conexion, vehiculo.getPropietario());
                comprobarLimite(conexion, vehiculo);

                try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
                    asignarDatos(sentencia, vehiculo);

                    if (sentencia.executeUpdate() != 1) {
                        throw new SQLException(
                                "No se encontró el vehículo o no se pudo actualizar."
                        );
                    }
                }

                conexion.commit();
            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }
        }
    }

    @Override
    public void eliminar(String patente) throws SQLException {
        String sql = "DELETE FROM vehiculo WHERE patente = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, patente);

            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("No se encontró el vehículo.");
            }
        }
    }

    private void prepararPropietario(
            Connection conexion, Propietario propietario
    ) throws SQLException {
        String insertar = """
                INSERT INTO propietario (rut, nombre_completo, telefono)
                VALUES (?, ?, ?)
                ON DUPLICATE KEY UPDATE rut = rut
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(insertar)) {
            sentencia.setString(1, propietario.getRut());
            sentencia.setString(2, propietario.getNombreCompleto());
            sentencia.setString(3, propietario.getTelefono());
            sentencia.executeUpdate();
        }

        String consultar = """
                SELECT nombre_completo, telefono
                FROM propietario
                WHERE rut = ?
                FOR UPDATE
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(consultar)) {
            sentencia.setString(1, propietario.getRut());

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (!resultado.next()) {
                    throw new SQLException("No se encontró el propietario.");
                }

                if (!resultado.getString("nombre_completo").equals(
                        propietario.getNombreCompleto()
                ) || !resultado.getString("telefono").equals(
                        propietario.getTelefono()
                )) {
                    throw new SQLException(
                            "El RUT ya existe con otro nombre o teléfono."
                    );
                }
            }
        }
    }

    private void comprobarLimite(
            Connection conexion, Vehiculo vehiculo
    ) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM vehiculo
                WHERE rut_propietario = ? AND patente <> ?
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, vehiculo.getPropietario().getRut());
            sentencia.setString(2, vehiculo.getPatente());

            try (ResultSet resultado = sentencia.executeQuery()) {
                resultado.next();

                if (resultado.getInt(1) >= 3) {
                    throw new SQLException(
                            "El propietario ya tiene tres vehículos registrados."
                    );
                }
            }
        }
    }

    private void asignarDatos(
            PreparedStatement sentencia, Vehiculo vehiculo
    ) throws SQLException {
        int tipo;

        if (vehiculo instanceof Automovil) {
            tipo = 1;
        } else if (vehiculo instanceof Motocicleta) {
            tipo = 2;
        } else if (vehiculo instanceof Camion) {
            tipo = 3;
        } else {
            throw new SQLException("Tipo de vehículo desconocido.");
        }

        sentencia.setInt(1, tipo);
        sentencia.setString(2, vehiculo.getPropietario().getRut());
        sentencia.setString(3, vehiculo.getMarca());
        sentencia.setString(4, vehiculo.getModelo());
        sentencia.setInt(5, vehiculo.getAnoFabricacion());
        sentencia.setInt(6, vehiculo.getKilometraje());
        sentencia.setString(7, vehiculo.getEstado());

        sentencia.setNull(8, Types.INTEGER);
        sentencia.setNull(9, Types.VARCHAR);
        sentencia.setNull(10, Types.INTEGER);
        sentencia.setNull(11, Types.VARCHAR);
        sentencia.setNull(12, Types.DECIMAL);
        sentencia.setNull(13, Types.INTEGER);

        if (vehiculo instanceof Automovil auto) {
            sentencia.setInt(8, auto.getCantidadPuertas());
            sentencia.setString(9, auto.getCombustible());
        } else if (vehiculo instanceof Motocicleta moto) {
            sentencia.setInt(10, moto.getCilindrada());
            sentencia.setString(11, moto.getTipoUso());
        } else if (vehiculo instanceof Camion camion) {
            sentencia.setDouble(12, camion.getCapacidadCarga());
            sentencia.setInt(13, camion.getCantidadEjes());
        }

        sentencia.setString(14, vehiculo.getPatente());
    }
}