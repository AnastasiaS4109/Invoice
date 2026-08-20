package com.invoice.vmp;

import com.invoice.main.enumeration.Tag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.text.DecimalFormat;
import java.util.concurrent.atomic.AtomicReference;

public class TableVerificationVmp {
    private static final Logger logger = LogManager.getLogger(TableVerificationVmp.class);
    private static AtomicReference<Double> sumVxml = new AtomicReference<>(0.00);
    private static AtomicReference<Double> sumVxls = new AtomicReference<>(0.00);

    private static DecimalFormat df = new DecimalFormat("#.##");

    public synchronized static void setSumVxml(double sumV) {
        sumVxml.set(sumV);
    }

    public synchronized static double getSumVxml() {
        return sumVxml.get();
    }

    public synchronized static void setSumVxls(double sumV) {
        sumVxls.set(sumV);
    }

    public synchronized static double getSumVxls() {
        return sumVxls.get();
    }

    public synchronized static String verifySumV(AtomicReference<StringBuilder> message) {
        logger.info("public synchronized static String verifySumV(AtomicReference<StringBuilder> message)");
        double sumVxmlWithTwoSignsAfterDot = Double.parseDouble(df.format(getSumVxml()).replace(",", "."));
        double sumVxlsWithTwoSignsAfterDot = Double.parseDouble(df.format(getSumVxls()).replace(",", "."));
        if (sumVxmlWithTwoSignsAfterDot != sumVxlsWithTwoSignsAfterDot)
            message.get().append("\n" + Tag.SUMMAV + " по файлу .xml не соответствует сумме " + Tag.SUMMAV + " по .xls");
        return message.toString();
    }
}
