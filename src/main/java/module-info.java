module org.example.prog2_uebung10_eileenvirginia {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.prog2_uebung10_eileenvirginia to javafx.fxml;
    exports org.example.prog2_uebung10_eileenvirginia;
}