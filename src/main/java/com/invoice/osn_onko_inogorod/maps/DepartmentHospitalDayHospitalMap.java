package com.invoice.osn_onko_inogorod.maps;

import com.invoice.main.InvoiceData;
import com.invoice.main.Operations;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.enumeration.StructuralUnit;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.usl.UslSt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;

import static java.util.stream.Collectors.groupingBy;

public class DepartmentHospitalDayHospitalMap {
    private static final Logger logger = LogManager.getLogger(DepartmentHospitalDayHospitalMap.class);
    public static Map<String, Map<String, Map<String, List<Usl>>>> buildHospitalDayHospitalMap(Department department,
     List<Usl> listHospital,AtomicReference<StringBuilder> message) {
        logger.info("public static Map<String, Map<String, Map<String, List<Usl>>>> buildHospitalDayHospitalMap(Department department,\nList<Usl> listHospital,AtomicReference<StringBuilder> message)");
        return listHospital.stream().
                collect(groupingBy(u -> {
                            String idCase = u.getIdCase();
                            String nKsg = ((UslSt) u).getNksg();
                            String lpu1 = u.getLpu1();
                            String lpu1Name = Operations.getNameLpu1(lpu1);
                            String otd = u.getOtd();
                            String structuralUnit = defineStructuralUnitByLpu1(department, otd, lpu1, lpu1Name, idCase, nKsg, message);
                            return structuralUnit;
                        }, TreeMap::new,
                        groupingBy(Usl::getOtd, groupingBy(usl ->
                                ((UslSt) usl).getNksg())
                        )));
    }


    public static String defineStructuralUnitByLpu1(Department department, String otd, String lpu1, String lpu1Name,
                                                    String idCase, String nKsg, AtomicReference<StringBuilder> message) {
        String headMedicalOrganizationLocation = InvoiceData.getHeadMedicalOrganization();
        String filialLocation = InvoiceData.getFilial();
        String structuralUnit = "";
        if (lpu1Name == null) {
            message.get().append(String.format(Errors.KSG_KPG_LPU1_ERROR.getText(), lpu1, nKsg, idCase));
        } else if (InvoiceData.getFilialAvailability()) {
            if (InvoiceData.lpu1NameIsFilial(InvoiceData.getCodeMo(), lpu1Name)) {
                structuralUnit = defineStructuralUnit(department, otd, filialLocation);
            } else
                structuralUnit = defineStructuralUnit(department, otd, headMedicalOrganizationLocation);
        } else {
            structuralUnit = defineStructuralUnit(department, otd, headMedicalOrganizationLocation);
        }
        if (structuralUnit.isEmpty())
            message.get().append(String.format(Errors.GROUPING_KSG_BY_N_KSG_PODR.getText(), nKsg, idCase));
        return structuralUnit;
    }

    public static String defineStructuralUnit(Department department, String otd, String location) {
         String structuralUnit = "";
        if (department.equals(Department.HOSPITAL)) {
            if (otd.startsWith("0"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL_ADULTS.getName() + location;
            else if (otd.startsWith("1"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.HOSPITAL_CHILDREN.getName() + location;
        } else if (department.equals(Department.DAY_HOSPITAL_BY_CLINIC)) {
            if (otd.startsWith("0"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.DAY_HOSPITAL_BY_CLINIC_ADULTS.getName() + location;
            else if (otd.startsWith("1"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.DAY_HOSPITAL_BY_CLINIC_CHILDREN.getName() + location;
        } else if (department.equals(Department.DAY_HOSPITAL_BY_HOSPITAL)) {
            if (otd.startsWith("0"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.DAY_HOSPITAL_BY_HOSPITAL_ADULTS.getName() + location;
            else if (otd.startsWith("1"))
                structuralUnit = StructuralUnit.FILIAL.getName() + StructuralUnit.DAY_HOSPITAL_BY_HOSPITAL_CHILDREN.getName() + location;
        }
        return structuralUnit;
    }
}
