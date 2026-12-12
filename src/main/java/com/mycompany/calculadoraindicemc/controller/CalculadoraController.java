package com.mycompany.calculadoraindicemc.controller;

import com.mycompany.calculadoraindicemc.dao.RegistroIMCDAO;
import com.mycompany.calculadoraindicemc.dao.impl.RegistroIMCDAOImpl;
import com.mycompany.calculadoraindicemc.model.RegistroIMC;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CalculadoraController {

    @FXML
    private TextField txtPeso;

    @FXML
    private TextField txtEstatura;

    @FXML
    private Label lblMensaje;

    @FXML
    private Button btnCalcular;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblClasificacion;

    @FXML
    private Button btnEliminar;

    @FXML
    private TableView<RegistroIMC> tablaRegistros;

    @FXML
    private TableColumn<RegistroIMC, Double> colPeso;

    @FXML
    private TableColumn<RegistroIMC, Double> colEstatura;

    @FXML
    private TableColumn<RegistroIMC, Double> colIMC;

    @FXML
    private TableColumn<RegistroIMC, String> colClasificacion;

    private final RegistroIMCDAO registroDAO = new RegistroIMCDAOImpl();
    private final ObservableList<RegistroIMC> listaObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colEstatura.setCellValueFactory(new PropertyValueFactory<>("estatura"));
        colIMC.setCellValueFactory(new PropertyValueFactory<>("imc"));
        colClasificacion.setCellValueFactory(new PropertyValueFactory<>("clasificacion"));
        tablaRegistros.setItems(listaObservable);
        refrescarHistorial();
    }

    @FXML
    private void calcularIMC() {
        lblMensaje.setText("");

        try {
            double peso = Double.parseDouble(txtPeso.getText().trim().replace(",", "."));
            double estatura = Double.parseDouble(txtEstatura.getText().trim().replace(",", "."));

            if (peso <= 0 || estatura <= 0) {
                lblMensaje.setText("Ingresa valores mayores que cero.");
                return;
            }

            double imc = peso / (estatura * estatura);
            double imcRedondeado = Math.round(imc * 100.0) / 100.0;
            String clasificacion = obtenerClasificacion(imcRedondeado);

            RegistroIMC nuevoRegistro = new RegistroIMC(peso, estatura, imcRedondeado, clasificacion);
            registroDAO.guardar(nuevoRegistro);

            lblResultado.setText(String.format("%.2f", imcRedondeado));
            lblClasificacion.setText(clasificacion);
            actualizarEstiloBadge(clasificacion);
            refrescarHistorial();

        } catch (NumberFormatException e) {
            lblMensaje.setText("Escribe números válidos (ej. 70.5 y 1.75).");
        }
    }

    @FXML
    private void onLimpiar() {
        txtPeso.clear();
        txtEstatura.clear();
        lblMensaje.setText("");
        lblResultado.setText("--.-");
        lblClasificacion.setText("Sin calcular");
        actualizarEstiloBadge("Sin calcular");
    }

    @FXML
    private void onEliminarRegistro() {
        RegistroIMC seleccionado = tablaRegistros.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            registroDAO.eliminar(seleccionado);
            lblMensaje.setText("");
            refrescarHistorial();
        } else {
            lblMensaje.setText("Selecciona un registro de la tabla para eliminar.");
        }
    }

    private void refrescarHistorial() {
        listaObservable.setAll(registroDAO.listarTodos());
    }

    private String obtenerClasificacion(double imc) {
        if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }

    private void actualizarEstiloBadge(String clasificacion) {
        lblClasificacion.getStyleClass().removeAll(
                "badge-neutral", "badge-normal", "badge-warning", "badge-danger"
        );
        if ("Peso normal".equals(clasificacion)) {
            lblClasificacion.getStyleClass().add("badge-normal");
        } else if ("Bajo peso".equals(clasificacion) || "Sobrepeso".equals(clasificacion)) {
            lblClasificacion.getStyleClass().add("badge-warning");
        } else if ("Obesidad".equals(clasificacion)) {
            lblClasificacion.getStyleClass().add("badge-danger");
        } else {
            lblClasificacion.getStyleClass().add("badge-neutral");
        }
    }
}
