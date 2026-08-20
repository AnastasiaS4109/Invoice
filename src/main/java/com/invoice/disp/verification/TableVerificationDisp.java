package com.invoice.disp.verification;

import com.invoice.main.enumeration.Tag;
import com.invoice.main.InvoiceData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.DecimalFormat;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

public class TableVerificationDisp {
    private static final Logger logger = LogManager.getLogger(TableVerificationDisp.class);
    private static AtomicReference<Double> sumVxls = new AtomicReference<>(0.00);
    private static DecimalFormat df = new DecimalFormat("#.##");

    public static String checkUslSum(String department, String nmy, Optional<Double> tarif, int uslQuantity, double sumUsl) {
        logger.info("public static String checkUslSum(String department, String nmy, Optional<Double> tarif, int uslQuantity, double sumUsl)");
        String message = "";
        if (tarif.get() * uslQuantity != sumUsl) {
            message = "\nCумма по услуге " + nmy + " подразделения '" + department + "' не соответствует " + "произведению количества услуг и тарифа";
        }
        return message;
    }

    public static void addToSumVxls(double sumFilial) {
        logger.info("public static void addToSumVxls(double sumFilial)");
        sumVxls.accumulateAndGet(sumFilial, (x, y) -> x + y);
    }

    public static void resetToZeroSumVxls() {
        logger.info("public static void resetToZeroSumVxls()");
        sumVxls.set(0.0);
    }

    public static double getSumVxls() {
        return sumVxls.get();
    }

    public static String verifySumV() {
        logger.info("public static String verifySumV()");
        double sumVxmlWithTwoSignsAfterDot = Double.parseDouble(df.format(Double.valueOf(InvoiceData.getSumVxml())).replace(",", "."));
        double sumVxlsWithTwoSignsAfterDot = Double.parseDouble(df.format(getSumVxls()).replace(",", "."));
        String messageVerification = "";
        if (sumVxmlWithTwoSignsAfterDot != sumVxlsWithTwoSignsAfterDot)
            messageVerification = "\n" + Tag.SUMMAV + " по файлу .xml не соответствует сумме " + Tag.SUMMAV + " по реестру .xls";
        return messageVerification;
    }
}
