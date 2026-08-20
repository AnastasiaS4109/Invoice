package com.invoice.main;

import com.invoice.main.enumeration.Tag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.*;
import java.net.URISyntaxException;
import java.util.*;
import java.util.stream.Collectors;

public class Operations {
    private static final Logger logger = LogManager.getLogger(Operations.class);
    private static final String MO = "MO.xlsx";
    private static final String F003 = "F003.xml";
    private static final String T002 = "T002.xml";
    private static final String T004 = "T004.xml";
    private static final String T006 = "T006.xml";
    private static final String T009 = "T009.xml";
    private static final String T010LPU = "T010.xlsx";
    static final String V005 = "V005.xml";
    static final String ANNEX8 = "Приложение №8.xlsx";
    static final String ANNEX8_1 = "Приложение №8.1.xlsx";
    static final String ANNEX9 = "Приложение №9.xlsx";
    static final String ANNEX10_1 = "Приложение №10.1.xlsx";
    static final String ANNEX11 = "Приложение №11.xlsx";
    private static HashMap<String, String> lpuNames = new HashMap<>();
    private static HashMap<String, ArrayList<String>> codeMoNameAddressMap = new HashMap<>();
    private static HashMap<String, String> nmyNameMap = new HashMap<>();
    private static HashMap<String, String> codeGenderNameMap = new HashMap<>();
    static HashMap<String, String> tarifs = new HashMap<>();
    static HashMap<String, String> otdNameMapT002 = new HashMap<>();
    static HashMap<String, String> uslNameMapT009 = new HashMap<>();
    static HashMap<String, String> uslUetMapT006 = new HashMap<>();

    public static String getMO() {
        return MO;
    }

    public static String getF003() {
        return F003;
    }

    public static String getT002() {
        return T002;
    }

    public static String getT004() {
        return T004;
    }

    public static String getT006() {
        return T006;
    }

    public static String getT009() {
        return T009;
    }

    public static String getT010Lpu1() {
        return T010LPU;
    }

    public static String getV005() {
        return V005;
    }

    public static String getAnnex8() {
        return ANNEX8;
    }

    public static String getAnnex8_1() {
        return ANNEX8_1;
    }

    public static String getAnnex9() {
        return ANNEX9;
    }

    public static String getAnnex10_1() {
        return ANNEX10_1;
    }

    public static String getAnnex11() {
        return ANNEX11;
    }

    public static Document getXmlFromLocalSystem(String filePath) {
        File file = new File(filePath);
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder;
        Document doc = null;
        try {
            dBuilder = dbFactory.newDocumentBuilder();
            doc = dBuilder.parse(file);
            doc.getDocumentElement().normalize();
        } catch (SAXException | ParserConfigurationException | IOException e1) {
            e1.printStackTrace();
        }
        return doc;
    }

    public static Document getXml(String folder) throws FileNotFoundException, URISyntaxException {
        InputStream inputStream = getFileInputStreamFromResources("xml", folder);
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder;
        Document doc = null;
        try {
            dBuilder = dbFactory.newDocumentBuilder();
            doc = dBuilder.parse(inputStream);
            doc.getDocumentElement().normalize();
        } catch (SAXException | ParserConfigurationException | IOException e1) {
            e1.printStackTrace();
        }
        return doc;
    }

    public static HashMap<String, String> getMapFromXml(String zap, String tag1, String tag2, String filePath) throws FileNotFoundException, URISyntaxException {
        logger.info("public static HashMap<String, String> getMapFromXml(String zap, String tag1, String tag2, String filePath)");
        Document document = getXml(filePath);
        NodeList zapList = document.getElementsByTagName(zap);
        HashMap<String, String> map = new HashMap<>();
        for (int i = 0; i < zapList.getLength(); i++) {
            Element element = (Element) zapList.item(i);
            String code = element.getElementsByTagName(tag1).item(0).getTextContent();
            String name = element.getElementsByTagName(tag2).item(0).getTextContent();
            if ((code != null) && (code.length() == 6 || code.length() == 8) && name != null) {
                map.put(code, name);
            }
        }
        return map;
    }

