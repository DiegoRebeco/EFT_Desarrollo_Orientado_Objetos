package org.example.controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.dao.MarcialDAO;
import org.example.dao.MarcialSQLDAO;
import org.example.dao.PersistenciaException;
import org.example.model.ClaseGrupal;
import org.example.model.ClaseIndividual;
import org.example.model.ClaseMarcial;
import org.example.model.Estudiante;

import java.sql.SQLException;
import java.util.Locale;

public class MainController {

    private final MarcialDAO dao = new MarcialSQLDAO();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML private ChoiceBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtDuracionMeses;
    @FXML private TextField txtMesesCursados;
    @FXML private TextField txtArteMarcial;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtEdad;
    @FXML private ChoiceBox<String> cbCinturon;
    @FXML private TextField txtExperiencia;

    @FXML private CheckBox chkPruebaIngreso;
    @FXML private CheckBox chkSalaPrivada;

    @FXML private TextField txtDuracionSparring;
    @FXML private TextField txtIntegrantes;

    @FXML private TableView<ClaseMarcial> tablaClase;
    @FXML private TableColumn<ClaseMarcial, Integer> colId;
    @FXML private TableColumn<ClaseMarcial, String> colCodigo;
    @FXML private TableColumn<ClaseMarcial, String> colTipo;
    @FXML private TableColumn<ClaseMarcial, Integer> colDuracionMeses;
    @FXML private TableColumn<ClaseMarcial, Integer> colMesesCursados;
    @FXML private TableColumn<ClaseMarcial, String> colArteMarcial;
    @FXML private TableColumn<ClaseMarcial, String> colCosto;
    @FXML private TableColumn<ClaseMarcial, String> colEstado;

    @FXML private TableView<Estudiante> tablaEstudiante;
    @FXML private TableColumn<Estudiante, String> colRut;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, String> colApellido;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TableColumn<Estudiante, String> colCinturon;
    @FXML private TableColumn<Estudiante, Integer> colExperiencia;


    @FXML private Button btnCancelar;
    @FXML private Button btnRegistrar;

    @FXML private Label lblMensaje;

