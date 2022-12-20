package com.example.drools.service;

import com.example.drools.config.Config;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;


/**
 * Drools使用教程
 */
@Service
public class DroolsChargingPileFault {
    int n = 0;
    int j1 = 0;
    int j2 = 0;
    int j3 = 0;
    int j4 = 0;
    int j5 = 0;

    private static final String base_path = System.getProperty("user.dir");

    private String task_id;

    public void setTask_id(String task_id){
        this.task_id = task_id;
    }



    public void start() throws IOException, URISyntaxException{
        double tio = System.currentTimeMillis();


        // 获取drools实现的 KieServices 实例
        KieServices ks = KieServices.Factory.get();
        // kieServices默认加载 classpath:META-INF/kmodule.xml 得到 KieContainer
        KieContainer kContainer = ks.getKieClasspathContainer();
        // 通过 kContainer获取 kmodule.xml 中定义的 ksession
        KieSession kSession = kContainer.newKieSession("ks-rules");

        // 读取实例数据
        String nt_path = Config.nt_path;
        BufferedReader dataReader = new BufferedReader(new FileReader(new File(nt_path)));
        String dataLine = null;
        while((dataLine = dataReader.readLine()) != null){
            if(dataLine.isEmpty()) {
                continue;
            }
            else{
                String[] lineArray = dataLine.split(" ");
                //System.out.println(lineArray[1]);
                // 向WorkingMemory插入三元组
                kSession.insert(new Triple(lineArray[0], lineArray[1], lineArray[2]));
                // kSession.insert(lineArray);
            }
        }
        // 输出推理前的三元组及数量
        System.out.println("Triples num before reasoning: " + kSession.getObjects().toArray().length);
        System.out.println("Triples Before Reasoning:");
//        outputTriples(kSession);
        ArrayList<String> triples1=new ArrayList<String>();
        Object[] a =kSession.getObjects().toArray();
        for (Object o:a)
        {
            String r=o.toString();
            triples1.add(r);
            //System.out.println(r);
        }
        long startTime = System.currentTimeMillis();
        System.out.println("Execute...");
        // 使规则引擎执行规则
        int count = kSession.fireAllRules();
        System.out.println(count);
        long endTime = System.currentTimeMillis();
        long runningTime = endTime - startTime;

//        java.util.Iterator<Object> iter1= (Iterator<Object>) kSession.getObjects().iterator();
//        while(iter1.hasNext())
//        {
//            String r=iter1.next().toString();
//            triples1.add(r);
//        }


        // 输出推理后的三元组及数量
        System.out.println("Facts num after reasoning: " + kSession.getObjects().toArray().length);
        System.out.println("Facts After Reasoning:");
        //outputTriples(kSession);

        ArrayList<String> triples2=new ArrayList<String>();
        Object[] b =kSession.getObjects().toArray();
        for (Object o:b)
        {
            String r=o.toString();
            triples2.add(r);
        }



//        java.util.Iterator<Object> iter2= (Iterator<Object>) kSession.getObjects().iterator();
//        while(iter1.hasNext())
//        {
//            String r=iter2.next().toString();
//            b.add(r);
//        }

        // 输出推理时间
        System.out.println("Total time cost: " + runningTime + "ms");
        triples2.removeAll(triples1);
/*
        System.out.println("The number of diagnosed problem is " + triples2.size());

        int n=0;
        for(String s:triples2)
        {
            System.out.println(++n+": "+s);
        }

 */


        //实例化一个set集合
        //遍历数组并存入集合,如果元素已存在则不会重复存入


        Set<String> set = new HashSet<String>();
        for (int i = 0; i < triples2.size(); i++) {
            set.add(triples2.get(i));
        }
        System.out.println("The number of diagnosed problem is " + set.size());
        double toc = System.currentTimeMillis();

        //输出
        this.Output(set);
        //运行时间
        System.out.println("The runningtime is " +(toc-tio)/1000+ "s");

        //保存到txt文件
        this.OutputTxt(set);

        kSession.dispose();
    }

    //统计各故障的次数
    public void Output(Set<String> set){

        for (String s:set) {
            System.out.println(++n+": "+s);
            if(s.contains("5001")) {
                j1++;
            }if(s.contains("5003")){
                j2++;
            }
            if(s.contains("5004")){
                j3++;
            }if(s.contains("5006")) {
                j4++;
            }if(s.contains("5008")){
                j5++;
            }
        }
        System.out.println("5001告警次数为"+j1);
        System.out.println("5003告警次数为"+j2);
        System.out.println("5004告警次数为"+j3);
        System.out.println("5006告警次数为"+j4);
        System.out.println("5008告警次数为"+j5);


    }
    //将结果保存到txt文件中
    //遍历集合，得到每一个字符串数据
    public  void OutputTxt(Set<String> set) throws IOException {
        int i = 0;
        //创建字符缓冲输出流对象
        BufferedWriter bw = null;
        String result_path = Config.result_path + task_id + ".txt";
        bw = new BufferedWriter(new FileWriter(result_path));

        for(String s : set) {
            //调用字符缓冲输出流对象的方法写数据
            if(s.contains("5001")) {
                bw.write(++i+": 充电桩编号: "+s+" 预警规则：(连续两辆不同的车10分钟之内驶离，且该时段产生零电量订单或者短时长（小于1分钟）订单。)");
                bw.newLine();
                bw.flush();
            }if(s.contains("5003")){
                bw.write(++i+": 充电桩编号: "+s+" 预警规则：（直流桩连续2笔订单，平均电流<20A(平均电流=总电量/充电时长/400V)）");
                bw.newLine();
                bw.flush();
            }
            if(s.contains("5004")){
                bw.write(++i+": 充电桩编号: "+s+" 预警规则：（直流桩5天内无订单；交流桩15天内无订单，目前默认为直流桩）");
                bw.newLine();
                bw.flush();
            }if(s.contains("5006")) {
                bw.write(++i+": 充电桩编号: "+s+" 预警规则：（单桩每日订次数大于等于10次，且零电量订单占比（订单电量为0）大于等于40%，且5008的告警记录排除。）");
                bw.newLine();
                bw.flush();
            }if(s.contains("5008")){
                bw.write(++i+": 充电桩编号: "+s+" 预警规则：（单桩每日订次数大于等于10次，且零电量订单占比（订单电量为0）大于等于40%，且5008的告警记录排除。）");
                bw.newLine();
                bw.flush();
            }
                /*bw.write(++i+": "+s);
                bw.newLine();
                bw.flush();*/
        }
        /*
        //调用字符缓冲输出流对象的方法写数据
            bw.write("充电机过温告警次数为"+j1);bw.newLine();
            bw.write("低温关机告警次数为"+j2);bw.newLine();
            bw.write("泄放回路故障次数为"+j3);bw.newLine();
            bw.write("输出欠流异常次数为"+j4);bw.newLine();
            bw.write("输出过流故障次数为"+j5);bw.newLine();
            bw.flush();
        */
    }

}