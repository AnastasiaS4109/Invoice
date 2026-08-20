package com.invoice.main;

import com.invoice.main.design.FxDesign;
import com.invoice.main.message.Java;
import com.invoice.main.message.Xls;
import com.invoice.osn_onko_inogorod.xls.XlsExport;
import com.invoice.vmp.StartVmp;
import com.invoice.vmp.XlsExportVmp;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.FileChooser;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.xml.sax.SAXException;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.Objects;

public class Start extends Application {
    private static final Logger logger = LogManager.getLogger(Start.class);
    static StringBuilder message = new StringBuilder("");

    @Override
    public void start(Stage primaryStage) {
        logger.info("public void start(Stage primaryStage)");
        primaryStage.setTitle(Main.getProgramName());
        FileChooser fileChooser = new FileChooser();
        Button button = new Button(Java.getChooseXmlFileText());

        button.setOnAction(e -> {
            File selectedFile = fileChooser.showOpenDialog(primaryStage);
            if (selectedFile == null) {
                handleMistake(primaryStage, FxDesign.getLabelId(), Java.getFileHasNotBeenChosenMessage());
            } else if (!getFileExtension(selectedFile.getAbsolutePath()).equals(Xls.getXml())) {
                handleMistake(primaryStage, FxDesign.getLabelId(), Java.getNotXmlFileHasBeenChosenMessage());
            } else {
                String xmlFileTitlePrefix = selectedFile.getName().substring(0, 2);
                InvoiceData.setXmlFileTitlePrefix(xmlFileTitlePrefix);
                try {
                    System.out.println("Main.getInvoiceType()");
                    System.out.println(Main.getInvoiceType());
                    if (Main.getInvoiceType().equals(Main.Type.OSN_ONKO_INOGOR)) {
                        com.invoice.osn_onko_inogorod.StartOsnOnkoInog.setOnButtonClick(primaryStage, selectedFile);
                    } else if (Main.getInvoiceType().equals(Main.Type.VMP))
                        com.invoice.vmp.StartVmp.setOnButtonClick(primaryStage, selectedFile);
                } catch (IOException | SAXException | SQLException | ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                } catch (URISyntaxException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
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
        VBox vBox = new VBox(button, buttonInitPage);
        vBox.setId(FxDesign.getVboxId());
        Scene scene = new Scene(vBox, FxDesign.getWidth(), FxDesign.getHeight());
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource(FxDesign.getCss())).toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setOnCloseRequest(e -> {
                    primaryStage.close();
                }
        );
    }


    public static void verifyXmlCreateXlsVerifyXls(Stage primaryStage, File selectedFile) {
        logger.info("public static void verifyXmlCreateXlsVerifyXls(Stage primaryStage, File selectedFile)");
        String messageXmlStructureVerification = XmlVerification.checkXmlStructure(selectedFile);
        if (!messageXmlStructureVerification.isEmpty()) {
            handleMistake(primaryStage, FxDesign.getLabelId(), messageXmlStructureVerification);
        } else {
            createXlsVerifyXls(primaryStage, selectedFile);
        }
    }

    public static void createXlsVerifyXls(Stage primaryStage, File selectedFile) {
        logger.info("public static void createXlsVerifyXls(Stage primaryStage, File selectedFile)");
        Platform.runLater(() -> {
            Stage processStage = openStage(primaryStage, null, Java.getWaitMessage(), "",
                    FxDesign.getLabelId(), FxDesign.getVboxId());
            writeXlsVerifyXls(primaryStage, processStage, selectedFile);
            processStage.show();
        });
    }

    public static Stage openStage(Stage stageToClose, Stage stageToOpen, String labelText1, String labelText2,
                                  String labelId, String vboxId) {
        logger.info("public static Stage openStage(Stage stageToClose, Stage stageToOpen, String labelText1, String labelText2, String labelId, String vboxId)");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        stageToClose.close();
        Stage stage = createStage();
        Label label1 = createLabel(labelText1, labelId);
        Label label2 = createLabel(labelText2, labelId);
        label2.setStyle(FxDesign.getFontSize12());
        Button finishButton = new Button("Завершить");
        finishButton.setStyle("");
        finishButton.setOnAction(e -> {
            stage.close();
        });
        VBox vBox = new VBox(label1, label2);
        if (!labelText1.equals(Java.getWaitMessage())) {
            Button button = createButton(stage, stageToOpen, "");
            vBox.getChildren().add(button);
            VBox.setMargin(finishButton, new Insets(30, 0, 0, 0));
            vBox.getChildren().add(finishButton);
        }
        return changeStage(stage, modifyVbox(vBox, vboxId, screenSize), screenSize);
    }

    public static void writeXlsVerifyXls(Stage primaryStage, Stage processStage, File selectedFile) {
        logger.info("public static void writeXlsVerifyXls(Stage primaryStage, Stage processStage, File selectedFile)");
        Platform.runLater(() -> {
            StringBuilder message = new StringBuilder("");
            try {
                message.append((InvoiceData.getFilePrefixStartsWithHmCmRmCr()) ? XlsExport.createInvoice(selectedFile) :
                        XlsExportVmp.createInvoice(selectedFile));
            } catch (IOException | SQLException ex) {
                message.append(ex.getMessage());
                logger.error(ex.getMessage(), ex);
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }
            boolean messageEmpty = message.toString().isEmpty();
            Stage finalStage = messageEmpty ? openStage(processStage, primaryStage, Java.getReadyMessage(),
                    "Файл " + ((InvoiceData.getFilePrefixStartsWithHmCmRmCr()) ? XlsExport.getInvoiceFileName() : XlsExportVmp.getInvoiceName()) +
                            " находится в папке " + "'" + FxDesign.getOutputFolder() + "'", FxDesign.getLabelId(), FxDesign.getVboxId()) :
                    openStageMistakes(processStage, primaryStage, Java.getMistakes(), message.toString(),
                            FxDesign.getLabelId(), FxDesign.getVboxId());
            finalStage.show();
        });
    }

    public static void handleMistake(Stage primaryStage, String labelId, String messageMistakes) {
        logger.info("public static void handleMistake(Stage primaryStage, String labelId, String messageMistakes)");
        Stage processStage = openStageMistakes(primaryStage, primaryStage, Java.getMistakes(), messageMistakes, labelId,
                FxDesign.getVboxId());
        processStage.show();
        primaryStage.close();
    }

    public static Stage openStageMistakes(Stage stageToClose, Stage stageToOpen, String labelText1, String labelText2,
                                          String labelId, String vboxId) {
        logger.info("public static Stage openStageMistakes(Stage stageToClose, Stage stageToOpen, String labelText1," +
                " String labelText2, String labelId, String vboxId)");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        if (stageToClose != null)
            stageToClose.close();
        Stage stage = createStage();
        Label label1 = createLabel(labelText1, labelId);
        label1.setTextAlignment(TextAlignment.CENTER);
        label1.setStyle(FxDesign.getFontColorRed());
        TextArea textArea = createTextArea(labelText2);
        Button button = createButton(stage, stageToOpen, "-fx-min-width: 200;-fx-max-width:200;-fx-pref-width: 200");
        VBox vBox = stageToClose == null ? new VBox(label1, textArea) : new VBox(label1, textArea, button);
        return changeStage(stage, modifyVbox(vBox, vboxId, screenSize), screenSize);
    }

    public static void openErrorMessage(String msg) {
        logger.info("public static void openErrorMessage(String msg)");
        message.append(msg);
        logger.error(message);
        Stage processStage = Start.openStageMistakes(null, new Stage(), Java.getMistakes(), message.toString(),
                FxDesign.getLabelId(), FxDesign.getVboxId());
        Rectangle2D primScreenBounds = Screen.getPrimary().getVisualBounds();
        processStage.setX(primScreenBounds.getWidth() - processStage.getWidth() / 2 + 50);
        processStage.setX(primScreenBounds.getHeight() - processStage.getHeight() / 2 + 50);
        processStage.show();
    }

    public static Stage changeStage(Stage stage, VBox vBox, Dimension screenSize) {
        logger.info("public static Stage changeStage(Stage stage, VBox vBox, Dimension screenSize)");
        Scene finalScene = new Scene(vBox);
        finalScene.getStylesheets().add(Objects.requireNonNull(StartVmp.class.getResource(FxDesign.getCss())).toExternalForm());
        stage.setScene(finalScene);
        stage.sizeToScene();
        stage.setMinWidth(FxDesign.getWidth());
        stage.setMaxWidth(FxDesign.getWidth());
        stage.setMinHeight(FxDesign.getHeight());
        stage.setMaxHeight(screenSize.getHeight() - 100);
        stage.setResizable(false);
        return stage;
    }

    public static VBox modifyVbox(VBox vBox, String vboxId, Dimension screenSize) {
        vBox.setId(vboxId);
        vBox.setMaxHeight(screenSize.getHeight() - 100);
        vBox.setPadding(new Insets(20, 20, 20, 20));
        return vBox;
    }

    public static TextArea createTextArea(String labelText2) {
        TextArea textArea = new TextArea();
        textArea.setText(labelText2);
        textArea.setStyle(FxDesign.getFontColorRed());
        return textArea;
    }

    public static Stage createStage() {
        Stage stage = new Stage();
        stage.setTitle(Main.getProgramName());
        return stage;
    }

    public static Button createButton(Stage stageToClose, Stage stageToOpen, String buttonStyle) {
        Button button = new Button();
        button.setStyle(buttonStyle);
        button.setText(Java.getInvoiceCreationText());
        button.setOnAction(e -> {
            stageToClose.close();
            stageToOpen.show();
        });
        return button;
    }

    public static Label createLabel(String labelText1, String labelId) {
        Label label1 = new Label();
        label1.setText(labelText1);
        label1.setId(labelId);
        return label1;
    }

    public static String getFileExtension(String selectedFileName) {
        String extension = "";
        int index = selectedFileName.lastIndexOf('.');
        if (index > 0) {
            extension = selectedFileName.substring(index + 1);
        }
        return extension;
    }

}
