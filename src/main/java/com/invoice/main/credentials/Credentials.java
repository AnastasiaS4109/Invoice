package com.invoice.main.credentials;


import com.invoice.main.database.DbConnection;
import com.invoice.main.database.SqlTable;
import javafx.application.Application;;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.event.Event;

import java.nio.file.Files;
import java.nio.file.Paths;


public class Credentials extends Application {
    private static final String LOGS = "C:\\Windows\\System32\\tj-hc\\ucp\\q1";

    @Override
    public void start(Stage stage) throws Exception {

        if (!Paths.get(LOGS).toFile().exists() || Files.list(Paths.get(LOGS)).count() == 0 || Files.list(Paths.get(LOGS)).findAny().isEmpty() ||
                Files.list(Paths.get(LOGS)).findAny().get().toFile().length() == 0) {
            DbConnection.emptyTable(SqlTable.LOGIN.toString());
            new Verification().start(stage);
        } else {
            System.out.println("Here");
            new Verification().openNextVerificationWindow(stage);
        }

    }

    public static void addEventFiltersOnTextField(TextField textField, EventHandler mouseEventHandler, EventHandler
            keyEventHandler) {
        textField.addEventFilter(MouseEvent.MOUSE_PRESSED, mouseEventHandler);
        textField.addEventFilter(KeyEvent.KEY_RELEASED, keyEventHandler);
        textField.addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
    }
}

