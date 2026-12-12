module com.mycompany.calculadoraindicemc {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.calculadoraindicemc to javafx.fxml;
    opens com.mycompany.calculadoraindicemc.controller to javafx.fxml;
    opens com.mycompany.calculadoraindicemc.model to javafx.base;

    exports com.mycompany.calculadoraindicemc;
    exports com.mycompany.calculadoraindicemc.controller;
    exports com.mycompany.calculadoraindicemc.model;
    exports com.mycompany.calculadoraindicemc.dao;
    exports com.mycompany.calculadoraindicemc.dao.impl;
}