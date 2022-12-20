package com.example.drools.service;

public class LinelossStart {


    private ReadExcel readExcel = new ReadExcel();


    private DroolsChargingPileFault droolsChargingPileFault = new DroolsChargingPileFault();

    public void start(String task_id) throws Exception {
        try {
            readExcel.setTask_id(task_id);
            droolsChargingPileFault.setTask_id(task_id);
            readExcel.start();
            droolsChargingPileFault.start();
        }
        catch (Exception e){
            e.printStackTrace();
            throw new Exception();
        }
    }

    public static void main(String[] args) throws Exception {
        LinelossStart linelossStart = new LinelossStart();
        linelossStart.start("111");
    }
}
