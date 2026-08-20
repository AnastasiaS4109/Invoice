package com.invoice.disp;

import com.invoice.disp.types.DispService;
import com.invoice.disp.types.DispType;
import com.invoice.disp.usl.UslDisp;
import com.invoice.disp.xls.XlsExportDisp;
import com.invoice.disp.xls.XlsExportRegistry;
import com.invoice.disp.xml.XmlProcessingDisp;
import com.invoice.main.*;
import com.invoice.main.design.FxDesign;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.main.message.Java;
import com.invoice.main.message.Xls;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import com.invoice.main.Start;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static com.invoice.disp.types.DispType.*;

public class DispButton extends Button {
    private static final Logger logger = LogManager.getLogger(DispButton.class);
    static File fileD = null;
    static File fileL = null;
    private static String dXml = "";
    private static String lXml = "";

    private static DispType dispType;

    public static DispType[] getDispTypes() {
        DispType[] dispArray = new DispType[]{PROFOUND_DISP_FIRST_STAGE_DA,
                PROFOUND_DISP_SECOND_STAGE_DB, PERIODIC_SCREENING_CHILDREN_DF, PERIODIC_SCREENING_ADULTS_DO,
                DISP_FIRST_STAGE_DP, DISP_SECOND_STAGE_DV, DISP_ORPHAN_CHILDREN_IN_HOSPITAL_DS,
                DISP_ORPHAN_CHILDREN_IN_FAMILIES_DU};
        return dispArray;
    }

    AtomicReference<StringBuilder> message = new AtomicReference<>(new StringBuilder(""));

    public void resetMessageSumCheck() {
        message.set(new StringBuilder(""));
    }

    public AtomicReference<StringBuilder> getMessage() {
        resetMessageSumCheck();
        return message;
    }

    public DispButton(String text) {
        super.setText(text);
    }