    private ClaseMarcial claseEnEdicion;
    private Estudiante EstudianteEnEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(ClaseIndividual.TIPO, ClaseGrupal.TIPO));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        cbCinturon.setItems(FXCollections.observableArrayList("blanco","rojo","negro"));
        cbCinturon.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colDuracionMeses.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDuracionMeses()));
        colMesesCursados.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getMesesCursados()));
        colArteMarcial.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getArteMarcial()));
        colCosto.setCellValueFactory(c -> new SimpleStringProperty(formatearCosto(c.getValue().calcularCosto())));
        colEstado.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEstado()));

        colRut.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getRut()));
        colNombre.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getNombre()));
        colApellido.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getApellido()));
        colEdad.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getEdad()));
        colCinturon.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCinturon()));
        colExperiencia.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getExperiencia()));

        tablaClase.setPlaceholder(new Label("No hay clases para mostrar"));

        limpiar();
        cargarTabla();
    }

    private boolean hayDao() {
        if (dao == null) {
            mostrarError("Aún no hay una implementación de MarcialDAO en el MainController");
            return false;
        }
        return true;
    }

    @FXML void onRegistrar() {
        if (!hayDao()) {
            return;
        }
        ClaseMarcial clase;
        try {
            clase = crearClaseDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }
        Estudiante estudiante;
        try {
            estudiante = crearClaseFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (claseEnEdicion == null) {
                dao.insertar(clase);
                cargarTabla();
                limpiar();
                mostrarExito(describir(clase) + " registrada correctamente.");
            } else {
                clase.setId(claseEnEdicion.getId());
                dao.actualizar(clase);
                cargarTabla();
                limpiar();
                mostrarExito(describir(clase) + " actualizada correctamente.");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onActualizar() {
        ClaseMarcial seleccionada = tablaClase.getSelectionModel().getSelectedItem();
        Estudiante seleccionado = tablaEstudiante.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarError("Selecciona una clase de la tabla clase para editar.");
            return;
        }
        if (seleccionado == null) {
            mostrarError("Selecciona una clase de la tabla estudiante para editar.");
            return;
        }

        claseEnEdicion = seleccionada;
        cbTipo.setValue(seleccionada.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(seleccionada.getCodigo());
        txtDuracionMeses.setText(String.valueOf(seleccionada.getDuracionMeses()));
        txtMesesCursados.setText(String.valueOf(seleccionada.getMesesCursados()));
        txtArteMarcial.setText(String.valueOf(seleccionada.getArteMarcial()));
        if (seleccionada instanceof ClaseIndividual individual) {
            chkPruebaIngreso.setSelected(individual.isPrueba_ingreso());
            chkSalaPrivada.setSelected(individual.SalaPrivada());
        } else if (seleccionada instanceof ClaseGrupal grupal) {
            txtIntegrantes.setText(String.valueOf(grupal.getIntegrantes()));
            txtDuracionSparring.setText(String.valueOf(grupal.getDuracion_sparring()));
        }

        EstudianteEnEdicion = seleccionado;
        cbCinturon.setValue(seleccionado.getCinturon());
        cbCinturon.setDisable(true);
        txtRut.setText(seleccionado.getRut());
        txtNombre.setText(seleccionado.getNombre());
        txtApellido.setText(seleccionado.getApellido());
        txtEdad.setText(String.valueOf(seleccionado.getEdad()));
        txtExperiencia.setText(String.valueOf(seleccionado.getExperiencia()));

        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtCodigo.requestFocus();
        mostrarInfo("Editando " + describir(seleccionada)
                + ". Modifica los datos y presiona Guardar cambios.");
    }


    @FXML
    private void onCancelar() {
        limpiar();
        mostrarInfo("Edición cancelada.");
    }

    @FXML
    private void onEliminar() {
        if (!hayDao()) {
            return;
        }
        ClaseMarcial seleccionada = tablaClase.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarError("Selecciona una clase de la tabla estudiante para eliminar.");
            return;
        }

        Estudiante seleccionado = tablaEstudiante.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona una clase de la tabla estudiante para eliminar.");
            return;
        }
        try {
            dao.eliminar(seleccionada.getId());
            if (claseEnEdicion != null && claseEnEdicion.getId() == seleccionada.getId()) {
                limpiar();
            }
            cargarTabla();
            mostrarExito(describir(seleccionada) + " eliminada correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private ClaseMarcial crearClaseDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de clase.");
        }

        String codigo = txtCodigo.getText();
        int duracion = entero(txtDuracionMeses.getText(), "La duración debe ser un número entero.");
        int meses_cursados = entero(txtMesesCursados.getText(), "Los meses cursados deben ser un número entero.");
        String arte = txtArteMarcial.getText();


        if (ClaseIndividual.TIPO.equals(tipo)) {
            ClaseIndividual individual = new ClaseIndividual(codigo, duracion, meses_cursados, arte);
            if (chkSalaPrivada.isSelected() || !individual.esValida()) {
                throw new IllegalArgumentException("El estudiante no aprobó la prueba de ingreso");
            }
            return individual;
        }

        int integrantes = entero(txtIntegrantes.getText(), "La cantidad de integrantes debe ser un número entero.");
        int sparring = entero(txtDuracionSparring.getText(), "La duración del sparring debe ser un número entero");
        return new ClaseGrupal(codigo, duracion, meses_cursados, arte, integrantes, sparring);
    }

    private Estudiante crearClaseFormulario() {
        String cinturon = cbCinturon.getValue();
        if (cinturon == null){
            throw new IllegalArgumentException("Selecciona el cinturon del estudiante");
        }
        String rut = txtRut.getText();
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        int edad = entero(txtEdad.getText(), "La edad debe ser un número entero");
        int experiencia = entero(txtExperiencia.getText(), "La experiencia debe ser un número entero");

        return new Estudiante(rut,nombre,apellido,edad,cinturon,experiencia);
    }

    private int entero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private String formatearCosto(double costo) {
        return String.format(LOCALE_CL, "$%,.0f", costo);
    }

    private String describir(ClaseMarcial clase) {
        return clase.getCodigo() + " (" + clase.getTipo() + ")";
    }

    private void cargarTabla() {
        if (!hayDao()) {
            tablaClase.getItems().clear();
            return;
        }
        if (!hayDao()) {
            tablaEstudiante.getItems().clear();
            return;
        }

        try {
            tablaClase.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
        } catch (PersistenciaException e) {
            tablaClase.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void limpiar() {
        claseEnEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        cbCinturon.setValue(null);
        txtCodigo.clear();
        txtDuracionMeses.clear();
        txtMesesCursados.clear();
        txtArteMarcial.clear();
        chkPruebaIngreso.setSelected(false);
        chkSalaPrivada.setSelected(false);
        txtIntegrantes.clear();
        txtDuracionSparring.clear();
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtEdad.clear();
        txtExperiencia.clear();
        btnRegistrar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tablaClase.getSelectionModel().clearSelection();
    }

    private void actualizarCamposPorTipo() {
        boolean esIndividual = ClaseIndividual.TIPO.equals(cbTipo.getValue());
        boolean esGrupal = ClaseGrupal.TIPO.equals(cbTipo.getValue());
        chkPruebaIngreso.setDisable(!esIndividual);
        chkSalaPrivada.setDisable(!esIndividual);
        txtIntegrantes.setDisable(!esGrupal);
        txtDuracionSparring.setDisable(!esGrupal);
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

}
