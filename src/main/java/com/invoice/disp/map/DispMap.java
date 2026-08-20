package com.invoice.disp.map;

import com.invoice.disp.usl.UslDisp;
import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.main.enumeration.MedicalOrganization;
import com.invoice.osn_onko_inogorod.enumeration.StructuralUnit;
import com.invoice.osn_onko_inogorod.maps.Errors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.groupingBy;

public class DispMap {
    private static final Logger logger = LogManager.getLogger(DispMap.class);
    private static Map<String, Map<String, Map<String, List<UslDisp>>>> dispMap = new LinkedHashMap<>();

    public static StringBuilder buildMapFromUslList(List<UslDisp> uslList) {
        logger.info("public static StringBuilder buildMapFromUslList(List<UslDisp> uslList)");
        AtomicReference<StringBuilder> message = new AtomicReference<>(new StringBuilder(""));
        dispMap = uslList.stream().
                collect(groupingBy(u -> {
                    String RTY = u.getRTY();
                    String idCase = u.getIdCase();
                    String codeMo = InvoiceData.getCodeMo();
                    String lpu1 = u.getLpu1();
                    String lpu1Name;
                    lpu1Name = Operations.getNameLpu1(lpu1);
                    String comentu = u.getComentu();
                    String structuralUnit;
                    try {
                        structuralUnit = defineStructuralUnit(codeMo, RTY, idCase, lpu1, lpu1Name, comentu, message);
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    return structuralUnit;
                }, TreeMap::new, groupingBy(UslDisp::getOtd, TreeMap::new,
                        groupingBy(UslDisp::getnmy, Collectors.toList()))));
        return message.get();
    }

    public static String defineStructuralUnit(String codeMo, String RTY, String idCase, String lpu1, String lpu1Name, String comentu,
                                              AtomicReference<StringBuilder> message) throws SQLException {
        String structuralUnit = "";
        if (lpu1Name == null) {
            message.get().append(String.format(Errors.USL_LPU1_ERROR.getText(), lpu1, RTY, idCase));
        } else {
            if (comentu.isEmpty()) {
                structuralUnit = defineInternalStructuralUnit(codeMo, lpu1Name);
            } else {
                structuralUnit = defineExternalStructuralUnit(codeMo, comentu);
            }
        }
        return structuralUnit;
    }

    public static String defineInternalStructuralUnit(String codeMo, String lpu1Name) {
        String structuralUnit = "";
        if (codeMo.equals(InvoiceData.getMoAbbreviationCodeMap().get(MedicalOrganization.OPOCH_MB)) || !InvoiceData.getFilialAvailability()) {
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.CLINIC.getName() + InvoiceData.getHeadMedicalOrganization();
        } else if (InvoiceData.getFilialAvailability()) {
            InvoiceData.setLpu1NameSuffixes();
            if (InvoiceData.lpu1NameIsFilial(codeMo, lpu1Name)) {
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.CLINIC.getName() + InvoiceData.getFilial();
            } else {
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.CLINIC.getName() + InvoiceData.getHeadMedicalOrganization();
            }
        }
        return structuralUnit;
    }

    public static String defineExternalStructuralUnit(String codeMo, String comentu) throws SQLException {
        String structuralUnit = "";
        String codeExtMo = comentu;
        if (codeExtMo.length() == 6 && !codeExtMo.equals(codeMo))
            structuralUnit = Operations.getNameMo(codeExtMo);
        return structuralUnit;
    }

    public static Map<String, Map<String, Map<String, List<UslDisp>>>> getDispMap() {
        return dispMap;
    }

}
