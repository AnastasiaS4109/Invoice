package com.invoice.main.credentials;

import com.invoice.main.database.DbConnection;
import com.invoice.main.Main;
import com.invoice.main.Start;
import com.invoice.main.design.FxDesign;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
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

public class Login {
    private static final Logger logger = LogManager.getLogger(Login.class);

    TextField lgnTxtField;
    PasswordField pswTxtField;
    Button enter;

    public void start(Stage primaryStage) throws SQLException {
        logger.info("public void start(Stage primaryStage)");
        Stage stage = new Stage();
        stage.setTitle(Main.getProgramName());
        Label login = new Label(FxDesign.getLoginLabelText());
        Label password = new Label(FxDesign.getPasswordLabelText());
        login.setMaxWidth(80);
        login.setMinWidth(80);
        password.setMaxWidth(80);
        password.setMinWidth(80);
        lgnTxtField = new TextField();
        pswTxtField = new PasswordField();
        Credentials.addEventFiltersOnTextField(lgnTxtField, mouseHandlerLog, keyHandlerLog);
        Credentials.addEventFiltersOnTextField(pswTxtField, mouseHandlerLog, keyHandlerLog);
        lgnTxtField.setOnAction(e -> enableLoginButton());
        pswTxtField.setOnAction(e -> enableLoginButton());
        Label note = new Label(FxDesign.getNoteLabelText());
        note.setPadding(new Insets(0, 15, 0, 0));
        enter = new Button("Войти");
        enter.setDisable(true);
        setOnActionEnterButton(primaryStage, stage);
        VBox vboxLabels = new VBox(login, password);
        VBox vboxTextFields = new VBox(lgnTxtField, pswTxtField);
        vboxLabels.setId(FxDesign.getVbxId());
        vboxTextFields.setId(FxDesign.getVbxId());
        vboxLabels.setMaxWidth(100);
        vboxLabels.setMaxHeight(100);
        vboxTextFields.setMaxWidth(250);
        vboxTextFields.setMaxHeight(100);
        HBox hbox = new HBox(vboxLabels, vboxTextFields);
        hbox.setId(FxDesign.getHboxId());
        hbox.setMaxHeight(105);
        VBox vbox = new VBox(hbox, note, enter);
        vbox.setId(FxDesign.getVboxId());
        vbox.setMaxHeight(500);
        Scene scene = new Scene(vbox, FxDesign.getWidth(), FxDesign.getHeight());
        scene.getStylesheets().add((Objects.requireNonNull(this.getClass().getResource(FxDesign.getCss()))).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setOnCloseRequest((e) -> {
            primaryStage.close();
        });
    }

    public void enableLoginButton() {
        if (!lgnTxtField.getText().equals("") && !pswTxtField.getText().equals(""))
            enter.setDisable(false);
    }

    public void disableLoginButton() {
        if (lgnTxtField.getText().equals("") || pswTxtField.getText().equals(""))
            enter.setDisable(true);
    }

    EventHandler<MouseEvent> mouseHandlerLog = e -> {
        disableLoginButton();
    };
    EventHandler<KeyEvent> keyHandlerLog = e -> {
        disableLoginButton();
    };

    public void setOnActionEnterButton(Stage stage, Stage primaryStage) {
        enter.setOnAction(e -> {
            String login = lgnTxtField.getText();
            String password = pswTxtField.getText();
            try {
                if (verifyCredentials(login, password)) {
                    primaryStage.close();
                    new Main().start(stage);
                }
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });
    }

    public boolean verifyCredentials(String login, String password) throws SQLException {
        logger.info("public boolean verifyCredentials(String login, String password)");
        boolean verification ;
        try (Connection connection = DbConnection.createConnection(DbConnection.getDatabase())) {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("select * from login");
            if (rs.next()) {
                String loginDb = rs.getString(1);
                String passwordDb = rs.getString(2);
                if (login.equals(loginDb) && password.equals(passwordDb))
                    verification = true;
                else {
                    Start.openErrorMessage("Неверные логин и/или пароль. Укажите логин и пароль снова. ");
                    verification = false;
                }

            } else {
                Start.openErrorMessage("Логин и пароль не занесены в базу данных");
                verification = false;
            }
        }
        return verification;
    }
}
