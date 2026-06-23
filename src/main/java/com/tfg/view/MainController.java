package com.tfg.view;

import com.tfg.connection.DBConnection;
import com.tfg.dao.CategoriaDao;
import com.tfg.dao.GastoDao;
import com.tfg.dao.IngresoDao;
import com.tfg.model.Categoria;
import com.tfg.model.Gasto;
import com.tfg.model.Ingreso;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    private final CategoriaDao categoriaDao = new CategoriaDao();
    private final GastoDao gastoDao = new GastoDao();
    private final IngresoDao ingresoDao = new IngresoDao();

    @FXML
    private TextField conceptoField;

    @FXML
    private TextField importeField;

    @FXML
    private DatePicker fechaPicker;

    @FXML
    private ComboBox<Categoria> categoriaComboBox;

    @FXML
    private TableView<Gasto> gastosTable;

    @FXML
    private TableColumn<Gasto, String> conceptoColumn;

    @FXML
    private TableColumn<Gasto, BigDecimal> importeColumn;

    @FXML
    private TableColumn<Gasto, LocalDate> fechaColumn;

    @FXML
    private TableColumn<Gasto, String> categoriaColumn;

    @FXML
    private ComboBox<Categoria> filtroGastoCategoriaComboBox;

    @FXML
    private DatePicker filtroGastoDesdePicker;

    @FXML
    private DatePicker filtroGastoHastaPicker;

    @FXML
    private TextField ingresoConceptoField;

    @FXML
    private TextField ingresoImporteField;

    @FXML
    private DatePicker ingresoFechaPicker;

    @FXML
    private ComboBox<Categoria> ingresoCategoriaComboBox;

    @FXML
    private TableView<Ingreso> ingresosTable;

    @FXML
    private TableColumn<Ingreso, String> ingresoConceptoColumn;

    @FXML
    private TableColumn<Ingreso, BigDecimal> ingresoImporteColumn;

    @FXML
    private TableColumn<Ingreso, LocalDate> ingresoFechaColumn;

    @FXML
    private TableColumn<Ingreso, String> ingresoCategoriaColumn;

    @FXML
    private ComboBox<Categoria> filtroIngresoCategoriaComboBox;

    @FXML
    private DatePicker filtroIngresoDesdePicker;

    @FXML
    private DatePicker filtroIngresoHastaPicker;

    @FXML
    private Label totalIngresosLabel;

    @FXML
    private Label totalGastosLabel;

    @FXML
    private Label balanceLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private void initialize() {
        configurarTablas();
        fechaPicker.setValue(LocalDate.now());
        ingresoFechaPicker.setValue(LocalDate.now());
        cargarDatosIniciales();
    }

    @FXML
    private void handleTestConnection() {
        boolean available = DBConnection.canConnect();
        if (available) {
            statusLabel.setText("Conexion con MySQL correcta.");
        } else {
            statusLabel.setText("No se pudo conectar con MySQL. Revisa la configuracion.");
        }
    }

    @FXML
    private void handleGuardarGasto() {
        try {
            Gasto gasto = crearGastoDesdeFormulario();
            gastoDao.save(gasto);
            limpiarFormularioGasto();
            recargarDatos();
            statusLabel.setText("Gasto guardado correctamente.");
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("No se pudo guardar el gasto. Revisa MySQL y la base de datos.");
        }
    }

    @FXML
    private void handleRecargarGastos() {
        cargarGastos();
        actualizarBalance();
    }

    @FXML
    private void handleFiltrarGastos() {
        cargarGastos();
    }

    @FXML
    private void handleLimpiarFiltroGastos() {
        filtroGastoCategoriaComboBox.getSelectionModel().clearSelection();
        filtroGastoDesdePicker.setValue(null);
        filtroGastoHastaPicker.setValue(null);
        cargarGastos();
    }

    @FXML
    private void handleBorrarGasto() {
        Gasto gasto = gastosTable.getSelectionModel().getSelectedItem();
        if (gasto == null) {
            statusLabel.setText("Selecciona un gasto para borrarlo.");
            return;
        }

        try {
            gastoDao.deleteById(gasto.getId());
            recargarDatos();
            statusLabel.setText("Gasto borrado correctamente.");
        } catch (SQLException exception) {
            statusLabel.setText("No se pudo borrar el gasto seleccionado.");
        }
    }

    @FXML
    private void handleGuardarIngreso() {
        try {
            Ingreso ingreso = crearIngresoDesdeFormulario();
            ingresoDao.save(ingreso);
            limpiarFormularioIngreso();
            recargarDatos();
            statusLabel.setText("Ingreso guardado correctamente.");
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        } catch (SQLException exception) {
            statusLabel.setText("No se pudo guardar el ingreso. Revisa MySQL y la base de datos.");
        }
    }

    @FXML
    private void handleRecargarIngresos() {
        cargarIngresos();
        actualizarBalance();
    }

    @FXML
    private void handleFiltrarIngresos() {
        cargarIngresos();
    }

    @FXML
    private void handleLimpiarFiltroIngresos() {
        filtroIngresoCategoriaComboBox.getSelectionModel().clearSelection();
        filtroIngresoDesdePicker.setValue(null);
        filtroIngresoHastaPicker.setValue(null);
        cargarIngresos();
    }

    @FXML
    private void handleBorrarIngreso() {
        Ingreso ingreso = ingresosTable.getSelectionModel().getSelectedItem();
        if (ingreso == null) {
            statusLabel.setText("Selecciona un ingreso para borrarlo.");
            return;
        }

        try {
            ingresoDao.deleteById(ingreso.getId());
            recargarDatos();
            statusLabel.setText("Ingreso borrado correctamente.");
        } catch (SQLException exception) {
            statusLabel.setText("No se pudo borrar el ingreso seleccionado.");
        }
    }

    private void configurarTablas() {
        conceptoColumn.setCellValueFactory(new PropertyValueFactory<>("concepto"));
        importeColumn.setCellValueFactory(new PropertyValueFactory<>("importe"));
        fechaColumn.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        categoriaColumn.setCellValueFactory(new PropertyValueFactory<>("categoriaNombre"));

        ingresoConceptoColumn.setCellValueFactory(new PropertyValueFactory<>("concepto"));
        ingresoImporteColumn.setCellValueFactory(new PropertyValueFactory<>("importe"));
        ingresoFechaColumn.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        ingresoCategoriaColumn.setCellValueFactory(new PropertyValueFactory<>("categoriaNombre"));
    }

    private void cargarDatosIniciales() {
        try {
            categoriaComboBox.setItems(FXCollections.observableArrayList(categoriaDao.findByTipo("GASTO")));
            ingresoCategoriaComboBox.setItems(FXCollections.observableArrayList(categoriaDao.findByTipo("INGRESO")));
            filtroGastoCategoriaComboBox.setItems(FXCollections.observableArrayList(categoriaDao.findByTipo("GASTO")));
            filtroIngresoCategoriaComboBox.setItems(FXCollections.observableArrayList(categoriaDao.findByTipo("INGRESO")));
            recargarDatos();
            statusLabel.setText("CarteraContenta lista para registrar movimientos.");
        } catch (SQLException exception) {
            statusLabel.setText("Pendiente configurar MySQL: crea la base de datos con database/schema.sql.");
        }
    }

    private void recargarDatos() {
        cargarGastos();
        cargarIngresos();
        actualizarBalance();
    }

    private void cargarGastos() {
        try {
            Categoria categoria = filtroGastoCategoriaComboBox.getValue();
            LocalDate fechaDesde = filtroGastoDesdePicker.getValue();
            LocalDate fechaHasta = filtroGastoHastaPicker.getValue();
            validarRangoFechas(fechaDesde, fechaHasta);

            Integer categoriaId = categoria == null ? null : categoria.getId();
            gastosTable.setItems(FXCollections.observableArrayList(gastoDao.findByFiltros(categoriaId, fechaDesde, fechaHasta)));
        } catch (SQLException exception) {
            statusLabel.setText("No se pudieron cargar los gastos desde MySQL.");
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        }
    }

    private void cargarIngresos() {
        try {
            Categoria categoria = filtroIngresoCategoriaComboBox.getValue();
            LocalDate fechaDesde = filtroIngresoDesdePicker.getValue();
            LocalDate fechaHasta = filtroIngresoHastaPicker.getValue();
            validarRangoFechas(fechaDesde, fechaHasta);

            Integer categoriaId = categoria == null ? null : categoria.getId();
            ingresosTable.setItems(FXCollections.observableArrayList(ingresoDao.findByFiltros(categoriaId, fechaDesde, fechaHasta)));
        } catch (SQLException exception) {
            statusLabel.setText("No se pudieron cargar los ingresos desde MySQL.");
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        }
    }

    private void actualizarBalance() {
        try {
            BigDecimal totalIngresos = ingresoDao.getTotal();
            BigDecimal totalGastos = gastoDao.getTotal();
            BigDecimal balance = totalIngresos.subtract(totalGastos);

            totalIngresosLabel.setText(formatearEuros(totalIngresos));
            totalGastosLabel.setText(formatearEuros(totalGastos));
            balanceLabel.setText(formatearEuros(balance));
        } catch (SQLException exception) {
            totalIngresosLabel.setText("--");
            totalGastosLabel.setText("--");
            balanceLabel.setText("--");
        }
    }

    private Gasto crearGastoDesdeFormulario() {
        String concepto = conceptoField.getText().trim();
        if (concepto.isBlank()) {
            throw new IllegalArgumentException("El concepto es obligatorio.");
        }

        BigDecimal importe = leerImporte(importeField.getText());

        if (fechaPicker.getValue() == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }

        Categoria categoria = categoriaComboBox.getValue();
        if (categoria == null) {
            throw new IllegalArgumentException("Selecciona una categoria.");
        }

        return new Gasto(0, concepto, importe, fechaPicker.getValue(), categoria.getId(), categoria.getNombre());
    }

    private Ingreso crearIngresoDesdeFormulario() {
        String concepto = ingresoConceptoField.getText().trim();
        if (concepto.isBlank()) {
            throw new IllegalArgumentException("El concepto del ingreso es obligatorio.");
        }

        BigDecimal importe = leerImporte(ingresoImporteField.getText());

        if (ingresoFechaPicker.getValue() == null) {
            throw new IllegalArgumentException("La fecha del ingreso es obligatoria.");
        }

        Categoria categoria = ingresoCategoriaComboBox.getValue();
        if (categoria == null) {
            throw new IllegalArgumentException("Selecciona una categoria de ingreso.");
        }

        return new Ingreso(0, concepto, importe, ingresoFechaPicker.getValue(), categoria.getId(), categoria.getNombre());
    }

    private BigDecimal leerImporte(String textoImporte) {
        BigDecimal importe;
        try {
            importe = new BigDecimal(textoImporte.trim().replace(",", "."));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("El importe debe ser un numero valido.");
        }

        if (importe.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El importe debe ser mayor que cero.");
        }

        return importe.setScale(2, RoundingMode.HALF_UP);
    }

    private void limpiarFormularioGasto() {
        conceptoField.clear();
        importeField.clear();
        fechaPicker.setValue(LocalDate.now());
        categoriaComboBox.getSelectionModel().clearSelection();
    }

    private void limpiarFormularioIngreso() {
        ingresoConceptoField.clear();
        ingresoImporteField.clear();
        ingresoFechaPicker.setValue(LocalDate.now());
        ingresoCategoriaComboBox.getSelectionModel().clearSelection();
    }

    private String formatearEuros(BigDecimal cantidad) {
        return cantidad.setScale(2, RoundingMode.HALF_UP) + " EUR";
    }

    private void validarRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta) {
        if (fechaDesde != null && fechaHasta != null && fechaDesde.isAfter(fechaHasta)) {
            throw new IllegalArgumentException("La fecha desde no puede ser posterior a la fecha hasta.");
        }
    }
}
