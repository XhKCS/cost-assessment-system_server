package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.FpAfBiz;
import com.neusoft.costAssessmentSystem_server.biz.ProjectBiz;
import com.neusoft.costAssessmentSystem_server.entity.FpAfDetail;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fpAf")
public class FpAfController {
    @Autowired
    private FpAfBiz fpAFBiz;

    @Autowired
    private ProjectBiz projectBiz;

    // 由于与Project是一对一关系，所以插入和更新可以用同一个函数
    @RequestMapping("/createOrUpdate")
    public Map<String, Object> createOrUpdate(@RequestBody Map<String,Object> request, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        int belongProjectId = (int) request.get("belongProjectId");
        int methodType = (int) request.get("methodType");
        String gscValues = (String) request.get("gscValues"); //GSC权值，14个数字拼接成的长度为14的字符串
        double sf = Double.parseDouble(request.get("sf").toString());

        Project belongProject = projectBiz.getProjectById(belongProjectId);
        if (belongProject == null) {
            response.put("isOk", false);
            response.put("msg", "不存在该projectId的项目");
            return response;
        }
        if (methodType != 1 && methodType != 2) {
            response.put("isOk", false);
            response.put("msg", "methodType参数有误，应为1或2");
            return response;
        }
        if (belongProject.getState() == 4) {
            response.put("isOk", false);
            response.put("msg", "该项目已不能修改功能点评估");
            return response;
        }

        FpAfDetail fpAFDetail = fpAFBiz.getFpAFByProjectId(belongProjectId);
        if (fpAFDetail == null) {
            // 需要插入
            FpAfDetail newFpAF = new FpAfDetail(belongProjectId, methodType, gscValues, sf);
            boolean isOk = fpAFBiz.addFpAF(newFpAF);
            if (isOk) {
                //更新所属项目的功能点评估
                projectBiz.updateFpEvaluation(belongProject);
                response.put("isOk", true);
                response.put("msg", "添加成功");
            } else {
                response.put("isOk", false);
                response.put("msg", "添加失败");
            }
        }
        else {
            // 需要更新
            FpAfDetail updatedFpAF = new FpAfDetail(belongProjectId, methodType, gscValues, sf);
            boolean isOk = fpAFBiz.updateFpAF(updatedFpAF);
            if (isOk) {
                //更新所属项目的功能点评估
                projectBiz.updateFpEvaluation(belongProject);
                response.put("isOk", true);
                response.put("msg", "更新成功");
            } else {
                response.put("isOk", false);
                response.put("msg", "更新失败");
            }
        }

        httpServletRequest.getSession().setAttribute("project", projectBiz.getProjectById(belongProjectId));
        return response;
    }

    @RequestMapping("/getByProjectId")
    public Map<String, Object> getByProjectId(@RequestBody Map<String,Object> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        FpAfDetail fpAFDetail = fpAFBiz.getFpAFByProjectId(projectId);
        if (fpAFDetail != null) {
            response.put("fpAf", fpAFDetail);
            response.put("msg", "查询成功");
        } else {
            response.put("fpAf", null);
            response.put("msg", "查询失败");
        }
        return response;
    }
}
