package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.FunctionBiz;
import com.neusoft.costAssessmentSystem_server.biz.ProjectBiz;
import com.neusoft.costAssessmentSystem_server.entity.AtomicFunction;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.Console;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/function")
public class FunctionController {
    @Autowired
    private FunctionBiz functionBiz;

    @Autowired
    private ProjectBiz projectBiz;

    @RequestMapping("/add")
    public Map<String, Object> addFunction(@RequestBody Map<String,Object> request, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        System.out.println(request);
        String functionName = (String) request.get("functionName");
        int belongProjectId = (int) request.get("belongProjectId");
        String functionType = (String) request.get("functionType");
        String complexity = (String) request.get("complexity");
//        System.out.println(request.toString());
//        System.out.println(complexity);

        if (functionName.isEmpty() || functionType.isEmpty() || complexity.isEmpty()) {
            response.put("isOk", false);
            response.put("msg", "不能存在空白输入");
            return response;
        }

        Project belongProject = projectBiz.getProjectById(belongProjectId);
        if (belongProject == null) {
            response.put("isOk", false);
            response.put("msg", "传入的projectId不存在");
            return response;
        }
        if (belongProject.getState() == 4) {
            response.put("isOk", false);
            response.put("msg", "该项目已不能修改功能点评估");
            return response;
        }
        // 记得判断重名
        AtomicFunction checkFunction = functionBiz.getFunctionByName(functionName, belongProjectId);
        if (checkFunction != null) {
            response.put("isOk", false);
            response.put("msg", "该功能名称已存在，请更换功能名称");
            return response;
        }
        AtomicFunction newFunction = new AtomicFunction(functionName, belongProjectId, functionType, complexity);
        boolean isOk = functionBiz.addFunction(newFunction);
        if (isOk) {
            //更新所属项目的功能点评估
            projectBiz.updateFpEvaluation(belongProject);
            response.put("isOk", true);
            response.put("msg", "功能添加成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "功能添加失败");
        }

        httpServletRequest.getSession().setAttribute("project", projectBiz.getProjectById(belongProjectId));

        return response;
    }

    @RequestMapping("/listByProjectId")
    public Map<String, Object> listByProjectId(@RequestBody Map<String,Object> request) {
        Map<String, Object> response = new HashMap<>();
        int projectId = (int) request.get("projectId");
        List<AtomicFunction> functionList = functionBiz.getFunctionsByProjectId(projectId);
        if (functionList != null && !functionList.isEmpty()) {
            response.put("functionList", functionList);
            response.put("msg", "查询成功");
        } else {
            response.put("functionList", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/getById")
    public Map<String, Object> getFunctionById(@RequestBody Map<String,Object> request) {
        Map<String, Object> response = new HashMap<>();
        int functionId = (int) request.get("functionId");
        AtomicFunction function = functionBiz.getFunctionById(functionId);
        if (function != null) {
            response.put("function", function);
            response.put("msg", "查询成功");
        } else {
            response.put("function", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/getByName")
    public Map<String, Object> getFunctionByName(@RequestBody Map<String,Object> request, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        String functionName = (String) request.get("functionName");
        int projectId = (int) request.get("projectId");
        AtomicFunction function = functionBiz.getFunctionByName(functionName, projectId);
        if (function != null) {
            response.put("function", function);
            response.put("msg", "查询成功");
        } else {
            response.put("function", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/delete")
    public Map<String, Object> deleteFunctionById(@RequestBody AtomicFunction atomicFunction, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        Project belongProject = projectBiz.getProjectById(atomicFunction.getBelongProjectId());
        if (belongProject.getState() == 4) {
            response.put("isOk", false);
            response.put("msg", "该项目已不能修改功能点评估");
            return response;
        }
        boolean isOk = functionBiz.deleteFunctionById(atomicFunction.getFunctionId());
        if (isOk) {
            //更新所属项目的功能点评估
            projectBiz.updateFpEvaluation(belongProject);
            response.put("isOk", true);
            response.put("msg", "删除成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "删除失败");
        }

        httpServletRequest.getSession().setAttribute("project", belongProject);
        return response;
    }


    // 注意参数直接传List<AtomicFunction>
    @RequestMapping("/batchDelete")
    public Map<String, Object> batchDeleteFunctions(@RequestBody List<AtomicFunction> functionList, HttpServletRequest httpServletRequest) throws Exception {
        // 注意，只有同一个项目中的功能点才能批量删除
        Map<String, Object> response = new HashMap<>();
//        System.out.println(functionList.getClass());
//        System.out.println(functionList.get(0).getClass());
        int failCount = 0;
        Project belongProject = projectBiz.getProjectById(functionList.get(0).getBelongProjectId());
        if (belongProject.getState() == 4) {
            response.put("isOk", false);
            response.put("msg", "该项目已不能修改功能点评估");
            return response;
        }
        for (AtomicFunction func : functionList) {
            boolean isOk = functionBiz.deleteFunctionById(func.getFunctionId());
            if (!isOk) {
                failCount++;
            }
        }
        //更新所属项目的功能点评估
        projectBiz.updateFpEvaluation(belongProject);
        if (failCount > 0) {
            response.put("failCount", failCount);
            response.put("msg", "存在部分删除失败");
        } else {
            response.put("failCount", 0);
            response.put("msg", "全部删除成功");
        }

        httpServletRequest.getSession().setAttribute("project", belongProject);
        return response;
    }

    @RequestMapping("/update")
    public Map<String, Object> updateFunctions(@RequestBody AtomicFunction updatedFunction, HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        Project belongProject = projectBiz.getProjectById(updatedFunction.getBelongProjectId());
        if (belongProject.getState() == 4) {
            response.put("isOk", false);
            response.put("msg", "该项目已不能修改功能点评估");
            return response;
        }
        AtomicFunction checkFunction = functionBiz.getFunctionByName(updatedFunction.getFunctionName(), updatedFunction.getBelongProjectId());
        if (checkFunction != null && checkFunction.getFunctionId()!=updatedFunction.getFunctionId()) {
            response.put("isOk", false);
            response.put("msg", "该功能名称已存在，更新失败");
            return response;
        }
        boolean isOk = functionBiz.updateFunction(updatedFunction);
        if (isOk) {
            //更新所属项目的功能点评估
            projectBiz.updateFpEvaluation(belongProject);
            response.put("isOk", true);
            response.put("msg", "更新成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "更新失败");
        }

        httpServletRequest.getSession().setAttribute("project", projectBiz.getProjectById(updatedFunction.getBelongProjectId()));
        return response;
    }

}
