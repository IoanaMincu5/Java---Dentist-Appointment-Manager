package gui;

import domain.Appointment;
import domain.Patient;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.AppointmentService;
import service.PatientService;
import service.ReportService;
import service.undo.*;
import repository.IRepository;

import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.stream.Collectors;

public class ClinicController {

    private PatientService patientService;
    private AppointmentService appointmentService;
    private ReportService reportService;
    private UndoRedoManager undoManager;

    private IRepository<Patient, Integer> patientRepo;
    private IRepository<Appointment, Integer> appointmentRepo;

    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, Integer> pIdCol;
    @FXML private TableColumn<Patient, String> pNameCol;
    @FXML private TableColumn<Patient, String> pEmailCol;
    @FXML private TableColumn<Patient, String> pPhoneCol;

    @FXML private TextField pNameField;
    @FXML private TextField pEmailField;
    @FXML private TextField pPhoneField;

    @FXML private TableView<Appointment> appointmentTable;
    @FXML private TableColumn<Appointment, Integer> aIdCol;
    @FXML private TableColumn<Appointment, Integer> aPatIdCol;
    @FXML private TableColumn<Appointment, String> aDateCol;
    @FXML private TableColumn<Appointment, String> aTimeCol;

    @FXML private TextField aPatIdField;
    @FXML private DatePicker aDatePicker;
    @FXML private TextField aTimeField;

    @FXML private TextField reportInputField;
    @FXML private TextArea reportOutputArea;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @FXML
    public void initialize() {
        pIdCol.setCellValueFactory(new PropertyValueFactory<>("ID"));
        pNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        pEmailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        pPhoneCol.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));

        aIdCol.setCellValueFactory(new PropertyValueFactory<>("ID"));
        aPatIdCol.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        aDateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        aTimeCol.setCellValueFactory(new PropertyValueFactory<>("time"));

        patientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                pNameField.setText(newSel.getName());
                pEmailField.setText(newSel.getEmail());
                pPhoneField.setText(newSel.getTelephoneNumber());
            }
        });

        appointmentTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                aPatIdField.setText(String.valueOf(newSel.getPatientId()));
                aTimeField.setText(newSel.getTime());
            }
        });
    }

    public void setServices(PatientService ps, AppointmentService as, ReportService rs,
                            UndoRedoManager um, IRepository<Patient, Integer> pr, IRepository<Appointment, Integer> ar) {
        this.patientService = ps;
        this.appointmentService = as;
        this.reportService = rs;
        this.undoManager = um;
        this.patientRepo = pr;
        this.appointmentRepo = ar;
        refreshTables();
    }

    @FXML
    public void addPatient() {
        try {
            patientService.addPatient(pNameField.getText(), pEmailField.getText(), pPhoneField.getText());
            refreshTables();
            clearPatientFields();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void updatePatient() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No patient selected");
            return;
        }
        try {
            patientService.updateByIDPatient(selected.getID(), pNameField.getText(), pEmailField.getText(), pPhoneField.getText());
            refreshTables();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void deletePatient() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No patient selected");
            return;
        }
        try {
            patientService.deletePatient(selected.getID());
            undoManager.addAction(new ActionRemove<>(patientRepo, selected));
            refreshTables();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void addAppointment() {
        try {
            int pid = Integer.parseInt(aPatIdField.getText());
            String dateStr = "";
            if (aDatePicker.getValue() != null) {
                dateStr = aDatePicker.getValue().format(dateFormatter);
            }
            String timeStr = aTimeField.getText();

            Appointment a = appointmentService.addAppointment(pid, dateStr, timeStr);
            undoManager.addAction(new ActionAdd<>(appointmentRepo, a));

            refreshTables();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void updateAppointment() {
        Appointment selected = appointmentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No appointment selected");
            return;
        }
        try {
            int newPatientId = Integer.parseInt(aPatIdField.getText());
            String dateStr = (aDatePicker.getValue() != null) ? aDatePicker.getValue().format(dateFormatter) : selected.getDate();
            String timeStr = aTimeField.getText();

            Appointment oldState = new Appointment(selected.getID(), selected.getPatientId(), selected.getDate(), selected.getTime());

            appointmentService.updateByIDAp(selected.getID(), newPatientId, dateStr, timeStr);

            Appointment newState = new Appointment(selected.getID(), newPatientId, dateStr, timeStr);

            undoManager.addAction(new ActionUpdate<>(appointmentRepo, oldState, newState));

            refreshTables();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void deleteAppointment() {
        Appointment selected = appointmentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No appointment selected");
            return;
        }
        try {
            appointmentService.deleteAp(selected.getID());
            undoManager.addAction(new ActionRemove<>(appointmentRepo, selected));
            refreshTables();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void handleUndo() {
        try {
            undoManager.undo();
            refreshTables();
        } catch (Exception e) {
            showError("Undo failed: " + e.getMessage());
        }
    }

    @FXML
    public void handleRedo() {
        try {
            undoManager.redo();
            refreshTables();
        } catch (Exception e) {
            showError("Redo failed: " + e.getMessage());
        }
    }


    @FXML
    public void showAppointmentsForPatient() {
        try {
            int id = Integer.parseInt(reportInputField.getText());
            StringBuilder sb = new StringBuilder("Appointments for Patient ID " + id + ":\n");
            reportService.getAppointmentsForPatient(id).forEach(a -> sb.append(a).append("\n"));
            reportOutputArea.setText(sb.toString());
        } catch (NumberFormatException e) {
            showError("Please enter a valid numeric Patient ID.");
        }
    }

    @FXML
    public void showAppointmentsAtTime() {
        String time = reportInputField.getText();
        StringBuilder sb = new StringBuilder("Appointments at time " + time + ":\n");
        reportService.getAppointmentsAtTime(time).forEach(a -> sb.append(a).append("\n"));
        reportOutputArea.setText(sb.toString());
    }

    @FXML
    public void showTotalAppointments() {
        StringBuilder sb = new StringBuilder("Total Appointments per Patient:\n");
        reportService.getAppointmentsCountPerPatient().forEach((name, count) ->
                sb.append(name).append(": ").append(count).append("\n"));
        reportOutputArea.setText(sb.toString());
    }


    private void refreshTables() {
        if (patientService != null)
            patientTable.setItems(FXCollections.observableArrayList(patientService.getAll()));
        if (appointmentService != null)
            appointmentTable.setItems(FXCollections.observableArrayList(appointmentService.getAllAp()));
    }

    private void clearPatientFields() {
        pNameField.clear();
        pEmailField.clear();
        pPhoneField.clear();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.show();
    }
}