package com.invoice.main.credentials;

import com.invoice.main.Main;
import com.invoice.main.database.DbConnection;
import com.invoice.main.design.FxDesign;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

public class Verification {
     ComboBox moList;
    Label password;
    PasswordField pswField;
    Label passwordMessage;
    Button enter;

    public void start(Stage primaryStage) throws SQLException {
        Stage stage = new Stage();
        stage.setTitle(Main.getProgramName());
        VBox vbox = new VBox();
        vbox.setId(FxDesign.getVboxId());
        HBox hbox = new HBox();
        hbox.setId(FxDesign.getHboxId());
        hbox.setStyle("-fx-padding: 20 110 20 20;");
        moList = setComboBox();
        Label password = new Label("Пароль");
        password.setMaxWidth(70);
        pswField = new PasswordField();
        Credentials.addEventFiltersOnTextField(pswField, mouseHandlerLog, keyHandlerLog);
        pswField.setOnAction(e -> enableVerifyButton());
        passwordMessage = new Label();
        passwordMessage.setId(FxDesign.getMsgLabelId());
        enter = new Button("Проверить");
        enter.setDisable(true);
        setOnActionVerifyButton(stage, primaryStage);
        hbox.getChildren().addAll(password, pswField);
        vbox.getChildren().addAll(moList, hbox, passwordMessage, enter);
        Scene scene = new Scene(vbox, FxDesign.getWidth(), FxDesign.getHeight());
        scene.getStylesheets().add((Objects.requireNonNull(this.getClass().getResource(FxDesign.getCss()))).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setOnCloseRequest((e) -> {
            primaryStage.close();
        });
    }

    public ComboBox setComboBox() {
        ComboBox comboBox = new ComboBox();
        comboBox.getItems().add("");
        comboBox.getItems().add("600048 ГБУЗ ПСКОВСКАЯ МБ");
        comboBox.getItems().add("600002 ГБУЗ ПОКОД");
        comboBox.getItems().add("600007 ГБУЗ ПСКОВСКАЯ ГОРОДСКАЯ БОЛЬНИЦА");
        comboBox.getItems().add("600135 ГБУЗ ПСКОВСКАЯ ОБЛАСТНАЯ ИНФЕКЦИОННАЯ КЛИНИЧЕСКАЯ БОЛЬНИЦА");
        comboBox.getItems().add("600006 ГБУЗ ПСКОВСКИЙ ПЕРИНАТАЛЬНЫЙ ЦЕНТР");
        comboBox.getItems().add("600033 ГБУЗ ГДОВСКАЯ РБ");
        comboBox.getItems().add("600045 ГБУЗ ПЕЧОРСКАЯ РАБ");
        comboBox.getItems().add("600047 ГБУЗ ПОРХОВСКАЯ МБ");
        comboBox.getItems().add("600041 ГБУЗ НОВОСОКОЛЬНИЧЕСКАЯ МБ");
        comboBox.getItems().add("600053 ГБУЗ СТРУГО-КРАСНЕНСКАЯ МБ");
        comboBox.getItems().add("600031 ГБУЗ БЕЖАНИЦКАЯ МБ");
        comboBox.getItems().add("600042 ГБУЗ ОПОЧЕЦКАЯ МБ");
        comboBox.getItems().add("600003 ГБУЗ КВД");
        comboBox.getItems().add("600039 ГБУЗ НЕВЕЛЬСКАЯ МБ");
        comboBox.getItems().add("600052 ГБУЗ СЕБЕЖСКАЯ РБ");
        comboBox.getItems().add("600015 ГБУЗ ДОКБ");
        comboBox.getItems().add("600021 ГБУЗ ВЕЛИКОЛУКСКАЯ МБ");
        comboBox.getItems().add("600050 ГБУЗ ПУШКИНОГОРСКАЯ МБ");
        comboBox.getItems().add("600034 ГБУЗ ДЕДОВИЧСКАЯ РБ");
        comboBox.getItems().add("600023 ГБУЗ ВЕЛИКОЛУКСКАЯ ДГБ");
        return comboBox;
    }

    public void setOnActionVerifyButton(Stage stage, Stage primaryStage) {
        enter.setOnAction(e -> {
            String codeMo = String.valueOf(moList.getValue()).substring(0, 7);
            String password = pswField.getText();
            if (verifyPassword(codeMo, password)) {
                primaryStage.close();
                openNextVerificationWindow(stage);
            }
        });
    }

    public void openNextVerificationWindow(Stage stage) {
        try (Connection connection = DbConnection.createConnection(DbConnection.getDatabase());
             Statement stm = connection.createStatement()) {
            stage.setTitle(Main.getProgramName());
            ResultSet rs = stm.executeQuery("select * from login");
            if (rs.next())
                new Login().start(stage);
            else
                new Register().start(stage);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public boolean verifyPassword(String codeMo, String password) {
        switch (codeMo) {
            case "600007":
                passwordMessage.setText(!password.equals("!ng2d1?s4^R") ? "Пароль указан неверно" : "");
                break;
            case "600053":
                passwordMessage.setText(!password.equals("28!?%akf1$F") ? "Пароль указан неверно" : "");
                break;
            case "600045":
                passwordMessage.setText(!password.equals("?sfaR#783k7<qU") ? "Пароль указан неверно" : "");
                break;
        }
        return passwordMessage.getText().isEmpty();
    }

    public void enableVerifyButton() {
        if (!String.valueOf(moList.getValue()).isEmpty() && !pswField.getText().isEmpty())
            enter.setDisable(false);
    }

    public void disableVerifyButton() {
        if (String.valueOf(moList.getValue()).isEmpty() || pswField.getText().isEmpty())
            enter.setDisable(true);
    }

    EventHandler<MouseEvent> mouseHandlerLog = e -> {
        disableVerifyButton();
    };
    EventHandler<KeyEvent> keyHandlerLog = e -> {
        disableVerifyButton();
    };
}
