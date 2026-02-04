package com.dev_v3.Config.Controller;
import com.dev_v3.Config.Model.Entities.Vehicle;
import com.dev_v3.Config.Model.Repository.IVehicleRepository;
import com.dev_v3.Config.Model.Repository.VehicleRepositoryImpl;
import com.dev_v3.Config.View.MainFrame;
import org.bson.Document;
import javax.swing.JOptionPane;
import java.util.Date;

public class VehicleController {
    private MainFrame view;
    private IVehicleRepository repository;
    private VehicleRepositoryImpl repository2;
    private final double HOURLY_RATE = 40.0;

    public VehicleController(MainFrame view, IVehicleRepository repository) {
        this.view = view;
        this.repository = repository;
        this.view.btnSave.addActionListener(e -> handleSave());
        refreshList();
    }

    private void handleSave() {
        try {
            int hours = Integer.parseInt(view.txtHours.getText());
            double total = hours * HOURLY_RATE;

            // Creamos un documento para guardar todos los datos extra
            Document rentalDoc = new Document()
                    .append("cedula", view.txtID.getText())
                    .append("cliente", view.txtOwnerName.getText())
                    .append("email", view.txtEmail.getText())
                    .append("placa", view.txtPlate.getText())
                    .append("marca", view.txtBrand.getText())
                    .append("tipo", view.comboType.getSelectedItem().toString())
                    .append("horas", hours)
                    .append("total", total)
                    .append("fecha", new Date());

            // Nota: Aquí podrías adaptar tu Repositorio para que acepte este Document o un objeto Rental
            // Por ahora, usamos el repositorio para guardar este registro
            repository2.saveCustom(rentalDoc);

            JOptionPane.showMessageDialog(view, "¡Registro Exitoso!\nTotal a cobrar: $" + total);
            clearFields();
            refreshList();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Por favor, ingresa un número válido de horas.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        view.txtID.setText("");
        view.txtOwnerName.setText("");
        view.txtEmail.setText("");
        view.txtPlate.setText("");
        view.txtBrand.setText("");
        view.txtHours.setText("1");
    }

    private void refreshList() {
        view.listModel.clear();
        repository.findAll().forEach(view.listModel::addElement);
    }

}