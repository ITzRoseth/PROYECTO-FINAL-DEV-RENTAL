package com.dev_v3;

import com.dev_v3.Config.Controller.VehicleController;
import com.dev_v3.Config.Model.Repository.VehicleRepositoryImpl;
import com.dev_v3.Config.View.MainFrame;
import com.formdev.flatlaf.FlatLightLaf;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        FlatLightLaf.setup(); // Estética profesional
        MainFrame view = new MainFrame();
        VehicleRepositoryImpl model = new VehicleRepositoryImpl();
        new VehicleController(view, model);
        view.setVisible(true);
    }
}