    public void setOnButtonClick(Stage primaryStage, FileChooser fileChooser, DispType dispType) {
        logger.info("public void setOnButtonClick(Stage primaryStage, FileChooser fileChooser, DispType dispType)");
        setOnAction(e -> {
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            primaryStage.close();
            Stage stage = new Stage();
            stage.setTitle(Main.getProgramName());
            DispButton dispButton = new DispButton(getChoiceButtonName(dispType));
            DispButton.setDispType(dispType);
            dispButton.setStyle(FxDesign.getButtonWidth());
            dispButton.setOnDispButtonClick(stage, fileChooser);
            Button buttonInitPage = new Button(FxDesign.getReturnToStart());
            buttonInitPage.setOnAction(a -> {
                Stage initStage = new Stage();
                try {
                    new Main().start(initStage);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                stage.close();
            });
            VBox vBox = new VBox(dispButton, buttonInitPage);
            Start.changeStage(stage, Start.modifyVbox(vBox, FxDesign.getVboxId(), screenSize), screenSize).show();
        });
    }

    public void setOnDispButtonClick(Stage primaryStage, FileChooser fileChooser) {
        logger.info("public void setOnDispButtonClick(Stage primaryStage, FileChooser fileChooser)");
        setOnAction(e -> {
            List<File> selectedFiles = fileChooser.showOpenMultipleDialog(primaryStage);
            if (selectedFiles == null) {
                Start.handleMistake(primaryStage, FxDesign.getLabelId(), Java.getFilesHaveNotBeenChosenMessage());
            } else if (selectedFiles.size() != 2) {
                Start.handleMistake(primaryStage, FxDesign.getLabelId(), Java.getTwoFilesMustBeChosenMessage());
            } else if (!selectedFiles.stream().allMatch(file -> Operations.getFileExtension(file.getAbsolutePath()).equals(Xls.getXml()))) {
                Start.handleMistake(primaryStage, FxDesign.getLabelId(), Java.getNotXmlFileHasBeenChosenMessage());
            } else {
                setParameters(primaryStage, selectedFiles);
                verifyXmlCreateXlsVerifyXls(primaryStage, fileD);
            }
        });
    }


    public static void setParameters(Stage primaryStage, List<File> selectedFiles) {
        logger.info("public static void setParameters(Stage primaryStage, List<File> selectedFiles)");
        setFile(DispButton.getDxml(), primaryStage, selectedFiles);
        setFile(DispButton.getLxml(), primaryStage, selectedFiles);
        try {
            Operations.setLpuNamesMap(1, 2, Operations.getT010Lpu1());
            Operations.setMoCodeNameAddressMapFromXls(0, 1, 2, Operations.getMO());
            InvoiceData.setXmlRequisites(fileD);
            InvoiceData.setFilialData();
            Operations.fillCodeNameMap(Operations.getT004(), Tag.ZAP.toString().toLowerCase(), Tag.NM_Y.toString(),
                    Tag.NAME_USL.toString(), Operations.getnmyNameMap());
            Operations.fillCodeNameMap(Operations.getV005(), Tag.ZAP.toString().toLowerCase(), "IDPOL", "POLNAME", Operations.getCodeGenderNameMap());
            Operations.addTonmyNameMap(Operations.getMapFromXls(0,1,Operations.getAnnex11()));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public void verifyXmlCreateXlsVerifyXls(Stage primaryStage, File selectedFile) {
        logger.info("public void verifyXmlCreateXlsVerifyXls(Stage primaryStage, File selectedFile)");
        String messageXmlStructureVerification = XmlVerification.checkXmlStructure(selectedFile);
        if (!messageXmlStructureVerification.isEmpty()) {
            Start.handleMistake(primaryStage, FxDesign.getLabelId(), messageXmlStructureVerification);
        } else {
            createXlsVerifyXls(primaryStage, selectedFile);
        }
    }

    public void createXlsVerifyXls(Stage primaryStage, File selectedFile) {
        logger.info("public void createXlsVerifyXls(Stage primaryStage, File selectedFile)");
        Platform.runLater(() -> {
            Stage processStage = Start.openStage(primaryStage, null, Java.getWaitMessage(), "", FxDesign.getLabelId(), FxDesign.getVboxId());
            writeXlsVerifyXls(primaryStage, processStage, selectedFile);
            processStage.show();
        });
    }

    public void writeXlsVerifyXls(Stage primaryStage, Stage processStage, File selectedFile) {
        logger.info("public void writeXlsVerifyXls(Stage primaryStage, Stage processStage, File selectedFile)");
        Platform.runLater(() -> {
            StringBuilder message = new StringBuilder("");
            try {
                List<UslDisp> listUsl = XmlProcessingDisp.processZapList(selectedFile.getAbsolutePath());
                message.append(XlsExportDisp.createInvoiceAndDuplicateFiles(listUsl));
                message.append(XlsExportRegistry.createRegistry(fileL, XmlProcessingDisp.createUslListForRegistry(listUsl)));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            boolean messageEmpty = message.toString().isEmpty();
            String outputFiles = InvoiceData.getFilialAvailability() ? XlsExportDisp.getFileInvoiceName() + ", " +
                    XlsExportRegistry.getFileRegistryName() + ", " + XlsExportDisp.getFileDuplicatesName() : XlsExportDisp.getFileInvoiceName() + ", " +
                    XlsExportRegistry.getFileRegistryName();
            Stage finalStage = (messageEmpty) ? Start.openStage(processStage, primaryStage, Java.getReadyMessage(),
                    "Файлы " + outputFiles + "\n находятся в папке " + "'" + FxDesign.getOutputFolder() + "'",
                    FxDesign.getLabelId(), FxDesign.getVboxId()) : Start.openStageMistakes(processStage,
                    primaryStage, Java.getMistakes(), message.toString(), FxDesign.getLabelId(), FxDesign.getVboxId());
            finalStage.show();
        });
    }

    public static String getChoiceButtonName(DispType dispType) {
        logger.info("public static String getChoiceButtonName(DispType dispType)");
        String choiceButton = "";
        switch (dispType) {
            case PROFOUND_DISP_FIRST_STAGE_DA:
                UslDisp.setDispService(DispService.THERAPIST_EPICRISIS);
                choiceButton = handleDispType(XmlPrefix.DA, XmlPrefix.LA);
                break;
            case PROFOUND_DISP_SECOND_STAGE_DB:
                UslDisp.setDispService(DispService.THERAPIST_EPICRISIS);
                choiceButton = handleDispType(XmlPrefix.DB, XmlPrefix.LB);
                break;
            case PERIODIC_SCREENING_CHILDREN_DF:
                UslDisp.setDispService(DispService.PEDIATRIST_INSPECTION);
                choiceButton = handleDispType(XmlPrefix.DF, XmlPrefix.LF);
                break;
            case PERIODIC_SCREENING_ADULTS_DO:
                UslDisp.setDispService(DispService.COMPLEX_VISITING);
                choiceButton = handleDispType(XmlPrefix.DO, XmlPrefix.LO);
                break;
            case DISP_FIRST_STAGE_DP:
                UslDisp.setDispService(DispService.COMPLEX_VISITING);
                choiceButton = handleDispType(XmlPrefix.DP, XmlPrefix.LP);
                break;
            case DISP_SECOND_STAGE_DV:
                UslDisp.setDispService(DispService.COMPLEX_VISITING);
                choiceButton = handleDispType(XmlPrefix.DV, XmlPrefix.LV);
                break;
            case DISP_ORPHAN_CHILDREN_IN_HOSPITAL_DS:
                UslDisp.setDispService(DispService.DISP_ORPHAN_CHILDREN);
                choiceButton = handleDispType(XmlPrefix.DS, XmlPrefix.LS);
                break;
            case DISP_ORPHAN_CHILDREN_IN_FAMILIES_DU:
                UslDisp.setDispService(DispService.DISP_ORPHAN_CHILDREN);
                choiceButton = handleDispType(XmlPrefix.DU, XmlPrefix.LU);
                break;
        }
        return choiceButton;
    }

    public static String handleDispType(XmlPrefix d, XmlPrefix l) {
        String dPrefix = d.getName();
        String lPrefix = l.getName();
        DispButton.setDxml(dPrefix);
        DispButton.setLxml(lPrefix);
        return String.format(Java.getChooseFilesText(), dPrefix, lPrefix);
    }


    public static void setFile(String filePrefix, Stage primaryStage, List<File> selectedFiles) {
        logger.info("public static void setFile(String filePrefix, Stage primaryStage, List<File> selectedFiles)");
        long count = selectedFiles.stream().filter(f -> f.getName().startsWith(filePrefix)).count();
        if (count == 0) {
            Start.handleMistake(primaryStage, FxDesign.getLabelId(), String.format(Java.getTwoFilesMustBeChosenMessage(),
                    DispButton.getDxml(), DispButton.getLxml()));
        } else {
            File file = selectedFiles.stream().filter(f -> f.getName().startsWith(filePrefix)).findFirst().get();
            setFile(filePrefix, file);
        }
    }

    public static void setFile(String filePrefix, File file) {
        logger.info("public static void setFile(String filePrefix, File file)");
        if (filePrefix.startsWith("D"))
            fileD = file;
        else if (filePrefix.startsWith("L")) {
            fileL = file;
        }
    }

    public static void setDxml(String dxml) {
        dXml = dxml;
    }

    public static String getDxml() {
        return dXml;
    }

    public static void setLxml(String lxml) {
        lXml = lxml;
    }

    public static String getLxml() {
        return lXml;
    }

    public static void setDispType(DispType medExaminationType) {
        dispType = medExaminationType;
    }

    public static DispType getDispType() {
        return dispType;
    }

}
