package com.invoice.osn_onko_inogorod.verification;

import com.invoice.main.InvoiceData;
import com.invoice.main.enumeration.Tag;
import com.invoice.main.message.Xml;
import com.invoice.osn_onko_inogorod.enumeration.Department;
import com.invoice.main.enumeration.XmlPrefix;
import com.invoice.osn_onko_inogorod.xml.XmlProcessing;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.util.concurrent.atomic.AtomicReference;

public class XmlVerificationOsn {
    public static String verifyZsl(String xmlFileTitlePrefix, Element zSlElement, String nZap) {

        StringBuilder error = new StringBuilder("");
        //Проверить наличие подэлемента Z_SL.IDCASE
        String idCase = "*";
        NodeList zSlIdCaseList = zSlElement.getElementsByTagName(Tag.IDCASE.toString());
        if (zSlIdCaseList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.IDCASE, nZap, idCase));
        } else if (zSlIdCaseList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.IDCASE, nZap, idCase));
        } else {
            idCase = zSlIdCaseList.item(0).getTextContent();
        }
        //Проверить наличие подэлемента Z_SL.FOR_POM
        NodeList zSlForPomList = zSlElement.getElementsByTagName(Tag.FOR_POM.toString());
        if (zSlForPomList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.FOR_POM, nZap, idCase));
        } else if (zSlForPomList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.FOR_POM, nZap, idCase));
        }
        //Проверить наличие подэлемента Z_SL.IDSP
        String idsp = "*";
        NodeList zSlIdspList = zSlElement.getElementsByTagName(Tag.IDSP.toString());
        if (zSlIdspList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.IDSP, nZap, idCase));
        } else if (zSlIdspList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.IDSP, nZap, idCase));
        } else {
            idsp = zSlIdspList.item(0).getTextContent();
            //Проверить наличие подэлемента Z_SL.SL
            NodeList zSlSlList = zSlElement.getElementsByTagName(Tag.SL.toString());
            if (zSlSlList.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL, nZap, idCase));
            } else {
                Element zSlSlElement = (Element) zSlSlList.item(0);
                if (!idCase.equals("*") && !idsp.equals("*"))
                    error.append(verifyZslSl(xmlFileTitlePrefix, zSlSlElement, nZap, idCase, idsp));
            }
        }
        return error.toString();
    }

    public static String verifyZslSl(String xmlFileTitlePrefix, Element zSlSlElement, String nZap, String idCase, String idsp) {
          StringBuilder error = new StringBuilder("");
        //Проверить подэлемент Z_SL.SL.SL_ID
        NodeList zSlSlSlIdList = zSlSlElement.getElementsByTagName(Tag.SL_ID.toString());
        if (zSlSlSlIdList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.SL_ID, nZap, idCase));
        } else if (zSlSlSlIdList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.SL_ID, nZap, idCase));
        }

        NodeList zSlSlUslList = zSlSlElement.getElementsByTagName(Tag.USL.toString());
        NodeList zSlSlKsgList = zSlSlElement.getElementsByTagName(Tag.KSG_KPG.toString());

        //Проверить подэлемент Z_SL.SL.PODR
        String otd = "*";
        NodeList zSlSlOtdList = zSlSlElement.getElementsByTagName(Tag.PODR.toString());
        if (zSlSlOtdList.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.PODR, nZap, idCase));
        } else if (zSlSlOtdList.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.PODR, nZap, idCase));
        } else {
            otd = zSlSlOtdList.item(0).getTextContent();
        }

        //Проверить подэлемент Z_SL.SL.P_CEL
        String pCel = "*";
        if (zSlSlKsgList.getLength() == 0) {
            NodeList zSlSlPcelList = zSlSlElement.getElementsByTagName(Tag.P_CEL.toString());
            if (zSlSlPcelList.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.P_CEL, nZap, idCase));
            } else if (zSlSlPcelList.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.P_CEL, nZap, idCase));
            } else pCel = zSlSlElement.getElementsByTagName(Tag.P_CEL.toString()).item(0).getTextContent();
        } else {
            NodeList zSlSlLpu1List = zSlSlElement.getElementsByTagName(Tag.LPU_1.toString());
            if (zSlSlLpu1List.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.LPU_1, nZap, idCase));
            } else if (zSlSlLpu1List.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.LPU_1, nZap, idCase));
            }
        }

        //Проверить подэлемент Z_SL.SL.USL
        if (zSlSlUslList.getLength() != 0 && !pCel.equals("*"))
            error.append(verifyUslList(xmlFileTitlePrefix, zSlSlUslList, nZap, idCase, pCel, idsp));

        //Проверить подэлемент Z_SL.SL.KSG_KPG
        if (zSlSlKsgList.getLength() != 0 && !otd.equals("*"))
            error.append(verifyElementForKsg(zSlSlElement, zSlSlKsgList, nZap, idCase, idsp, otd));

        //Проверить наличие подэлемента Z_SL.SL.USL и Z_SL.SL.KSG_KPG
        if (zSlSlElement.getElementsByTagName(Tag.USL.toString()).getLength() == 0 &&
                zSlSlElement.getElementsByTagName(Tag.KSG_KPG.toString()).getLength() == 0)
            error.append(String.format("Должен быть либо подэлемент %s, либо подэлемент %s в элементе ZAP " + nZap + " c IDCASE " + idCase + " в xml\n", Tag.Z_SL + "." + Tag.SL + "." + Tag.USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.KSG_KPG));

        return error.toString();
    }

    public static String verifyUslList(String xmlFileTitlePrefix, NodeList zSlSlUslList, String nZap, String idCase, String pCel, String idsp) {
         AtomicReference<StringBuilder> error = new AtomicReference<>(new StringBuilder(""));
        int countSumVnull = 0;
        String nmy = "*";
        String otd = "*";
        double sumVusl = 0.0;
        verifyDepartmentUslList(xmlFileTitlePrefix, zSlSlUslList, countSumVnull, idCase, pCel, otd, nmy, error);
        for (int i = 0; i < zSlSlUslList.getLength(); i++) {
            Element zSlSlUslElement = (Element) zSlSlUslList.item(i);

            //Проверить наличие подэлемента Z_SL.SL.USL.RTY
            String RTY = "*";
            NodeList zSlSlUslRTYList = zSlSlUslElement.getElementsByTagName(Tag.RTY.toString());
            if (zSlSlUslRTYList.getLength() == 0) {
                error.get().append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.RTY, nZap, idCase, RTY));
            } else if (zSlSlUslRTYList.item(0).getTextContent().isEmpty()) {
                error.get().append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.RTY, nZap, idCase, RTY));
            } else RTY = zSlSlUslRTYList.item(0).getTextContent();

            //Проверить наличие подэлемента Z_SL.SL.USL.NM_Y
            NodeList zSlSlUslnmyList = zSlSlUslElement.getElementsByTagName(Tag.NM_Y.toString());
            if (zSlSlUslnmyList.getLength() == 0) {
                error.get().append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.NM_Y, nZap, idCase, RTY));
            } else if (zSlSlUslnmyList.item(0).getTextContent().isEmpty()) {
                error.get().append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.NM_Y, nZap, idCase, RTY));
            } else {
                nmy = zSlSlUslElement.getElementsByTagName(Tag.NM_Y.toString()).item(0).getTextContent();
            }

            if (XmlProcessing.pattern.matcher(nmy).matches()) {
                continue;
            }

            //Проверить наличие подэлемента Z_SL.SL.USL.LPU_1
            NodeList zSlSlUslLpu1List = zSlSlUslElement.getElementsByTagName(Tag.LPU_1.toString());
            if (zSlSlUslLpu1List.getLength() == 0) {
                error.get().append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.LPU_1, nZap, idCase, RTY));
            } else if (zSlSlUslLpu1List.item(0).getTextContent().isEmpty()) {
                error.get().append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.LPU_1, nZap, idCase, RTY));
            }

            //Проверить подэлемент Z_SL.SL.USL.PODR
            NodeList zSlSlUslOtdList = zSlSlUslElement.getElementsByTagName(Tag.PODR.toString());
            if (zSlSlUslOtdList.getLength() == 0) {
                error.get().append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.PODR, nZap, idCase, RTY));
            } else if (zSlSlUslOtdList.item(0).getTextContent().isEmpty()) {
                error.get().append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.PODR, nZap, idCase, RTY));
            } else {
                otd = zSlSlUslOtdList.item(0).getTextContent();
            }

            //Проверить наличие подэлемента Z_SL.SL.USL.KOL_USL
            NodeList zSlSlUslKolUslList = zSlSlUslElement.getElementsByTagName(Tag.KOL_USL.toString());
            if (zSlSlUslKolUslList.getLength() == 0) {
                error.get().append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.KOL_USL, nZap, idCase, RTY));
            } else if (zSlSlUslKolUslList.item(0).getTextContent().isEmpty()) {
                error.get().append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.KOL_USL, nZap, idCase, RTY));
            }

            //Проверить наличие подэлемента Z_SL.SL.USL.SUMV_USL
            NodeList zSlSlUslSumVuslList = zSlSlUslElement.getElementsByTagName(Tag.SUMV_USL.toString());
            if (zSlSlUslSumVuslList.getLength() == 0) {
                error.get().append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE_IN_USL, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.SUMV_USL, nZap, idCase, RTY));
            } else {
                String sumV = zSlSlUslSumVuslList.item(0).getTextContent();
                if (sumV.isEmpty()) {
                    error.get().append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_IN_USL_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.USL + "." + Tag.SUMV_USL, nZap, idCase, RTY));
                } else {
                    sumVusl = Double.parseDouble(sumV);
                    if (sumVusl == 0.0)
                        countSumVnull++;
                }
            }
            //Проверить значение подэлемента Z_SL.IDSP, Z_SL.SL.P_CEL
            //Проверить нулевое значение подэлемента Z_SL.SL.USL.SUMV_USL при подушевом нормативе
            if (!otd.equals("*") && !nmy.equals("*") && !RTY.equals("*")) {
                error.get().append(XmlValuesVerification.verifyIdspPcelUsl(idCase, idsp, pCel, otd, nmy, RTY));
                error.get().append(verifyPerCapitaUsl(xmlFileTitlePrefix, idCase, otd, nmy, sumVusl));
            }
        }

        return error.toString();
    }

    public static void verifyDepartmentUslList(String xmlFileTitlePrefix, NodeList zSlSlUslList, int countSumVnull, String idCase, String pCel, String otd, String nmy, AtomicReference<StringBuilder> error) {
         if (XmlProcessing.verifyVisitingUsl(otd, nmy)) {
            error.get().append(verifyPcelVisitingUslList(xmlFileTitlePrefix, zSlSlUslList.getLength(), idCase, pCel, countSumVnull));
        } else if (XmlProcessing.verifyFapUsl(otd)) {
            error.get().append(verifyFapUslList(zSlSlUslList, error));
        }
    }

    public static String verifyElementForKsg(Element zSlSlElement, NodeList zSlSlKsgList, String nZap, String idCase, String idsp, String otd) {
         StringBuilder error = new StringBuilder("");
        //Проверить наличие подэлемента Z_SL.SL.SUM_M
        NodeList zSlSlSumM = zSlSlElement.getElementsByTagName(Tag.SUM_M.toString());
        if (zSlSlSumM.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.SUM_M, nZap, idCase));
        } else if (zSlSlSumM.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.SUM_M, nZap, idCase));
        }
        //Проверить наличие подэлемента Z_SL.SL.KD
        NodeList zSlSlKd = zSlSlElement.getElementsByTagName(Tag.KD.toString());
        if (zSlSlKd.getLength() == 0) {
            error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_WITH_IDCASE, Tag.Z_SL + "." + Tag.SL + "." + Tag.KD, nZap, idCase));
        } else if (zSlSlKd.item(0).getTextContent().isEmpty()) {
            error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_WITH_IDCASE_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.KD, nZap, idCase));
        }

        error.append(verifyKsg(zSlSlKsgList, nZap, idCase, idsp, otd));
        return error.toString();
    }

    public static String verifyKsg(NodeList zSlSlKsgList, String nZap, String idCase, String idsp, String otd) {
         StringBuilder error = new StringBuilder("");
        for (int j = 0; j < zSlSlKsgList.getLength(); j++) {
            Element zSlSlKsgElement = (Element) zSlSlKsgList.item(j);
            NodeList nKsgList = zSlSlKsgElement.getElementsByTagName(Tag.N_KSG.toString());

            //Проверить наличие подэлемента Z_SL.SL.KSG_KPG.N_KSG
            String nKsg = "*";
            if (nKsgList.getLength() == 0) {
                error.append(String.format(Xml.THERE_IS_NO_SUBELEMENT_IN_ZAP_IN_KSG_KPG, Tag.Z_SL + "." + Tag.SL + "." + Tag.KSG_KPG + "." + Tag.N_KSG, nZap, idCase, nKsg));
            } else if (nKsgList.item(0).getTextContent().isEmpty()) {
                error.append(String.format(Xml.SUBELEMENT_VALUE_IN_ZAP_IN_KSG_KPG_MUST_NOT_BE_EMPTY, Tag.Z_SL + "." + Tag.SL + "." + Tag.KSG_KPG + "." + Tag.N_KSG, nZap, idCase, nKsg));
            } else {
                nKsg = nKsgList.item(0).getTextContent();
            }
            if (!nKsg.equals("*"))
                error.append(XmlValuesVerification.verifyIdspKsg(idCase, idsp, otd, nKsg));
        }
        return error.toString();
    }

    public static String verifyPcelVisitingUslList(String xmlFileTitlePrefix, int zSlSlUslListLength, String idCase, String pCel, int countSumVnull) {
        StringBuilder error = new StringBuilder("");
        boolean inogorod = xmlFileTitlePrefix.equals(XmlPrefix.RM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CR.getName());
        boolean perCapitaStandard = InvoiceData.getPerCapitaStandard();
        if ((perCapitaStandard && inogorod) || !perCapitaStandard) {
            if (pCel.equals("1.0")) {
                if (zSlSlUslListLength > 1) {
                    error.append("\n" + "В подразделении " + Department.CLINIC_VISITING.getName() + " при P_CEL = 1.0  -  должна быть только одна услуга USL. IDCASE " + idCase);
                }
            } else if (pCel.equals("3.0")) {
                if (zSlSlUslListLength == 1) {
                    error.append("\n" + "Если в подразделении " + Department.CLINIC_VISITING.getName() + "  при P_CEL = 3.0  -  должны быть несколько услуг USL. IDCASE " + idCase);
                } else if (zSlSlUslListLength == countSumVnull) {
                    error.append("\n" + "В подразделении " + Department.CLINIC_VISITING.getName() + " при P_CEL = 3.0  - хотя бы одна услуга USL должна быть с ненулевой суммой. IDCASE " + idCase);
                }
            }
        }
        return error.toString();
    }

    public static String verifyFapUslList(NodeList zSlSlUslList, AtomicReference<StringBuilder> error) {
        boolean statement = zSlSlUslList.getLength() == 1;
        if (!statement) {
            error.get().
                    append("\nВ подразделении ФАПы может быть только одна услуга");
        }
        return error.toString();
    }

    public static String verifyPerCapitaUsl(String xmlFileTitlePrefix, String idCase, String otd, String nmy, double sumVusl) {
        StringBuilder error = new StringBuilder("");
        boolean osn_onko = xmlFileTitlePrefix.equals(XmlPrefix.HM.getName()) || xmlFileTitlePrefix.equals(XmlPrefix.CM.getName());
        boolean perCapita = InvoiceData.getPerCapitaStandard();
        if (perCapita && osn_onko && (XmlProcessing.verifyVisitingUsl(otd, nmy) || XmlProcessing.verifyFapUsl(otd))) {
            if (sumVusl != 0.0) {
                error.append("\nC применением подушевого норматива в подразделении " + (XmlProcessing.verifyFapUsl(otd) ? Department.FAPS.getName() : Department.CLINIC_VISITING.getName())
                        + "\n сумма SUMV_USL по услуге " + nmy + " должна быть нулевой. IDCASE " + idCase);
            }
        }
        return error.toString();
    }
}

