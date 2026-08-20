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

public class DepartmentUrgentMap {
    private static final Logger logger = LogManager.getLogger(DepartmentUrgentMap.class);

    public static Map<String, Map<String, Map<String, List<Usl>>>> buildUrgentMap(List<Usl> listUrgent, AtomicReference<StringBuilder> message) {
        logger.info("public static Map<String, Map<String, Map<String, List<Usl>>>> buildUrgentMap(List<Usl> listUrgent, AtomicReference<StringBuilder> message)");
        return listUrgent.stream().
                collect(groupingBy(u -> {
                            String idCase = u.getIdCase();
                            String RTY = ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY();
                            String lpu1 = u.getLpu1();
                            String lpu1Name= Operations.getNameLpu1(lpu1);;
                            String nmy = ((UslVisUrgConsStomFapsDiagnDisp) u).getnmy();
                            String structuralUnit = defineStructuralUnitByLpu1(idCase, RTY, lpu1, lpu1Name, nmy, message);
                            if (structuralUnit.isEmpty()) {
                                message.get().append(String.format(Errors.GROUPING_USL_BY_NM_Y_PODR_LPU_1.getText(), RTY, idCase));
                            }
                            return structuralUnit;
                        }, TreeMap::new,
                        groupingBy(Usl::getOtd, groupingBy(usl ->
                                ((UslVisUrgConsStomFapsDiagnDisp) usl).getnmy()
                        ))));
    }

    public static String defineStructuralUnitByLpu1(String idCase, String RTY, String lpu1, String lpu1Name, String nmy,
                                                    AtomicReference<StringBuilder> message) {
        String structuralUnit = "";
        String filialLocation = InvoiceData.getFilial();
        String headMedicalOrganizationLocation = InvoiceData.getHeadMedicalOrganization();
        if (lpu1Name == null) {
            message.get().append(String.format(Errors.USL_LPU1_ERROR.getText(), lpu1, RTY, idCase));
        } else if (InvoiceData.getFilialAvailability()) {
            if (lpu1.equals("01350021") || lpu1.equals("01353036"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.AIDS_CENTER.getName() + headMedicalOrganizationLocation;
            else if (lpu1.equals("11350022"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.AIDS_CENTER.getName() + filialLocation;
            else if (InvoiceData.lpu1NameIsFilial(InvoiceData.getCodeMo(), lpu1Name)) {
                structuralUnit = defineStructuralUnitUrg(nmy, filialLocation);
            } else structuralUnit = defineStructuralUnitUrg(nmy, headMedicalOrganizationLocation);
        } else {
            structuralUnit = defineStructuralUnitUrg(nmy, headMedicalOrganizationLocation);
        }
        return structuralUnit;
    }

    public static String defineStructuralUnitUrg(String nmy, String location) {
        String structuralUnit = "";
        if (nmy.equals("001501") || nmy.equals("001503") || nmy.equals("001504"))
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.CLINIC_ADULTS.getName() + location;
        else if (nmy.equals("101501") || nmy.equals("101503") || nmy.equals("101504"))
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.CLINIC_CHILDREN.getName() + location;
        else if (nmy.equals("001502") || nmy.equals("001518"))
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL_ADULTS.getName() + location;
        else if (nmy.equals("101502") || nmy.equals("101518"))
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL_CHILDREN.getName() + location;
        return structuralUnit;
    }
}
