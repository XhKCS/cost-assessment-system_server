package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.AeBiz;
import com.neusoft.costAssessmentSystem_server.biz.ProjectBiz;
import com.neusoft.costAssessmentSystem_server.entity.Ae;

import com.neusoft.costAssessmentSystem_server.entity.FpAfDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ae")
public class AeController {
    @Autowired
    private AeBiz aeBiz;

    @Autowired
    private ProjectBiz projectBiz;

    @RequestMapping("/create")
    public Map<String, Object> create(@RequestBody Map<String,Object> request, HttpServletRequest httpServletRequest){
        Map<String, Object> response = new HashMap<>();
        int belongProjectId = (int) request.get("belongProjectId");
        double swf = Double.parseDouble(request.get("swf").toString());
        double rdf = Double.parseDouble(request.get("rdf").toString());

        Ae ae = aeBiz.getAeByProjectId(belongProjectId);
        if (ae == null) {
            // 需要插入
            Ae newAe = new Ae(belongProjectId, swf, rdf);
            boolean isOk = aeBiz.addAe(newAe);
            if (isOk) {
                response.put("isOk", true);
                response.put("msg", "添加成功");
            } else {
                response.put("isOk", false);
                response.put("msg", "添加失败");
            }
        }
        else {
            // 需要更新
            Ae updatedAe = new Ae(belongProjectId, swf, rdf);
            boolean isOk = aeBiz.updateAe(updatedAe);
            if (isOk) {
                response.put("isOk", true);
                response.put("msg", "更新成功");
            } else {
                response.put("isOk", false);
                response.put("msg", "更新失败");
            }
        }
        return response;
    }

    @RequestMapping("/inputAE")
    public Map<String, Object> inputAE(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = Integer.parseInt(request.get("projectId"));
        double ae =  Double.parseDouble(request.get("ae"));
        boolean isOk = projectBiz.updateAE(projectId, ae);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "AE添加成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "AE添加失败");
        }
        return response;
    }
}
