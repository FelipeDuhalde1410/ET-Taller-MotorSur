package motorsur.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import motorsur.model.Automovil;
import motorsur.model.Camion;
import motorsur.model.Motocicleta;
import motorsur.model.Vehiculo;
import motorsur.dao.VehiculoDAOJdbc;
import motorsur.repository.VehiculoRepository;
import java.sql.SQLException;

import java.text.NumberFormat;
import java.util.Locale;

public class MainController {
    @FXML private TableView<Vehiculo> tablaVehiculos;

    @FXML private TableColumn<Vehiculo, String> colPatente;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colMarca;
    @FXML private TableColumn<Vehiculo, String> colModelo;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TableColumn<Vehiculo, String> colEstado;
    @FXML private TableColumn<Vehiculo, String> colMantencion;

    @FXML private TextField txtBusqueda;
    @FXML private TextField txtPatente;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtKilometraje;
    @FXML private TextField txtRut;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtPropietario;
    @FXML private TextField txtPuertas;
    @FXML private TextField txtCilindrada;
    @FXML private TextField txtCarga;
    @FXML private TextField txtEjes;

    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private ComboBox<String> cmbCombustible;
    @FXML private ComboBox<String> cmbUsoMoto;

    @FXML private Button btnRegistrar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;
    @FXML private Button btnCancelar;
    @FXML private Button btnGuardar;

    private final ObservableList<Vehiculo> vehiculos =
            FXCollections.observableArrayList();

    private final VehiculoRepository repository =
            new VehiculoRepository(new VehiculoDAOJdbc());

    @FXML
    private void initialize() {
        configurarSelectores();
        configurarTabla();
        configurarBusqueda();
        cargarVehiculos();
        configurarBotones();
        actualizarCamposPorTipo();
    }

    private void cargarVehiculos() {
        try {
            vehiculos.setAll(repository.obtenerTodos());
        } catch (SQLException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de base de datos");
            alerta.setHeaderText("No se pudieron cargar los vehículos");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    private void configurarSelectores() {
        cmbTipo.getItems().setAll("Automóvil", "Motocicleta", "Camión");

        cmbEstado.getItems().setAll(
                "Recibido",
                "En reparación",
                "Listo",
                "Entregado"
        );
        cmbEstado.setValue("Recibido");

        cmbCombustible.getItems().setAll(
                "Bencina", "Diésel", "Eléctrico"
        );

        cmbUsoMoto.getItems().setAll(
                "Urbana", "Deportiva", "TodoTerreno"
        );

        cmbTipo.valueProperty().addListener(
                (observable, anterior, actual) -> actualizarCamposPorTipo()
        );
    }

    private void configurarTabla() {
        colPatente.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getPatente()));

        colTipo.setCellValueFactory(datos ->
                new SimpleStringProperty(nombreTipo(datos.getValue())));

        colMarca.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getMarca()));

        colModelo.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getModelo()));

        colPropietario.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        datos.getValue().getPropietario().getNombreCompleto()
                ));

        colEstado.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getEstado()));

        NumberFormat moneda = NumberFormat.getCurrencyInstance(
                Locale.forLanguageTag("es-CL")
        );

        colMantencion.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        moneda.format(datos.getValue().calcularCostoMantencion())
                ));
    }

    private String nombreTipo(Vehiculo vehiculo) {
        if (vehiculo instanceof Automovil) {
            return "Automóvil";
        }
        if (vehiculo instanceof Motocicleta) {
            return "Motocicleta";
        }
        if (vehiculo instanceof Camion) {
            return "Camión";
        }
        return "";
    }

    private void configurarBusqueda() {
        FilteredList<Vehiculo> filtrados = new FilteredList<>(vehiculos);

        txtBusqueda.textProperty().addListener((observable, anterior, actual) -> {
            String busqueda = actual == null
                    ? ""
                    : actual.trim().toLowerCase(Locale.ROOT);

            filtrados.setPredicate(vehiculo ->
                    vehiculo.getPatente().toLowerCase(Locale.ROOT).contains(busqueda)
                            || vehiculo.getMarca().toLowerCase(Locale.ROOT).contains(busqueda)
                            || vehiculo.getModelo().toLowerCase(Locale.ROOT).contains(busqueda)
            );
        });

        tablaVehiculos.setItems(filtrados);
    }

    private void configurarBotones() {
        btnRegistrar.setOnAction(evento -> limpiarFormulario());
        btnCancelar.setOnAction(evento -> limpiarFormulario());


    }

    private void actualizarCamposPorTipo() {
        String tipo = cmbTipo.getValue();

        boolean auto = "Automóvil".equals(tipo);
        boolean moto = "Motocicleta".equals(tipo);
        boolean camion = "Camión".equals(tipo);

        txtPuertas.setDisable(!auto);
        cmbCombustible.setDisable(!auto);

        txtCilindrada.setDisable(!moto);
        cmbUsoMoto.setDisable(!moto);

        txtCarga.setDisable(!camion);
        txtEjes.setDisable(!camion);
    }

    private void limpiarFormulario() {
        txtPatente.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtKilometraje.clear();
        txtRut.clear();
        txtTelefono.clear();
        txtPropietario.clear();
        txtPuertas.clear();
        txtCilindrada.clear();
        txtCarga.clear();
        txtEjes.clear();

        cmbTipo.setValue(null);
        cmbCombustible.setValue(null);
        cmbUsoMoto.setValue(null);
        cmbEstado.setValue("Recibido");

        tablaVehiculos.getSelectionModel().clearSelection();
        cmbTipo.requestFocus();
    }


}
