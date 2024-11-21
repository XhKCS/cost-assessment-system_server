package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.QualityBiz;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.entity.Quality;
import io.swagger.v3.oas.annotations.Parameter;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/quality")
public class QualityController {
    @Autowired
    private QualityBiz qualityBiz;

    @RequestMapping("/assessment")
    public Map QualityAssessment(Quality quality) {
        qualityBiz.modifyAll(quality);
        Map map = new HashMap();
        map.put("isOk",true);
        map.put("msg","评估成功！");
        return map;
    }

    @RequestMapping("/find")
    public Map find(@RequestBody Map<String, Object> request) {
        int projectId = (int) request.get("projectId");
        System.out.println(projectId);
        Project pro = qualityBiz.findProject(projectId);
        Map map = new HashMap();
        if(pro != null) {
            map.put("isOk",true);

        } else {
            map.put("isOk",false);
        }
        return map;
    }

    @RequestMapping("/insert")
    public Map ins(Quality quality) {
        qualityBiz.insert(quality);
        Map map = new HashMap();
        map.put("isOk",true);
        return map;
    }
}
