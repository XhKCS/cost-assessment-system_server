package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.AtomicFunction;
import com.neusoft.costAssessmentSystem_server.entity.FpAfDetail;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.mapper.FpAfMapper;
import com.neusoft.costAssessmentSystem_server.entity.Risk;
import com.neusoft.costAssessmentSystem_server.mapper.FunctionMapper;
import com.neusoft.costAssessmentSystem_server.mapper.ProjectMapper;
import com.neusoft.costAssessmentSystem_server.mapper.RiskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectBiz {
    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private FunctionMapper functionMapper;
    @Autowired
    private RiskMapper riskMapper;

    @Autowired
    private FpAfMapper fpAfMapper;


    public boolean createProject(Project project) {
        return projectMapper.insertProject(project) > 0;
    }

    public Project getProjectById(int projectId) {
        return projectMapper.selectProjectById(projectId);
    }

    public Project getProjectByName(String projectName) {
        return projectMapper.selectProjectByName(projectName);
    }

    public List<Project> getProjectsByCompany(String belongCompany) {
        return projectMapper.selectProjectsByCompany(belongCompany);
    }

    public List<Project> getProjectsByEvaluator(String evaluatorName) {
        return projectMapper.selectProjectsByEvaluator(evaluatorName);
    }
    // 选择已进入综合造价评估阶段的项目
    public List<Project> getProjectsByEvaluator2(String evaluatorName) {
        return projectMapper.selectProjectsByEvaluator2(evaluatorName);
    }

    public List<Project> getAllProjects() {
        return projectMapper.selectAllProjects();
    }

    public boolean deleteById(int projectId) {
        return projectMapper.deleteById(projectId) > 0;
    }

    public boolean updateBasicInfo(Project updatedProject) {
        return projectMapper.updateBasicInfo(updatedProject) > 0;
    }

    public boolean updateFpEvaluation(Project updatedProject) {
        List<AtomicFunction> functionList = functionMapper.selectFunctionsByProjectId(updatedProject.getProjectId());
        int ufp = 0;
        for (AtomicFunction func : functionList) {
            ufp += func.getFp();
        }
        updatedProject.setUfp(ufp);
        // 获取该项目对应的fpAfDetail
        FpAfDetail fpAfDetail = fpAfMapper.selectFpAfByProjectId(updatedProject.getProjectId());
        if (fpAfDetail != null) {
            if (fpAfDetail.getMethodType() == 1) {
                updatedProject.setFpAf(fpAfDetail.getVaf());
            } else {
                updatedProject.setFpAf(fpAfDetail.getSf());
            }
        }
        return projectMapper.updateFpEvaluation(updatedProject) > 0;
    }

    public boolean updateComprehensiveCostEvaluation(Project updatedProject) {
        return projectMapper.updateComprehensiveCostEvaluation(updatedProject) > 0;
    }

    public boolean commitBasicInfo(int projectId) {
        return projectMapper.commitBasicInfo(projectId) > 0;
    }

    public boolean commitFpEvaluation(int projectId) {
        return projectMapper.commitFpEvaluation(projectId) > 0;
    }

    public void modifyQualityFactor(double qualityFactor, Integer projectId) {
        projectMapper.updateQualityFactor(qualityFactor, projectId);
    }

    public boolean commitComprehensiveCostEvaluation(int projectId) {
        return projectMapper.commitComprehensiveCostEvaluation(projectId) > 0;
    }

    // risk
    public List<Risk> getAllRisk() {
        return riskMapper.selectAllRisks();
    }
    public boolean createRisk(Risk risk) {
        return riskMapper.insertRisk(risk) > 0;
    }
    public Risk getRiskByName(String riskName) {
        return riskMapper.selectRisksByName(riskName);
    }
    public List<Risk> getRiskByProjectId(int projectId) {
        return riskMapper.selectRiskByProjectId(projectId);
    }
    public boolean deleteRisk(int riskId) {
        return riskMapper.deleteRisk(riskId) > 0;
    }

    public boolean updateRSK(int projectId, double rskValue) {
        return projectMapper.updateRSK(projectId, rskValue) > 0;
    }

    //工作量Ae
    public boolean updateAE(int projectId, double aeValue) {
        return projectMapper.updateAE(projectId, aeValue) > 0;
    }

    public boolean updateRisk(int riskId, String riskName, String riskDescription, int riskNum) {
        return riskMapper.updateRisk(riskId, riskName, riskDescription, riskNum) > 0;
    }
}
