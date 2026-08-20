package com.invoice.main.design;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.time.format.DateTimeFormatter;

public class ExcelDesign {
    static XSSFCellStyle styleBoldLeftBottom;
    static XSSFCellStyle styleItalicBoldLeftBottom;
    static XSSFCellStyle styleItalicBoldLeftBottomBordered;
    static XSSFCellStyle styleBoldLeftBottomUnderline;
    static XSSFCellStyle styleLeftBottom;
    static XSSFCellStyle styleRightTop;
    static XSSFCellStyle styleRightBottom;
    static XSSFCellStyle styleIntRightBottom;
    static XSSFCellStyle styleIntBoldLeftBottom;
    static XSSFCellStyle styleIntBoldCenterBottom;
    static XSSFCellStyle styleIntItalicBoldLeftBottom;
    static XSSFCellStyle styleIntBoldRightBottom;
    static XSSFCellStyle styleIntItalicBoldRightBottom;
    static XSSFCellStyle styleRightBottomBordered;
    static XSSFCellStyle styleDoubleLeftBottom;
    static XSSFCellStyle styleDoubleRightTop;
    static XSSFCellStyle styleDoubleRightBottom;
    static XSSFCellStyle styleDoubleBoldLeftBottom;
    static XSSFCellStyle styleDoubleItalicBoldLeftBottom;
    static XSSFCellStyle styleDoubleBoldRightBottom;
    static XSSFCellStyle styleDoubleItalicBoldRightBottom;
    static XSSFCellStyle styleCenterBottomBordered;
    static XSSFCellStyle styleLeftBottomBordered;
    static XSSFCellStyle styleBoldLeftBottomBordered;
    static XSSFCellStyle styleIntLeftBottomBordered;
    static XSSFCellStyle styleIntBoldLeftBottomBordered;
    static XSSFCellStyle styleIntBoldCenterBottomBordered;
    static XSSFCellStyle styleDoubleRightBottomBordered;
    static XSSFCellStyle styleDoubleLeftBottomBordered;
    static XSSFCellStyle styleDoubleBoldRightBottomBordered;
    static XSSFCellStyle styleIntRightBottomBordered;
    static XSSFCellStyle styleIntBoldRightBottomBordered;
    private static XSSFCellStyle styleCenterBottom;
    private static XSSFCellStyle styleIntLeftBottom;
    private static final String CALIBRI = "Calibri";
    private static DateTimeFormatter dayMonthYearFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static DateTimeFormatter yearMonthDayFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static DateTimeFormatter getYearMonthDayFormatter() {
        return yearMonthDayFormatter;
    }

    public static DateTimeFormatter getDayMonthYearFormatter() {
        return dayMonthYearFormatter;
    }

    public static XSSFCellStyle getStyleBoldLeftBottom() {
        return styleBoldLeftBottom;
    }

    public static XSSFCellStyle getStyleItalicBoldLeftBottom() {
        return styleItalicBoldLeftBottom;
    }

    public static XSSFCellStyle getStyleItalicBoldLeftBottomBordered() {
        return styleItalicBoldLeftBottomBordered;
    }

    public static XSSFCellStyle getStyleBoldLeftBottomUnderline() {
        return styleBoldLeftBottomUnderline;
    }

    public static XSSFCellStyle getStyleLeftBottom() {
        return styleLeftBottom;
    }

    public static XSSFCellStyle getStyleRightTop() {
        return styleRightTop;
    }

    public static XSSFCellStyle getStyleRightBottom() {
        return styleRightBottom;
    }


    public static XSSFCellStyle getStyleCenterBottom() {
        return styleCenterBottom;
    }

    public static XSSFCellStyle getStyleIntLeftBottom() {
        return styleIntLeftBottom;
    }

    public static XSSFCellStyle getStyleIntBoldCenterBottom() {
        return styleIntBoldCenterBottom;
    }

