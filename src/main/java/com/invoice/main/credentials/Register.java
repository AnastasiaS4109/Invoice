package com.invoice.main.credentials;

import com.invoice.main.Main;
import com.invoice.main.database.DbConnection;
import com.invoice.main.database.SqlTable;
import com.invoice.main.design.FxDesign;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Register extends Application {
    private static final Logger logger = LogManager.getLogger(Register.class);
    TextField loginTextField;
    TextField passwordTextField;
    Label loginMessage;
    Label passwordMessage;
    Button register;

    @Override
    public void start(Stage primaryStage) throws Exception {
        logger.info("public void start(Stage primaryStage)");
        Stage stage = new Stage();
        stage.setTitle(Main.getProgramName());
        Label login = new Label(FxDesign.getLoginLabelText());
        Label password = new Label(FxDesign.getPasswordLabelText());
        login.setPrefWidth(70);
        password.setPrefWidth(70);
        loginTextField = new TextField();
        passwordTextField = new TextField();
        loginMessage = new Label();
        passwordMessage = new Label();
        loginMessage.setId(FxDesign.getMsgLabelId());
        passwordMessage.setId(FxDesign.getMsgLabelId());
        Label note = new Label(FxDesign.getNoteLabelText());
        note.setPadding(new Insets(0, 15, 0, 0));
        register = new Button("Зарегистрировать");
        register.setDisable(true);
        setActionOnRegistButton(primaryStage, stage, register);
        Credentials.addEventFiltersOnTextField(loginTextField, mouseHandlerReg, keyHandlerReg);
        Credentials.addEventFiltersOnTextField(passwordTextField, mouseHandlerReg, keyHandlerReg);
        loginTextField.setOnAction(e -> enableRegistButton());
        passwordTextField.setOnAction(e -> enableRegistButton());
        VBox vboxLabels = new VBox(login, password);
        VBox vboxTextFields = new VBox(loginTextField, loginMessage, passwordTextField, passwordMessage);
        vboxLabels.setId(FxDesign.getVbxId());
        vboxTextFields.setId(FxDesign.getVbxId());
        vboxLabels.setStyle("-fx-alignment: top-right;");
        vboxTextFields.setStyle("-fx-alignment: top-center;");
        vboxTextFields.setPrefWidth(215);
        vboxTextFields.setMaxWidth(215);
        vboxLabels.setStyle("-fx-spacing: 50;");
        vboxTextFields.setStyle("-fx-padding: 10,0,0,0");
        HBox hbox = new HBox(vboxLabels, vboxTextFields);
        hbox.setId(FxDesign.getHboxId());
        hbox.setStyle("-fx-padding: 20 120 20 20");
        hbox.setMaxHeight(265);
        VBox vbox = new VBox(hbox, note, register);
        vbox.setId(FxDesign.getVboxId());
        vbox.setMaxHeight(500);
        Scene scene = new Scene(vbox, FxDesign.getWidth(), FxDesign.getHeight());
        scene.getStylesheets().add((Objects.requireNonNull(this.getClass().getResource(FxDesign.getCss()))).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        primaryStage.setOnCloseRequest((e) -> {
            primaryStage.close();
        });
    }

    public void verifyLoginTextField(String loginText, Matcher lettersAndNumbersOnlyLogin) {
        logger.info("public void verifyLoginTextField(String loginText, Matcher lettersAndNumbersOnlyLogin)");
        if (!loginText.equals("")) {
            if (loginText.length() < 4) {
                loginMessage.setText("Логин должен содержать не менее 4-х символов");
            } else if (!lettersAndNumbersOnlyLogin.matches()) {
                loginMessage.setText("Логин должен содержать только буквы!");
            } else {
                loginMessage.setGraphic(null);
                loginMessage.setStyle("-fx-border-color:transparent;");
                loginMessage.setStyle("-fx-background-color:transparent;");
                loginMessage.setText("");
            }
        }
    }

    public void setActionOnRegistButton(Stage primaryStage, Stage stage, Button button) {
        button.setOnAction(e -> {
                    String login = loginTextField.getText();
                    Pattern p1 = Pattern.compile("^[a-zA-Z]+$");
                    String psw = passwordTextField.getText();
                    Pattern p2 = Pattern.compile("^[0-9]+$");
                    Matcher lettersInLoginOnly = p1.matcher(login);
                    Matcher numbersInPasswordOnly = p2.matcher(psw);
                    verifyLoginTextField(login, lettersInLoginOnly);
                    verifyPasswordTextField(psw, numbersInPasswordOnly);
                    if (loginMessage.getText().isEmpty() && passwordMessage.getText().isEmpty()) {
                        try {
                            DbConnection.insert(SqlTable.LOGIN.toString(), new HashMap<>(Map.of(login, psw)));
                        } catch (SQLException ex) {
                            throw new RuntimeException(ex);
                        }
                        primaryStage.close();
                        try {
                            new Login().start(stage);
                        } catch (SQLException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                }
        );
    }

    public void verifyPasswordTextField(String pswText,  Matcher numbersInPasswordOnly) {
        logger.info("");
        if (!pswText.equals("")) {
            if (pswText.length() < 5) {
                passwordMessage.setText("Ваш пароль должен содержать не менее 5-ми символов");
            } else if (!numbersInPasswordOnly.matches()) {
                passwordMessage.setText("Пароль должен содержать только цифры!");
            }  else {
                passwordMessage.setGraphic(null);
                passwordMessage.setStyle("-fx-border-color:transparent;");
                passwordMessage.setStyle("-fx-background-color:transparent;");
                passwordMessage.setText("");
            }
        }
    }


    public void enableRegistButton() {
        if (!loginTextField.getText().isEmpty() && !passwordTextField.getText().isEmpty())
            register.setDisable(false);

    }

    public void disableRegistButton() {
        if (loginTextField.getText().isEmpty() || passwordTextField.getText().isEmpty())
            register.setDisable(true);
    }

    EventHandler<MouseEvent> mouseHandlerReg = e -> {
        disableRegistButton();
    };
    EventHandler<KeyEvent> keyHandlerReg = e -> {
        disableRegistButton();
    };
}
