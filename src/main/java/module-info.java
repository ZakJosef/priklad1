module cz.zaksps.priklad1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.zaksps.priklad1 to javafx.fxml;
    exports cz.zaksps.priklad1;
}