    public static XSSFCellStyle getStyleIntItalicBoldLeftBottom() {
        return styleIntItalicBoldLeftBottom;
    }

    public static XSSFCellStyle getStyleIntRightBottom() {
        return styleIntRightBottom;
    }

    public static XSSFCellStyle getStyleIntItalicBoldRightBottom() {
        return styleIntItalicBoldRightBottom;
    }

    public static XSSFCellStyle getStyleIntBoldLeftBottom() {
        return styleIntBoldLeftBottom;
    }

    public static XSSFCellStyle getStyleIntBoldRightBottom() {
        return styleIntBoldRightBottom;
    }

    public static XSSFCellStyle getStyleRightBottomBordered() {
        return styleRightBottomBordered;
    }

    public static XSSFCellStyle getStyleDoubleLeftBottom() {
        return styleDoubleLeftBottom;
    }

    public static XSSFCellStyle getStyleDoubleRightTop() {
        return styleDoubleRightTop;
    }

    public static XSSFCellStyle getStyleDoubleRightBottom() {
        return styleDoubleRightBottom;
    }

    public static XSSFCellStyle getStyleDoubleBoldLeftBottom() {
        return styleDoubleBoldLeftBottom;
    }

    public static XSSFCellStyle getStyleDoubleItalicBoldLeftBottom() {
        return styleDoubleItalicBoldLeftBottom;
    }

    public static XSSFCellStyle getStyleDoubleBoldRightBottom() {
        return styleDoubleBoldRightBottom;
    }

    public static XSSFCellStyle getStyleDoubleItalicBoldRightBottom() {
        return styleDoubleItalicBoldRightBottom;
    }

    public static XSSFCellStyle getStyleCenterBottomBordered() {
        return styleCenterBottomBordered;
    }

    public static XSSFCellStyle getStyleLeftBottomBordered() {
        return styleLeftBottomBordered;
    }

    public static XSSFCellStyle getStyleBoldLeftBottomBordered() {
        return styleBoldLeftBottomBordered;
    }

    public static XSSFCellStyle getStyleIntLeftBottomBordered() {
        return styleIntLeftBottomBordered;
    }

    public static XSSFCellStyle getStyleIntBoldLeftBottomBordered() {
        return styleIntBoldLeftBottomBordered;
    }

    public static XSSFCellStyle getStyleIntBoldCenterBottomBordered() {
        return styleIntBoldCenterBottomBordered;
    }

    public static XSSFCellStyle getStyleDoubleRightBottomBordered() {
        return styleDoubleRightBottomBordered;
    }

    public static XSSFCellStyle getStyleDoubleLeftBottomBordered() {
        return styleDoubleLeftBottomBordered;
    }

    public static XSSFCellStyle getStyleDoubleBoldRightBottomBordered() {
        return styleDoubleBoldRightBottomBordered;
    }

    public static XSSFCellStyle getStyleIntRightBottomBordered() {
        return styleIntRightBottomBordered;
    }

    public static XSSFCellStyle getStyleIntBoldRightBottomBordered() {
        return styleIntBoldRightBottomBordered;
    }

