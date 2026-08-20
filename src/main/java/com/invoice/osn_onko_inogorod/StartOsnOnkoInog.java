package com.invoice.osn_onko_inogorod;

import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.main.Start;
import com.invoice.main.design.FxDesign;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.main.message.Java;
import com.invoice.osn_onko_inogorod.verification.TableVerification;
import com.invoice.osn_onko_inogorod.verification.XmlValuesVerification;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.Map;

public class StartOsnOnkoInog {
    private static final Logger logger = LogManager.getLogger(StartOsnOnkoInog.class);

    public static void setOnButtonClick(Stage primaryStage, File selectedFile) throws IOException, SAXException, ClassNotFoundException, SQLException, URISyntaxException {
        logger.info("public static void setOnButtonClick(Stage primaryStage, File selectedFile)");
        if (!InvoiceData.getFilePrefixStartsWithHmCmRmCr()) {
            com.invoice.main.Start.handleMistake(primaryStage, FxDesign.getLabelId(), Java.getWrongFileHasBeenChosenMessage() +
                    XmlPrefix.HM.getName() + "/" + XmlPrefix.CM.getName() + "/" +
                    XmlPrefix.RM.getName() + "/" + XmlPrefix.CR.getName());
        } else {
            setParameters(selectedFile);
            Start.verifyXmlCreateXlsVerifyXls(primaryStage, selectedFile);
        }
    }

    public static void setParameters(File selectedFile) throws IOException, SQLException, URISyntaxException {
        logger.info("public static void setParameters(File selectedFile)");
        Document xmlDoc = Operations.getXmlFromLocalSystem(selectedFile.getAbsolutePath());
        Operations.setLpuNamesMap(1, 2, Operations.getT010Lpu1());
        Operations.setMoCodeNameAddressMapFromXls(0, 1, 2, Operations.getMO());
        InvoiceData.setXmlRequisites(selectedFile);
        InvoiceData.setPerCapitaStandard();
        TableVerification.setVerificationSumsXml(xmlDoc);
        InvoiceData.setFilialData();
        XmlValuesVerification.setIdsp();
        XmlValuesVerification.setPcel();
        setTarifs();
        Operations.setOtdNameMapT002();
        Operations.setUslUetMapT006();
        Operations.setUslNameMapT009();
    }

    public static void setTarifs() throws IOException, URISyntaxException {
        logger.info("public static void setTarifs()");
        Map<String, String> tarifsAnnex8 = Operations.getMapFromXls(1, 4, Operations.getAnnex8());
        Map<String, String> tarifsAnnex8_1 = Operations.getMapFromXls(1, 4, Operations.getAnnex8_1());
        Map<String, String> tarifsAnnex9 = Operations.getMapFromXls(1, 3, Operations.getAnnex9());
        Map<String, String> tarifsAnnex10_1 = Operations.getMapFromXls(2, 4, Operations.getAnnex10_1());
        Operations.addToTarifsMap(tarifsAnnex8);
        Operations.addToTarifsMap(tarifsAnnex8_1);
        Operations.addToTarifsMap(tarifsAnnex9);
        Operations.addToTarifsMap(tarifsAnnex10_1);
    }

}

