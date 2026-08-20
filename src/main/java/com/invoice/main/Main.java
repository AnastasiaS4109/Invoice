package com.invoice.main;

import com.invoice.disp.StartDisp;
import com.invoice.main.design.FxDesign;
import java.sql.SQLException;
import java.util.Objects;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Main extends Application {
    private static final Logger logger = LogManager.getLogger(Main.class);

    enum Type {OSN_ONKO_INOGOR, DISP, VMP}

    private static Type invoiceType;
    private static final String programName = "Программа по формированию счетов-фактур и реестров пациентов в формате .xls на основе .xml реестров медицинских услуг";

    public Main() {
    }

    public static final String getProgramName() {
        return programName;
    }



    public void start(Stage primaryStage) throws SQLException {
        logger.info("public void start(Stage primaryStage)");
        primaryStage.setTitle(programName);
        Stage stage = new Stage();
        Button osnOnkoInogor = new Button("Основной счет, онко счет, счета по иногородним пациентам");
        Button dispensary = new Button("Диспансеризация");
        Button vmp = new Button("Высокотехнологичная медицинская помощь");
        osnOnkoInogor.setStyle(FxDesign.getButtonWidth());
        dispensary.setStyle(FxDesign.getButtonWidth());
        vmp.setStyle(FxDesign.getButtonWidth());
        osnOnkoInogor.setOnAction((e) -> {
            primaryStage.close();
            invoiceType = Type.OSN_ONKO_INOGOR;
            (new Start()).start(stage);
        });
        dispensary.setOnAction((e) -> {
            primaryStage.close();
            invoiceType = Type.DISP;
            (new StartDisp()).start(stage);
        });
        vmp.setOnAction((e) -> {
            primaryStage.close();
            invoiceType = Type.VMP;
            new Start().start(stage);
        });
        VBox vBox = new VBox(osnOnkoInogor, dispensary, vmp);
        vBox.setId(FxDesign.getVboxId());
        Scene scene = new Scene(vBox, FxDesign.getWidth(), FxDesign.getHeight());
        scene.getStylesheets().add((Objects.requireNonNull(this.getClass().getResource(FxDesign.getCss()))).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        primaryStage.setOnCloseRequest((e) -> {
            primaryStage.close();

        });
    }

    public static Type getInvoiceType() {
        return invoiceType;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
