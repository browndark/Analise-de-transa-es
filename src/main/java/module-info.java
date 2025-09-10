module com.livraria.tarefa4 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.livraria.tarefa4 to javafx.fxml;
    exports com.livraria.tarefa4;
}
+