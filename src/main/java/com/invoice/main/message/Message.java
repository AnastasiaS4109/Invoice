package com.invoice.main.message;

import com.invoice.main.Main;
import javafx.application.Application;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Message extends Application {
    private static final Logger logger = LogManager.getLogger(Message.class);

    @Override
    public void start(Stage stage) throws Exception {
        logger.info("public void start(Stage primaryStage)");
        stage.setTitle(Main.getProgramName());
        StackPane stackPane= new StackPane();
    }
}
