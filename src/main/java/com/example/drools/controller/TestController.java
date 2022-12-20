package com.example.drools.controller;


import com.example.drools.config.Config;
import com.example.drools.service.LinelossStart;
import com.example.drools.utils.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;

@Service
@RestController
@RequestMapping("/Inference")
public class TestController {


    @PostMapping("/begin")
    public AjaxResult begin(@RequestBody Map params) {
        String task_id = (String) params.get("task_id");
        try{
            File file = new File(Config.xlsx_path + task_id + ".xlsx");
            if (!(file.exists())){
                return AjaxResult.error(String.format("[Inference] task_id [%s] no upload file!", task_id));
            }
            LinelossStart linelossStart = new LinelossStart();
            linelossStart.start(task_id);
            return AjaxResult.success(String.format("[Inference] task_id [%s] is beginning!", task_id));
        }
        catch (Exception e){
            StringWriter sw = new StringWriter();
            e.printStackTrace(new PrintWriter(sw, true));
            String str = sw.toString();
            return AjaxResult.error(str);
        }
    }
}
