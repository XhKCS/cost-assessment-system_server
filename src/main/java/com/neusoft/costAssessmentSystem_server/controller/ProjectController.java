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

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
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

    // 选择已进入综合造价评估阶段的项目
    @RequestMapping("/listByEvaluator2")
    public Map<String, Object> listProjectsByEvaluator2(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        String evaluatorName = request.get("evaluatorName");
        List<Project> projectList = projectBiz.getProjectsByEvaluator2(evaluatorName);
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
    public Map<String, Object> updateBasicInfo(@RequestBody Project updatedProject) {
        Map<String, Object> response = new HashMap<>();
        if (updatedProject.getProjectName().isEmpty() || updatedProject.getEvaluatorName().isEmpty()
                || updatedProject.getFunctionDescription().isEmpty()) {
            response.put("isOk", false);
            response.put("msg", "不能更改为空白输入");
            return response;
        }
        if (updatedProject.getState() != 1) {
            response.put("isOk", false);
            response.put("msg", "该项目已正式分配给评估师，不能再修改基本信息");
            return response;
        }
        Project checkProject = projectBiz.getProjectByName(updatedProject.getProjectName());
        if (checkProject != null && checkProject.getProjectId()!=updatedProject.getProjectId()) {
            response.put("isOk", false);
            response.put("msg", "该项目名称已存在，修改失败");
            return response;
        }
        User checkEvaluator = userBiz.getUserByName(updatedProject.getEvaluatorName());
        if (checkEvaluator == null || !checkEvaluator.getBelongCompany().equals(updatedProject.getBelongCompany())
                || checkEvaluator.getUserType()!=2) {
            response.put("isOk", false);
            response.put("msg", "本公司不存在该名称的评估师");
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
    public Map<String, Object> commitBasicInfo(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        Project committedProject = projectBiz.getProjectById(projectId);
        if (committedProject.getState() != 1) {
            response.put("isOk", false);
            response.put("msg", "该项目不能重复提交基本信息");
            return response;
        }
        boolean isOk = projectBiz.commitBasicInfo(committedProject.getProjectId());
        if (committedProject.getProjectName().isEmpty() || committedProject.getFunctionDescription().isEmpty()
                || committedProject.getEvaluatorName().isEmpty()) {
            response.put("isOk", false);
            response.put("msg", "请先确认项目基本信息完善，再进行提交");
            return response;
        }
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "项目基本信息提交成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "项目基本信息提交失败");
        }
        return response;
    }

    @RequestMapping("/commitFpEvaluation")
    public Map<String, Object> commitFpEvaluation(@RequestBody Map<String, Object> request, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        Project committedProject = projectBiz.getProjectById(projectId);
        if (committedProject.getState() != 2) {
            response.put("isOk", false);
            response.put("msg", "该项目暂未提交基本信息，或已提交功能点评估");
            return response;
        }
        if (committedProject.getDfp()==0 || committedProject.getUfp()==0 || committedProject.getFpAf()==0) {
            response.put("isOk", false);
            response.put("msg", "请先完成功能点评估，再进行提交");
            return response;
        }
        boolean isOk = projectBiz.commitFpEvaluation(committedProject.getProjectId());
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "项目功能点评估提交成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "项目功能点评估提交失败");
        }
//        committedProject = projectBiz.getProjectById(committedProject.getProjectId());
//        httpServletRequest.getSession().setAttribute("project", committedProject);
        return response;
    }

    @RequestMapping("/commitCostEvaluation")
    public Map<String, Object> commitCostEvaluation(@RequestBody Map<String, Object> request, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        Project committedProject = projectBiz.getProjectById(projectId);
        if (committedProject.getState() != 3) {
            response.put("isOk", false);
            response.put("msg", "该项目暂未提交功能点评估，或已提交成本评估");
            return response;
        }
        if (committedProject.getEsdc()==0 || committedProject.getAe()==0 || committedProject.getRsk()==0 ||
                committedProject.getQualityFactor()==0 || committedProject.getDnc()==0) {
            response.put("isOk", false);
            response.put("msg", "请先完成项目成本评估，再进行提交");
            return response;
        }
        boolean isOk = projectBiz.commitFpEvaluation(committedProject.getProjectId());
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "项目成本评估提交成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "项目成本评估提交失败");
        }
//        committedProject = projectBiz.getProjectById(committedProject.getProjectId());
//        httpServletRequest.getSession().setAttribute("project", committedProject);
        return response;
    }

    // 评估师选中某一个待评估的项目后，需要先在session中保存该项目，在跳转至功能点评估页面，在功能点评估页正确地获取当前项目
    @RequestMapping("/saveSession")
    public Map<String, Object> saveCurrentProject(@RequestBody Map<String, Object> request, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        Project project = projectBiz.getProjectById(projectId);
        httpServletRequest.getSession().setAttribute("project", project);
        HttpSession session = httpServletRequest.getSession();
        System.out.println(session.getId());
        System.out.println("保存成功！！");
        System.out.println(session.getAttribute("project"));
        response.put("isOk", true);
        return response;
    }

    // 评估师从session中获取当前正在评估的项目
    @RequestMapping("/load")
    public Map<String, Object> loadProject(HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        HttpSession session = httpServletRequest.getSession();
        System.out.println(session.getId());
        System.out.println(session.getAttribute("project"));
        if (session.getAttribute("project") != null) {
            Project project = (Project) session.getAttribute("project");
            response.put("project", project);
        } else {
            response.put("project", null);
        }
        return response;
    }

    @RequestMapping("/deleteById")
    public Map<String, Object> deleteProjectById(@RequestBody Map<String, Object> request) {
        // 注意只有在project的state为1时，企业管理员才能删除项目
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        Project project = projectBiz.getProjectById(projectId);
        if (project != null) {
            if (project.getState() != 1) {
                response.put("isOk", false);
                response.put("msg", "该项目已正式分配给评估师，不能删除");
                return response;
            }
        }

        boolean isOk = projectBiz.deleteById(projectId);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "删除成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "删除失败");
        }
        return response;
    }

    @RequestMapping("/qualityFactor")
    public Map<String, Object> qualityFactor(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        double qualityFactor = Double.valueOf((String) request.get("qualityFactor"));
        projectBiz.modifyQualityFactor(qualityFactor, projectId);
        response.put("isOk", true);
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

    @RequestMapping("/updateRisk")
    public Map<String, Object> updateRisk(@RequestBody Map<String,String> request) {
        Map<String, Object> response = new HashMap<>();
        int riskId = Integer.parseInt(request.get("riskId"));
        String riskName = request.get("riskName");
        String riskDescription = request.get("riskDescription");
        int riskNum = Integer.parseInt(request.get("riskNum"));
        boolean isOk = projectBiz.updateRisk(riskId, riskName, riskDescription, riskNum);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "Risk更新成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "Risk更新失败");
        }
        return response;
    }
}
