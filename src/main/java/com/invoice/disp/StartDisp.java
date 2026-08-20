package com.invoice.disp;

import com.invoice.disp.types.DispType;
import com.invoice.main.design.FxDesign;
import com.invoice.main.Main;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.sql.SQLException;
import java.util.Objects;

public class StartDisp extends Application {
    private static final Logger logger = LogManager.getLogger(StartDisp.class);

    public void start(Stage primaryStage) {
        logger.info("public void start(Stage primaryStage)");
        primaryStage.setTitle(Main.getProgramName());
        FileChooser fileChooser = new FileChooser();
        VBox vBox = new VBox();
        for (DispType dispType : DispButton.getDispTypes()) {
            DispButton dispButton = new DispButton(dispType.getName());
            dispButton.setStyle(FxDesign.getButtonWidth());
            dispButton.setOnButtonClick(primaryStage, fileChooser, dispType);
            vBox.getChildren().add(dispButton);
        }
        Button buttonInitPage = new Button(FxDesign.getReturnToStart());
        buttonInitPage.setOnAction(e -> {
            Stage stage = new Stage();
            try {
                new Main().start(stage);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            primaryStage.close();
        });

        vBox.getChildren().add(buttonInitPage);
        vBox.setId(FxDesign.getVboxId());
        Scene scene = new Scene(vBox, FxDesign.getWidth(), FxDesign.getHeight());
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource(FxDesign.getCss())).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setOnCloseRequest(e ->
                primaryStage.close()
        );
    }
}

