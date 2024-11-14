package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.ProjectBiz;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/project")
public class ProjectController {
    @Autowired
    private ProjectBiz projectBiz;

    @RequestMapping("/create")
    public Map<String, Object> createProject(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        String projectName = (String) request.get("projectName");
        String belongCompany = (String) request.get("belongCompany");
        String evaluatorName = (String) request.get("evaluatorName");
        String functionDescription = (String) request.get("functionDescription");
        if (projectName.isEmpty() || belongCompany.isEmpty() || evaluatorName.isEmpty()
         || functionDescription.isEmpty()) {
            response.put("isOk", false);
            response.put("msg", "不能存在空白输入");
            return response;
        }
        Project checkProject = projectBiz.getProjectByName(projectName);
        if (checkProject != null) {
            response.put("isOk", false);
            response.put("msg", "该项目名称已存在");
            return response;
        }
        Project newProject = new Project(projectName, belongCompany, evaluatorName, functionDescription);
        boolean isOk = projectBiz.createProject(newProject);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "项目添加成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "项目添加失败");
        }
        return response;
    }


}
