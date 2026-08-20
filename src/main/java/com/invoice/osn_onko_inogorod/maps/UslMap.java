package com.invoice.osn_onko_inogorod.maps;

import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.osn_onko_inogorod.usl.Usl;
import com.invoice.osn_onko_inogorod.xml.XmlProcessing;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;


public class UslMap {
    private static final Logger logger = LogManager.getLogger(UslMap.class);
    private static Map<Department, Map<String, Map<String, Map<String, List<Usl>>>>> uslMap = new LinkedHashMap<>();

    public static StringBuilder buildMapFromUslList() {
        logger.info("public static StringBuilder buildMapFromUslList()");
        AtomicReference<StringBuilder> message = new AtomicReference<>(new StringBuilder(""));
        List<Usl> listVisiting = XmlProcessing.getListVisiting();
        Department visiting = Department.CLINIC_VISITING;
        if (!listVisiting.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapClinicVisiting = DepartmentVisitingConsStomatDiagDispMap.
                    buildVisitingConsStomatDiagDispMap(visiting, listVisiting, message);
            uslMap.put(visiting, mapClinicVisiting);
        } else {
            uslMap.put(visiting, null);
        }

        List<Usl> listUrgent = XmlProcessing.getListUrgent();
        Department urgent = Department.CLINIC_URGENT;
        if (!listUrgent.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapUrgent = DepartmentUrgentMap.
                    buildUrgentMap(listUrgent, message);
            uslMap.put(urgent, mapUrgent);
        } else {
            uslMap.put(urgent, null);
        }

        List<Usl> listConsulting = XmlProcessing.getListConsulting();
        Department consulting = Department.CLINIC_CONSULTING;
        if (!listConsulting.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapConsulting= DepartmentVisitingConsStomatDiagDispMap.
                    buildVisitingConsStomatDiagDispMap(consulting, listConsulting, message);
            uslMap.put(consulting, mapConsulting);
        } else {
            uslMap.put(consulting, null);
        }

        List<Usl> listHospital = XmlProcessing.getListHospital();
        Department hospital = Department.HOSPITAL;
        if (!listHospital.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapHospital = DepartmentHospitalDayHospitalMap.buildHospitalDayHospitalMap(hospital, listHospital, message);
            uslMap.put(hospital, mapHospital);
        } else {
            uslMap.put(hospital, null);
        }

        List<Usl> listDayHospitalByHospital = XmlProcessing.getListDayHospitalByHospital();
        Department dayHospitalByHospital = Department.DAY_HOSPITAL_BY_HOSPITAL;
        if (!listDayHospitalByHospital.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapDayHospitalByHospital = DepartmentHospitalDayHospitalMap.buildHospitalDayHospitalMap(dayHospitalByHospital,
                    listDayHospitalByHospital, message);
            uslMap.put(dayHospitalByHospital, mapDayHospitalByHospital);
        } else {
            uslMap.put(dayHospitalByHospital, null);
        }

        List<Usl> listDayHospitalByClinic = XmlProcessing.getListDayHospitalByClinic();
        Department dayHospitalByClinic = Department.DAY_HOSPITAL_BY_CLINIC;
        if (!listDayHospitalByClinic.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapDayHospitalByClinic = DepartmentHospitalDayHospitalMap.buildHospitalDayHospitalMap(dayHospitalByHospital,
                    listDayHospitalByClinic, message);
            uslMap.put(dayHospitalByClinic, mapDayHospitalByClinic);
        } else {
            uslMap.put(dayHospitalByClinic, null);
        }

        uslMap.put(Department.AMBULANCE, null);

        List<Usl> listStomatology = XmlProcessing.getListStomatology();
        Department stomatology = Department.STOMATOLOGY;
        if (!listStomatology.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapStomatology = DepartmentVisitingConsStomatDiagDispMap.
                    buildVisitingConsStomatDiagDispMap(stomatology, listStomatology, message);
            uslMap.put(stomatology, mapStomatology);
        } else {
            uslMap.put(stomatology, null);
        }

        List<Usl> listFaps = XmlProcessing.getListFaps();
        Department faps = Department.FAPS;
        if (!listFaps.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapFaps = DepartmentFapsMap.buildFapsMap(listFaps, message);
            uslMap.put(faps, mapFaps);
        } else {
            uslMap.put(faps, null);
        }

        List<Usl> listDiagnostics = XmlProcessing.getListDiagnostics();
        Department diagnostics = Department.DIAGNOSTICS;
        if (!listDiagnostics.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapDiagnostics= DepartmentVisitingConsStomatDiagDispMap.
                    buildVisitingConsStomatDiagDispMap(diagnostics, listDiagnostics, message);
            uslMap.put(diagnostics, mapDiagnostics);
        } else {
            uslMap.put(diagnostics, null);
        }

        uslMap.put(Department.ADDITIONAL_SUM, null);

        List<Usl> listDispensaryObservation = XmlProcessing.getListDispensaryObservation();
        Department dispensaryObservation = Department.DISPENSARY_OBSERVATION;
        if (!listDispensaryObservation.isEmpty()) {
            Map<String, Map<String, Map<String, List<Usl>>>> mapDispensaryObservation = DepartmentVisitingConsStomatDiagDispMap.
                    buildVisitingConsStomatDiagDispMap(dispensaryObservation, listDispensaryObservation, message);
            uslMap.put(dispensaryObservation, mapDispensaryObservation);
        } else {
            uslMap.put(dispensaryObservation, null);
        }

        return message.get();
    }

    public static Map<Department, Map<String, Map<String, Map<String, List<Usl>>>>> getUslMap() {
        return uslMap;
    }
}
