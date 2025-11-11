package cz.zaksps.priklad1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class HelloController {

    @FXML
    private Label lblS1;

    @FXML
    private Label lblS2;

    @FXML
    private Label lblS3;

    @FXML
    private Label lblS4;

    @FXML
    private TextField txtAdd1;

    @FXML
    private TextField txtAdd2;

    @FXML
    private TextField txtAdd3;

    @FXML
    private TextField txtAdd4;

    @FXML
    private TextField txtMask1;

    @FXML
    private TextField txtMask2;

    @FXML
    private TextField txtMask3;

    @FXML
    private TextField txtMask4;

    @FXML
    void onBtnPressVypo(ActionEvent event) throws IOException {
        int s1,s2,s3,s4;
        s1 = Integer.parseInt(txtAdd1.getText()) & Integer.parseInt(txtMask1.getText());
        lblS1.setText(String.valueOf(s1));

        s2 = Integer.parseInt(txtAdd2.getText()) & Integer.parseInt(txtMask2.getText());
        lblS2.setText(String.valueOf(s2));

        s3 = Integer.parseInt(txtAdd3.getText()) & Integer.parseInt(txtMask3.getText());
        lblS3.setText(String.valueOf(s3));

        s4 = Integer.parseInt(txtAdd4.getText()) & Integer.parseInt(txtMask4.getText());
        lblS4.setText(String.valueOf(s4));

    }

}
