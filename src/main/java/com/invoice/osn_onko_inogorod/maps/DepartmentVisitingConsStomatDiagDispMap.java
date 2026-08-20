package com.invoice.osn_onko_inogorod.maps;

import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.enumeration.StructuralUnit;
import com.invoice.osn_onko_inogorod.usl.Usl;;
import com.invoice.osn_onko_inogorod.usl.UslVisUrgConsStomFapsDiagnDisp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;

import static java.util.stream.Collectors.groupingBy;

public class DepartmentVisitingConsStomatDiagDispMap {
    private static final Logger logger = LogManager.getLogger(DepartmentVisitingConsStomatDiagDispMap.class);

    public static Map<String, Map<String, Map<String, List<Usl>>>> buildVisitingConsStomatDiagDispMap
            (Department department, List<Usl> list, AtomicReference<StringBuilder> message) {
        logger.info("public static Map<String, Map<String, Map<String, List<Usl>>>> buildVisitingConsStomatDiagDispMap\n (Department department, List<Usl> list, AtomicReference<StringBuilder> message)");
        return list.stream().
                collect(groupingBy(u -> {
                            String idCase = u.getIdCase();
                            String RTY = ((UslVisUrgConsStomFapsDiagnDisp) u).getRTY();
                            String lpu1 = u.getLpu1();
                            String lpu1Name = Operations.getNameLpu1(lpu1);
                            String otd = u.getOtd();
                            String nmy = ((UslVisUrgConsStomFapsDiagnDisp) u).getnmy();
                            String structuralUnit = defineStructuralUnitByLpu(department, otd, RTY, idCase,
                                    lpu1, lpu1Name, nmy, message);
                            return structuralUnit;
                        }, TreeMap::new,
                        groupingBy(Usl::getOtd, groupingBy(usl ->
                                ((UslVisUrgConsStomFapsDiagnDisp) usl).getnmy()
                        ))));
    }

    public static String defineStructuralUnitByLpu(Department department, String otd, String RTY, String idCase,
                                                   String lpu1, String lpu1Name, String nmy,
                                                   AtomicReference<StringBuilder> message) {
        String structuralUnit = "";
        if (lpu1Name == null) {
            message.get().append(String.format(Errors.USL_LPU1_ERROR.getText(), lpu1, RTY, idCase));
        } else {
            structuralUnit = defineStructuralUnitByLpu1(department, otd, lpu1, lpu1Name, nmy);
            if (structuralUnit.isEmpty()) {
                message.get().append(String.format(Errors.GROUPING_USL_BY_NM_Y_PODR_LPU_1.getText(), RTY, idCase));
            }
        }
        return structuralUnit;
    }


    public static String defineStructuralUnitByLpu1(Department department, String otd, String lpu1, String lpu1Name, String nmy) {
        String structuralUnit = "";
        String filialLocation = InvoiceData.getFilial();
        String headMedicalOrganizationLocation = InvoiceData.getHeadMedicalOrganization();
        if (InvoiceData.getFilialAvailability()) {
            if (lpu1.equals("01350021") || lpu1.equals("01353036"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.AIDS_CENTER.getName() + headMedicalOrganizationLocation;
            else if (lpu1.equals("11350022"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.AIDS_CENTER.getName() + filialLocation;
            else if (InvoiceData.lpu1NameIsFilial(InvoiceData.getCodeMo(), lpu1Name)) {
                structuralUnit = defineStructuralUnit(department, otd, nmy, filialLocation);
            } else structuralUnit = defineStructuralUnit(department, otd, nmy, headMedicalOrganizationLocation);
        } else if (!InvoiceData.getFilialAvailability()) {
            structuralUnit = defineStructuralUnit(department, otd, nmy, headMedicalOrganizationLocation);
        }
        return structuralUnit;
    }

    public static String defineStructuralUnit(Department department, String otd, String nmy, String location) {
        String structuralUnit = "";
        if (department.equals(Department.CLINIC_VISITING) || department.equals(Department.CLINIC_CONSULTING)) {
            structuralUnit = defineStructuralUnitByField(nmy, StructuralUnit.CLINIC_ADULTS,
                    StructuralUnit.CLINIC_CHILDREN, location);
        } else if (department.equals(Department.STOMATOLOGY)) {
            structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.STOMATOLOGY.getName() + ". " + location;
        } else if (department.equals(Department.DIAGNOSTICS) || department.equals(Department.DISPENSARY_OBSERVATION)) {
            structuralUnit = defineStructuralUnitByField(otd, StructuralUnit.CLINIC_ADULTS,
                    StructuralUnit.CLINIC_CHILDREN, location);
        }
        return structuralUnit;
    }

    public static String defineStructuralUnitByField(String field, StructuralUnit structuralUnitAdults,
                                                     StructuralUnit structuralUnitChildren, String location) {
        String structuralUnit = "";
        if (field.startsWith("0"))
            structuralUnit = StructuralUnit.FILIAL.getName() + structuralUnitAdults.getName() + location;
        else if (field.startsWith("1"))
            structuralUnit = StructuralUnit.FILIAL.getName() + structuralUnitChildren.getName() + location;
        return structuralUnit;
    }

}
