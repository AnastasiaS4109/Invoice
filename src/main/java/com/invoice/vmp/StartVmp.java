package com.invoice.vmp;


import com.invoice.main.InvoiceData;
import com.invoice.main.Start;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.main.design.FxDesign;
import com.invoice.main.message.Java;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;


public class StartVmp {
    private static final Logger logger = LogManager.getLogger(StartVmp.class);

    public static void setOnButtonClick(Stage primaryStage, File selectedFile) {
        logger.info("public static void setOnButtonClick(Stage primaryStage, File selectedFile)");
        if (!InvoiceData.getFilePrefixStartsWithTmTr()) {
            Start.handleMistake(primaryStage, FxDesign.getLabelId(), Java.getWrongFileHasBeenChosenMessage() +
                    XmlPrefix.TM.getName() + "/" + XmlPrefix.TR.getName());
        } else {
            Start.verifyXmlCreateXlsVerifyXls(primaryStage, selectedFile);
        }
    }
}



