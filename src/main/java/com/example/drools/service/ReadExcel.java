package com.example.drools.service;

import com.example.drools.config.Config;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ReadExcel {

    private static final String base_path = System.getProperty("user.dir");

    private String task_id;

    public void setTask_id(String task_id){
        this.task_id = task_id;
    }

    public void start() throws IOException{
        //创建字符输出流
        String nt_path = Config.nt_path;
        String xlsx_path = Config.xlsx_path + task_id + ".xlsx";
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(nt_path));
        //创建工作簿
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook(new FileInputStream(xlsx_path));

        //创建工作表
        XSSFSheet sheet1 = xssfWorkbook.getSheetAt(0);
        readExcel(sheet1,bos,"充电桩编号",3,7);
        readExcel(sheet1,bos,"电表总起值",3,38);
        readExcel(sheet1,bos,"电表总止值",3,39);
        readExcel(sheet1,bos,"开始时间",3,18);
        readExcel(sheet1,bos,"结束时间",3,19);
        readExcel(sheet1,bos,"交易电量",3,11);
        bos.close();
    }

    //读工作表内容并写入字符输出流
    public static void readExcel(XSSFSheet sheet,BufferedOutputStream bos,String dataName,int dataCol1,int dataCol2) throws IOException {
        //获取工作表行数
        int maxRow = sheet.getLastRowNum();
        for(int i = 1; i <= maxRow; i++){
            //取需要的数据
             if(dataCol2 ==7){
                String kw1 = sheet.getRow(i).getCell(dataCol1).getStringCellValue();
                String kw2 = sheet.getRow(i).getCell(dataCol2).getStringCellValue();
                bos.write((kw1.trim() + " " + dataName + " " + kw2.trim() + "\n").getBytes());
                //System.out.println(kw1);
                //System.out.println(kw2);
            }
            if (dataCol2 ==11 || dataCol2==38 || dataCol2==39) {
                String kw1 = sheet.getRow(i).getCell(dataCol1).getStringCellValue();
                double kw2 = sheet.getRow(i).getCell(dataCol2).getNumericCellValue();
                bos.write((kw1.trim()+ " " + dataName + " " + kw2 + "\n").getBytes());
                //System.out.println(kw1);
                //System.out.println(kw2);
            }
            //转换时间的格式
            if(dataCol2 ==18 || dataCol2 ==19) {
                String kw1 = sheet.getRow(i).getCell(dataCol1).getStringCellValue();
                String kw2 = sheet.getRow(i).getCell(dataCol2).getStringCellValue();
                String kw3 =kw2.replace(" ", "_");
                bos.write((kw1.trim() + " " + dataName + " " + kw3.trim() + "\n").getBytes());
            }
        }
    }
}