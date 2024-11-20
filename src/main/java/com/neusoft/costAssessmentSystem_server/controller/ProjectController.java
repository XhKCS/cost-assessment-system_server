package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.CompanyBiz;
import com.neusoft.costAssessmentSystem_server.biz.ProjectBiz;
import com.neusoft.costAssessmentSystem_server.biz.UserBiz;
import com.neusoft.costAssessmentSystem_server.entity.Company;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.entity.Risk;
import com.neusoft.costAssessmentSystem_server.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/project")
public class ProjectController {
    @Autowired
    private ProjectBiz projectBiz;

    @Autowired
    private UserBiz userBiz;

    @Autowired
    private CompanyBiz companyBiz;

    @RequestMapping("/create")
    public Map<String, Object> createProject(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        String projectName = (String) request.get("projectName");
        String evaluatorName = (String) request.get("evaluatorName");
        String functionDescription = (String) request.get("functionDescription");
        if (projectName.isEmpty() || evaluatorName.isEmpty()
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
        User evaluator = userBiz.getUserByName(evaluatorName);
        if (evaluator == null || evaluator.getUserType()!=2) {
            response.put("isOk", false);
            response.put("msg", "不存在该名称的评估师");
            return response;
        }
        String belongCompany = evaluator.getBelongCompany();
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

    @RequestMapping("/listAll")
    public Map<String, Object> listAll() {
        Map<String, Object> response = new HashMap<>();
        List<Project> projectList = projectBiz.getAllProjects();
        response.put("projectList", projectList);
        response.put("msg", "查询成功");

        return response;
    }

    @RequestMapping("/listByCompany")
    public Map<String, Object> listProjectsByCompany(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        String belongCompany = request.get("belongCompany");
        List<Project> projectList = projectBiz.getProjectsByCompany(belongCompany);
        if (projectList != null && !projectList.isEmpty()) {
            response.put("projectList", projectList);
            response.put("msg", "查询成功");
        } else {
            response.put("projectList", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/listByEvaluator")
    public Map<String, Object> listProjectsByEvaluator(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        String evaluatorName = request.get("evaluatorName");
        List<Project> projectList = projectBiz.getProjectsByEvaluator(evaluatorName);
        if (projectList != null && !projectList.isEmpty()) {
            response.put("projectList", projectList);
            response.put("msg", "查询成功");
        } else {
            response.put("projectList", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/getById")
    public Map<String, Object> getProjectById(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        Project project = projectBiz.getProjectById(projectId);
        if (project != null ) {
            response.put("project", project);
            response.put("msg", "查询成功");
        } else {
            response.put("project", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/updateBasicInfo")
    public Map<String, Object> getProjectById(@RequestBody Project updatedProject) {
        Map<String, Object> response = new HashMap<>();
        if (updatedProject.getProjectName().isEmpty() || updatedProject.getEvaluatorName().isEmpty()
                || updatedProject.getFunctionDescription().isEmpty()) {
            response.put("isOk", false);
            response.put("msg", "不能更改为空白输入");
            return response;
        }
        Project checkProject = projectBiz.getProjectByName(updatedProject.getProjectName());
        if (checkProject != null && checkProject.getProjectId()!=updatedProject.getProjectId()) {
            response.put("isOk", false);
            response.put("msg", "该项目名称已存在，修改失败");
            return response;
        }
        boolean isOk = projectBiz.updateBasicInfo(updatedProject);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "修改成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "修改失败");
        }
        return response;
    }

    @RequestMapping("/commitBasicInfo")
    public Map<String, Object> commitBasicInfo(@RequestBody Project committedProject) {
        Map<String, Object> response = new HashMap<>();
        if (committedProject.getState() != 1) {
            response.put("isOk", false);
            response.put("msg", "该项目不能重复提交基本信息");
            return response;
        }
        boolean isOk = projectBiz.commitBasicInfo(committedProject.getProjectId());
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "修改成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "修改失败");
        }
        return response;
    }

    // risk
    @RequestMapping("/allRisk")
    public Map<String, Object> allRisk() {
        Map<String, Object> response = new HashMap<>();
//        String riskName = request.get("riskName");
        List<Risk> riskList = projectBiz.getAllRisk();
        if (riskList != null && !riskList.isEmpty()) {
            response.put("riskList", riskList);
            response.put("msg", "查询成功");
        } else {
            response.put("riskList", null);
            response.put("msg", "查询失败");
        }
        return response;
    }
    @RequestMapping("/newRisk")
    public Map<String, Object> createRisk(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = Integer.parseInt(request.get("projectId"));
        int riskId = Integer.parseInt(request.get("riskId"));
        String riskName = request.get("riskName");
        String riskDescription = request.get("riskDescription");
        int riskNum = Integer.parseInt(request.get("riskNum"));
//        if (projectId != 0 || riskId != 0 || riskName.isEmpty()
//                || riskDescription.isEmpty() || riskNum != 0 ) {
//            response.put("isOk", false);
//            response.put("msg", "不能存在空白输入");
//            return response;
//        }
//        Risk checkRisk = projectBiz.getRiskByName(riskName);
//        if (checkRisk != null) {
//            response.put("isOk", false);
//            response.put("msg", "该风险名称已存在");
//            return response;
//        }
        Risk newRisk = new Risk(projectId, riskId, riskName, riskDescription, riskNum);
        boolean isOk = projectBiz.createRisk(newRisk);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "风险添加成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "风险添加失败");
        }
        return response;
    }

    @RequestMapping("/getRiskByName")
    public Map<String, Object> getRiskByName(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        String riskName = request.get("riskName");
        Risk risk = projectBiz.getRiskByName(riskName);
        if (risk != null) {
            response.put("risk", risk);
            response.put("msg", "查询成功");
        } else {
            response.put("risk", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/getRiskByProjectId")
    public Map<String, Object> getRiskByProjectId(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = Integer.parseInt(request.get("projectId"));
        List<Risk> riskList = projectBiz.getRiskByProjectId(projectId);
        if (riskList != null && !riskList.isEmpty()) {
            response.put("riskList", riskList);
            response.put("msg", "查询成功");
        } else {
            response.put("risk", null);
            response.put("msg", "查询失败");
        }
        return response;
    }
    @RequestMapping("/deleteRisk")
    public Map<String, Object> deleteRisk(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        int riskId = Integer.parseInt(request.get("riskId"));
        boolean isOk = projectBiz.deleteRisk(riskId);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "风险删除成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "风险删除失败");
        }
        return response;
    }

    @RequestMapping("/inputRSK")
    public Map<String, Object> inputRSK(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = Integer.parseInt(request.get("projectId"));
        double rsk =  Double.parseDouble(request.get("rsk"));
        boolean isOk = projectBiz.updateRSK(projectId, rsk);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "RSK添加成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "RSK添加失败");
        }
        return response;
    }
}