    public static HashMap<String, String> getMapFromXls(int column1, int column2, String folder) throws IOException, URISyntaxException {
        logger.info("public static HashMap<String, String> getMapFromXls(int column1, int column2, String folder)");
        XSSFWorkbook myWorkBook = new XSSFWorkbook(getFileInputStreamFromResources("xls", folder));
        XSSFSheet mySheet = myWorkBook.getSheetAt(0);
        Iterator<Row> rowIterator = mySheet.iterator();
        HashMap<String, String> map = new HashMap<>();
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Cell codeCell = row.getCell(column1);
            if (codeCell != null) {
                String code = "";
                if (codeCell.getCellType().equals(CellType.STRING))
                    code = codeCell.getStringCellValue();
                else if (codeCell.getCellType().equals(CellType.NUMERIC))
                    code = String.valueOf((int)codeCell.getNumericCellValue());
                Cell valueCell = row.getCell(column2);
                if ((code != null) && (code.length() == 6 || code.length() == 8) && valueCell != null) {
                    String value = getStringCellValue(valueCell);
                    map.put(code, value);
                }
            }
        }
        return map;
    }

    public static HashMap<String, ArrayList<String>> getMapFromXls(int column1, int column2, int column3, String folder)
            throws IOException, URISyntaxException {
        logger.info("public static HashMap<String, ArrayList<String>> getMapFromXls(int column1, int column2, int column3, String folder)");
        XSSFWorkbook myWorkBook = new XSSFWorkbook(getFileInputStreamFromResources("xls", folder));
        XSSFSheet mySheet = myWorkBook.getSheetAt(0);
        Iterator<Row> rowIterator = mySheet.iterator();
        rowIterator.next();
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Cell codeCell_l = row.getCell(column1);
            Cell codeCell_2 = row.getCell(column2);
            Cell codeCell_3 = row.getCell(column3);
            String code = getStringCellValue(codeCell_l);
            String moName = codeCell_2.getStringCellValue();
            String moAddress = codeCell_3.getStringCellValue();
            map.put(code, new ArrayList<>(List.of(moName, moAddress)));
        }
        return map;
    }

    public static InputStream getFileInputStreamFromResources(String folder, String appendix) throws URISyntaxException, FileNotFoundException {
        return Operations.class.getResourceAsStream("/" + folder + "/" + appendix + "");
    }

    public static String getStringCellValue(Cell cell) {
        String value = null;
        if (cell.getCellType().equals(CellType.STRING))
            value = cell.getStringCellValue();
        else if (cell.getCellType().equals(CellType.NUMERIC))
            value = String.valueOf(cell.getNumericCellValue());
        return value;
    }

    public static void fillCodeNameMap(String filePath, String tag, String tag1, String tag2, HashMap<String, String> codeNameMap) throws FileNotFoundException, URISyntaxException {
        logger.info("public static void fillCodeNameMap(String filePath, String tag, String tag1, String tag2, HashMap<String, String> codeNameMap)");
        Document document = getXml(filePath);
        NodeList medCompanyNodeList = document.getElementsByTagName(tag);
        for (int i = 0; i < medCompanyNodeList.getLength(); i++) {
            Element medCompanyElement = (Element) medCompanyNodeList.item(i);
            String code = medCompanyElement.getElementsByTagName(tag1).item(0).getTextContent();
            String name = medCompanyElement.getElementsByTagName(tag2).item(0).getTextContent();
            codeNameMap.put(code, name);
        }
    }

    public static HashMap<String, String> getDuplicateIdCasesIdPacs(List<LinkedHashMap<String, String>> idCaseIdPacCompoundList) {
        logger.info("public static HashMap<String, String> getDuplicateIdCasesIdPacs(List<LinkedHashMap<String, String>> idCaseIdPacCompoundList)");
        LinkedHashMap<String, String> idCaseIdPacUniqueMap = new LinkedHashMap<>(idCaseIdPacCompoundList.stream().flatMap(map -> map.entrySet().stream()).distinct().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
        HashMap<String, String> idCaseIdPacDuplicatesMap = new HashMap<>();
        for (Map.Entry<String, String> idCaseIdPacUniqueEntry : idCaseIdPacUniqueMap.entrySet()) {
            String idCase = idCaseIdPacUniqueEntry.getKey();
            String idPac = idCaseIdPacUniqueEntry.getValue();
            int i = 0;
            compoundloop:
            for (int n = 0; n < idCaseIdPacCompoundList.size(); n++) {
                LinkedHashMap<String, String> idCaseIdPacMap = idCaseIdPacCompoundList.get(n);
                for (Map.Entry<String, String> idCaseIdPacEntry : idCaseIdPacMap.entrySet()) {
                    if (idPac.equals(idCaseIdPacEntry.getValue()))
                        i++;
                    if (i > 1) {
                        idCaseIdPacDuplicatesMap.put(idCase, idPac);
                        break compoundloop;
                    }
                }
            }
        }
        return idCaseIdPacDuplicatesMap;
    }


    public static String getFileExtension(String selectedFileName) {
        String extension = "";
        int index = selectedFileName.lastIndexOf('.');
        if (index > 0) {
            extension = selectedFileName.substring(index + 1);
        }
        return extension;
    }

    public static String getNameUsl(String nmy) {
        return nmyNameMap.get(nmy);
    }

    public static String getNameMo(String codeМо) {
        return codeMoNameAddressMap.get(codeМо).get(0);
    }

    public static String getAddress(String codeМо) {
        return codeMoNameAddressMap.get(codeМо).get(1);
    }

    public static String getNameLpu1(String lpu1) {
        return lpuNames.get(lpu1);
    }

    public static HashMap<String, String> getnmyNameMap() {
        return nmyNameMap;
    }

    public static void addTonmyNameMap(HashMap<String, String> map) {
        nmyNameMap.putAll(map);
    }

    public static HashMap<String, String> getCodeGenderNameMap() {
        return codeGenderNameMap;
    }

    public static void addToTarifsMap(Map<String, String> tarifsAnnexMap) {
        tarifs.putAll(tarifsAnnexMap);
    }

    public static HashMap<String, String> getTarifsMap() {
        return tarifs;
    }

    public static void setLpuNamesMap(int column1, int column2, String filePath) throws IOException, URISyntaxException {
        lpuNames = new HashMap<>(getMapFromXls(column1, column2, filePath));
    }

    public static HashMap<String, String> getLpuNamesMap() {
        return lpuNames;
    }

    public static void setMoCodeNameAddressMapFromXls(int column1, int column2, int column3, String filePath) throws IOException, URISyntaxException {
        codeMoNameAddressMap = new HashMap<>(getMapFromXls(column1, column2, column3, filePath));
    }

    public static HashMap<String, ArrayList<String>> getCodeMoNameAddressMap() {
        return codeMoNameAddressMap;
    }

    public static void setOtdNameMapT002() throws FileNotFoundException, URISyntaxException {
        otdNameMapT002 = new HashMap<>(getMapFromXml(Tag.ZAP.toString().toLowerCase(), Tag.COD_OTD.toString(), Tag.NAME_OTD.toString(), Operations.getT002()));
    }

    public static HashMap<String, String> getOtdNameMapT002() {
        return otdNameMapT002;
    }

    public static void setUslNameMapT009() throws FileNotFoundException, URISyntaxException {
        uslNameMapT009 = new HashMap<>(Operations.getMapFromXml(Tag.ZAP.toString(), Tag.NM_Y.toString(), Tag.NAME_USL.toString(), Operations.getT009()));
    }

    public static HashMap<String, String> getUslNameMapT009() {
        return uslNameMapT009;
    }

    public static void setUslUetMapT006() throws FileNotFoundException, URISyntaxException {
        uslUetMapT006 = new HashMap<>(Operations.getMapFromXml(Tag.ZAP.toString(), Tag.NM_Y.toString(), Tag.UET.toString(), Operations.getT006()));
    }

    public static HashMap<String, String> getUslUetMapT006() {
        return uslUetMapT006;
    }

}
