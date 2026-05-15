package com.activitylogger.ui;

import com.activitylogger.interceptor.EventInterceptor;
import com.activitylogger.model.LogEntry;
import com.activitylogger.model.Patient;
import com.activitylogger.service.LogService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    @FXML private TabPane views;

    @FXML private TextField tfPaciente;
    @FXML private TextField tfApellidos;
    @FXML private TextField tfDni;
    @FXML private DatePicker dpNacimiento;
    @FXML private ComboBox<String> cbSexo;
    @FXML private TextField tfTelefono;
    @FXML private TextField tfEmail;
    @FXML private TextField tfDireccion;
    @FXML private Button btnRegistrarPaciente;
    @FXML private Button btnLimpiarPaciente;
    @FXML private Button btnActualizarPaciente;
    @FXML private Button btnEliminarPaciente;

    @FXML private TableView<Patient> tblPacientes;
    @FXML private TableColumn<Patient, String> colNombre;
    @FXML private TableColumn<Patient, String> colApellidos;
    @FXML private TableColumn<Patient, String> colDni;
    @FXML private TableColumn<Patient, String> colTelefono;
    @FXML private TableColumn<Patient, String> colEmail;

    @FXML private TextField tfPacienteCita;
    @FXML private ComboBox<String> cbEspecialidad;
    @FXML private TextField tfMedico;
    @FXML private DatePicker dpFechaCita;
    @FXML private ComboBox<String> cbTurno;
    @FXML private TextField tfMotivoCita;
    @FXML private TextArea taNotasCita;
    @FXML private Button btnAgendarCita;
    @FXML private Button btnLimpiarCita;

    @FXML private TextField tfPacienteAtencion;
    @FXML private TextField tfDiagnostico;
    @FXML private ComboBox<String> cbSeveridad;
    @FXML private TextField tfPresion;
    @FXML private TextField tfTemperatura;
    @FXML private TextArea taObservaciones;
    @FXML private TextArea taTratamiento;
    @FXML private Button btnRegistrarAtencion;
    @FXML private Button btnLimpiarAtencion;

    @FXML private TableView<LogEntry> tblLogs;
    @FXML private TableColumn<LogEntry, String> colHora;
    @FXML private TableColumn<LogEntry, String> colAccion;
    @FXML private TableColumn<LogEntry, String> colComponente;
    @FXML private TableColumn<LogEntry, String> colDetalle;
    @FXML private Label lblTotal;
    @FXML private Button btnLimpiarLogs;

    private final ObservableList<Patient> patients = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cbEspecialidad.getItems().addAll("Pediatría", "Cardiología", "Dermatología");
        cbSexo.getItems().addAll("Femenino", "Masculino", "Otro");
        cbTurno.getItems().addAll("Mañana", "Tarde", "Noche");
        cbSeveridad.getItems().addAll("Leve", "Moderada", "Alta", "Crítica");

        colHora.setCellValueFactory(c ->
            new javafx.beans.property.SimpleStringProperty(c.getValue().getTimestamp().format(DateTimeFormatter.ofPattern("HH:mm:ss")))
        );
        colAccion.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getAction()));
        colComponente.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getComponent()));
        colDetalle.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getDetail()));

        tblLogs.setItems(LogService.getInstance().getLogs());
        LogService.getInstance().getLogs().addListener((javafx.collections.ListChangeListener<LogEntry>) c ->
            lblTotal.setText("Total de acciones: " + LogService.getInstance().getLogs().size())
        );
        lblTotal.setText("Total de acciones: " + LogService.getInstance().getLogs().size());

        btnLimpiarLogs.setOnAction(e -> LogService.getInstance().clearAll());

        setupPatientsTable();
        btnRegistrarPaciente.setOnAction(e -> addPatient());
        btnActualizarPaciente.setOnAction(e -> updatePatient());
        btnEliminarPaciente.setOnAction(e -> deletePatient());
        btnLimpiarPaciente.setOnAction(e -> clearPatientForm());

        registerAll();
    }

    private void registerAll() {
        EventInterceptor.register(tfPaciente, "tf_paciente");
        EventInterceptor.register(tfApellidos, "tf_apellidos");
        EventInterceptor.register(tfDni, "tf_dni");
        EventInterceptor.register(dpNacimiento, "dp_nacimiento");
        EventInterceptor.register(cbSexo, "cb_sexo");
        EventInterceptor.register(tfTelefono, "tf_telefono");
        EventInterceptor.register(tfEmail, "tf_email");
        EventInterceptor.register(tfDireccion, "tf_direccion");
        EventInterceptor.register(btnRegistrarPaciente, "btn_registrar_paciente");
        EventInterceptor.register(btnLimpiarPaciente, "btn_limpiar_paciente");
        EventInterceptor.register(btnActualizarPaciente, "btn_actualizar_paciente");
        EventInterceptor.register(btnEliminarPaciente, "btn_eliminar_paciente");
        EventInterceptor.register(tblPacientes, "tbl_pacientes");

        EventInterceptor.register(tfPacienteCita, "tf_paciente_cita");
        EventInterceptor.register(cbEspecialidad, "cb_especialidad");
        EventInterceptor.register(tfMedico, "tf_medico");
        EventInterceptor.register(dpFechaCita, "dp_fecha_cita");
        EventInterceptor.register(cbTurno, "cb_turno");
        EventInterceptor.register(tfMotivoCita, "tf_motivo_cita");
        EventInterceptor.register(taNotasCita, "ta_notas_cita");
        EventInterceptor.register(btnAgendarCita, "btn_agendar_cita");
        EventInterceptor.register(btnLimpiarCita, "btn_limpiar_cita");

        EventInterceptor.register(tfPacienteAtencion, "tf_paciente_atencion");
        EventInterceptor.register(tfDiagnostico, "tf_diagnostico");
        EventInterceptor.register(cbSeveridad, "cb_severidad");
        EventInterceptor.register(tfPresion, "tf_presion");
        EventInterceptor.register(tfTemperatura, "tf_temperatura");
        EventInterceptor.register(taObservaciones, "ta_observaciones");
        EventInterceptor.register(taTratamiento, "ta_tratamiento");
        EventInterceptor.register(btnRegistrarAtencion, "btn_registrar_atencion");
        EventInterceptor.register(btnLimpiarAtencion, "btn_limpiar_atencion");

    }

    private void setupPatientsTable() {
        colNombre.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNombre()));
        colApellidos.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getApellidos()));
        colDni.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getDni()));
        colTelefono.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTelefono()));
        colEmail.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getEmail()));
        tblPacientes.setItems(patients);
        btnActualizarPaciente.setDisable(true);
        btnEliminarPaciente.setDisable(true);

        tblPacientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                fillPatientForm(newSel);
                btnActualizarPaciente.setDisable(false);
                btnEliminarPaciente.setDisable(false);
            } else {
                btnActualizarPaciente.setDisable(true);
                btnEliminarPaciente.setDisable(true);
            }
        });
    }

    private void addPatient() {
        Patient patient = buildPatientFromForm();
        if (patient == null) {
            return;
        }
        patients.add(patient);
        clearPatientForm();
    }

    private void updatePatient() {
        Patient selected = tblPacientes.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        Patient updated = buildPatientFromForm();
        if (updated == null) {
            return;
        }
        selected.setNombre(updated.getNombre());
        selected.setApellidos(updated.getApellidos());
        selected.setDni(updated.getDni());
        selected.setFechaNacimiento(updated.getFechaNacimiento());
        selected.setSexo(updated.getSexo());
        selected.setTelefono(updated.getTelefono());
        selected.setEmail(updated.getEmail());
        selected.setDireccion(updated.getDireccion());
        tblPacientes.refresh();
        clearPatientForm();
    }

    private void deletePatient() {
        Patient selected = tblPacientes.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        patients.remove(selected);
        clearPatientForm();
    }

    private Patient buildPatientFromForm() {
        String nombre = tfPaciente.getText();
        String apellidos = tfApellidos.getText();
        String dni = tfDni.getText();
        LocalDate nacimiento = dpNacimiento.getValue();
        String sexo = cbSexo.getValue();
        String telefono = tfTelefono.getText();
        String email = tfEmail.getText();
        String direccion = tfDireccion.getText();

        if (isBlank(nombre) || isBlank(apellidos) || isBlank(dni)) {
            return null;
        }
        return new Patient(nombre.trim(), apellidos.trim(), dni.trim(), nacimiento, sexo, safeTrim(telefono), safeTrim(email), safeTrim(direccion));
    }

    private void fillPatientForm(Patient patient) {
        tfPaciente.setText(patient.getNombre());
        tfApellidos.setText(patient.getApellidos());
        tfDni.setText(patient.getDni());
        dpNacimiento.setValue(patient.getFechaNacimiento());
        cbSexo.setValue(patient.getSexo());
        tfTelefono.setText(patient.getTelefono());
        tfEmail.setText(patient.getEmail());
        tfDireccion.setText(patient.getDireccion());
    }

    private void clearPatientForm() {
        tfPaciente.clear();
        tfApellidos.clear();
        tfDni.clear();
        dpNacimiento.setValue(null);
        cbSexo.getSelectionModel().clearSelection();
        tfTelefono.clear();
        tfEmail.clear();
        tfDireccion.clear();
        tblPacientes.getSelectionModel().clearSelection();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String safeTrim(String value) {
        return value == null ? "" : value.trim();
    }
}
