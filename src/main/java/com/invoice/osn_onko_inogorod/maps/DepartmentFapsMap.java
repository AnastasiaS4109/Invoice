package com.invoice.osn_onko_inogorod.maps;

import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.osn_onko_inogorod.enumeration.StructuralUnit;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.usl.UslVisUrgConsStomFapsDiagnDisp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;

import static java.util.stream.Collectors.groupingBy;

public class DepartmentFapsMap {
    private static final Logger logger = LogManager.getLogger(DepartmentFapsMap.class);

    public static Map<String, Map<String, Map<String, List<Usl>>>> buildFapsMap(List<Usl> listFaps, AtomicReference<StringBuilder> message) {
        logger.info(" public static Map<String, Map<String, Map<String, List<Usl>>>> buildFapsMap(List<Usl> listFaps, AtomicReference<StringBuilder> message)");
        return listFaps.stream().
                collect(groupingBy(usl -> {
                            boolean locationIsFilial = InvoiceData.lpu1NameIsFilial(InvoiceData.getCodeMo(), Operations.getNameLpu1(usl.getLpu1()));
                            return locationIsFilial ? InvoiceData.getFilial() : InvoiceData.getHeadMedicalOrganization();
                            },
                        TreeMap::new, groupingBy(u -> {
                                    String fap = "";
                                    String idCase = u.getIdCase();
                                    String RTY = ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY();
                                    String lpu1 = u.getLpu1();
                                    String lpu1Name = Operations.getNameLpu1(lpu1);
                                    if (lpu1Name == null) {
                                        message.get().append(String.format(Errors.USL_LPU1_ERROR.getText(), lpu1, RTY, idCase));
                                    } else {
                                        fap = lpu1 + StructuralUnit.FILIAL.getName() + lpu1Name;
                                    }
                                    return fap;
                                }, TreeMap::new,
                                groupingBy(u ->
                                        ((UslVisUrgConsStomFapsDiagnDisp) u).getnmy()
                                ))));
    }
}