    public static void defineStyles(XSSFWorkbook excelWorkbook) {
        styleBoldLeftBottom = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM);
        styleItalicBoldLeftBottom = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), true, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM);
        styleItalicBoldLeftBottomBordered = ExcelDesign.setBorder(ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), true, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleBoldLeftBottomUnderline = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.SINGLE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM);
        styleLeftBottom = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM);
        styleRightTop = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.TOP);
        styleRightBottom = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM);
        styleCenterBottom = ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.CENTER, VerticalAlignment.BOTTOM);
        styleIntLeftBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0");
        styleIntRightBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0");
        styleIntBoldLeftBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0");
        styleIntBoldCenterBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.CENTER, VerticalAlignment.BOTTOM, "#,##0");
        styleIntBoldRightBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0");
        styleIntItalicBoldLeftBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), true, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0");
        styleIntItalicBoldRightBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), true, true, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0");
        styleRightBottomBordered = ExcelDesign.setBorder(ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleDoubleBoldRightBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0.00");
        styleDoubleBoldLeftBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0.00");
        styleDoubleLeftBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0.00");
        styleDoubleItalicBoldLeftBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), true, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0.00");
        styleDoubleRightTop = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.TOP, "#,##0.00");
        styleDoubleRightBottom = ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0.00");
        styleCenterBottomBordered = ExcelDesign.setBorder(ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.CENTER, VerticalAlignment.BOTTOM), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleLeftBottomBordered = ExcelDesign.setBorder(ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleBoldLeftBottomBordered = ExcelDesign.setBorder(ExcelDesign.createStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleIntLeftBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleIntBoldLeftBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleIntBoldCenterBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.CENTER, VerticalAlignment.BOTTOM, "#,##0"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleDoubleRightBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0.00"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleDoubleLeftBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.LEFT, VerticalAlignment.BOTTOM, "#,##0.00"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleDoubleBoldRightBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0.00"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleIntRightBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, false, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
        styleIntBoldRightBottomBordered = ExcelDesign.setBorder(ExcelDesign.createNumericStyle(excelWorkbook, ExcelDesign.createFont(excelWorkbook.createFont(), false, true, FontUnderline.NONE),
                HorizontalAlignment.RIGHT, VerticalAlignment.BOTTOM, "#,##0"), BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN, BorderStyle.THIN);
    }

    public static String getCalibri() {
        return CALIBRI;
    }

    public static Font createFont(XSSFFont font, boolean italic, boolean bold, FontUnderline fontUnderline) {
        font.setFontHeightInPoints((short) 11);
        font.setFontName(getCalibri());
        font.setItalic(italic);
        font.setBold(bold);
        font.setUnderline(fontUnderline);
        return font;
    }

    public static XSSFCellStyle createStyle(XSSFWorkbook workbook, Font font, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment) {
        XSSFCellStyle style = workbook.createCellStyle();
        style.setFont(font);
        style.setAlignment(horizontalAlignment);
        style.setVerticalAlignment(verticalAlignment);
        return style;
    }

    public static XSSFCellStyle setBorder(XSSFCellStyle cellStyle, BorderStyle bottom, BorderStyle top, BorderStyle left, BorderStyle right) {
        cellStyle.setBorderBottom(bottom);
        cellStyle.setBorderTop(top);
        cellStyle.setBorderLeft(left);
        cellStyle.setBorderRight(right);
        return cellStyle;
    }

    public static Cell createCellString(XSSFRow row, int columnIndex, XSSFCellStyle cellStyle, String cellValue) {
        Cell cell = row.createCell(columnIndex);
        cell.setCellStyle(cellStyle);
        cell.setCellValue(cellValue);
        return cell;
    }

    public static Cell createCellDouble(XSSFRow row, int columnIndex, XSSFCellStyle cellStyle, double cellValue) {
        Cell cell = row.createCell(columnIndex);
        cell.setCellStyle(cellStyle);
        cell.setCellValue(cellValue);
        return cell;
    }

    public static Cell createCellInteger(XSSFRow row, XSSFCellStyle cellStyle, int cellValue, int column) {
        Cell cell = row.createCell(column);
        cell.setCellStyle(cellStyle);
        cell.setCellValue(cellValue);
        return cell;
    }

    public static XSSFCellStyle createNumericStyle(XSSFWorkbook workbook, Font font, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, String styleFormat) {
        XSSFCellStyle style = workbook.createCellStyle();
        style.setFont(font);
        style.setAlignment(horizontalAlignment);
        style.setVerticalAlignment(verticalAlignment);
        DataFormat format = workbook.createDataFormat();
        style.setDataFormat(format.getFormat(styleFormat));
        return style;
    }
}
