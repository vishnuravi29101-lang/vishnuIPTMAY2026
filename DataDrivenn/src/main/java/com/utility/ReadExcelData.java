package com.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;

public class ReadExcelData {

    public  static String readParticularData( int rowVal,int clmnVal){
        String data = null;
        try{
            File file = new File("D:\\Vishnupriya\\Automationtesting\\excel file datadriven\\DataDriven_IPT.xlsx");
            Workbook book = new XSSFWorkbook(file);

            Sheet sheet = book. getSheet("Sheet1");

            Row row = sheet.getRow(rowVal);

            Cell cell = row. getCell(clmnVal);

//            String data = cell.getStringCellValue();
//            System.out.println(data);

            //dataformatter------> convert all cell value into string datatype

            DataFormatter dataFormat = new DataFormatter();
            data = dataFormat.formatCellValue(cell);

        }catch (Exception e){
            e.printStackTrace();
        }
        return data;
    }

    public static void getAllData(){
        try {
            File file = new File("D:\\Vishnupriya\\Automationtesting\\excel file datadriven\\DataDriven_IPT.xlsx");
            Workbook book = new XSSFWorkbook(file);
            Sheet sheet = book.getSheet("Sheet1");

            int lastRowNum = sheet.getLastRowNum();
            System.out.println("No Of Rows:" + lastRowNum);

            short lastcolumnNum = sheet.getRow(0).getLastCellNum();
            System.out.println("No Of Column :" + lastcolumnNum);

            for(int rows= 1; rows<=lastRowNum; rows++){
                Row row = sheet.getRow(rows);

                for(int column= 0; column<lastcolumnNum; column++){
                    Cell cell = row.getCell(column);
                    DataFormatter dataFormat = new DataFormatter();
                    String data = dataFormat.formatCellValue(cell);
                    System.out.println(data);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    public static void main (String[] args){
//        getAllData();
//    }
}


