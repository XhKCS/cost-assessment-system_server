package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.mapper.ProjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectBiz {
    @Autowired
    private ProjectMapper mapper;

    public void setMapper(ProjectMapper mapper) {
        this.mapper = mapper;
    }

    public boolean createProject(Project project) {
        return mapper.insertProject(project) > 0;
    }

    public Project getProjectById(int projectId) {
        return mapper.selectProjectById(projectId);
    }

    public Project getProjectByName(String projectName) {
        return mapper.selectProjectByName(projectName);
    }

    public List<Project> getProjectsByCompany(String belongCompany) {
        return mapper.selectProjectsByCompany(belongCompany);
    }

    public List<Project> getProjectsByEvaluator(String evaluatorName) {
        return mapper.selectProjectsByEvaluator(evaluatorName);
    }

    public List<Project> getAllProjects() {
        return mapper.selectAllProjects();
    }

    public boolean deleteById(int projectId) {
        return mapper.deleteById(projectId) > 0;
    }

    public boolean updateBasicInfo(Project updatedProject) {
        return mapper.updateBasicInfo(updatedProject) > 0;
    }

    public boolean updateFpEvaluation(Project updatedProject) {
        return mapper.updateFpEvaluation(updatedProject) > 0;
    }

    public boolean updateComprehensiveCostEvaluation(Project updatedProject) {
        return mapper.updateComprehensiveCostEvaluation(updatedProject) > 0;
    }

    public boolean commitBasicInfo(int projectId) {
        return mapper.commitBasicInfo(projectId) > 0;
    }

    public boolean commitFpEvaluation(int projectId) {
        return mapper.commitFpEvaluation(projectId) > 0;
    }

    public boolean commitComprehensiveCostEvaluation(int projectId) {
        return mapper.commitComprehensiveCostEvaluation(projectId) > 0;
    }
}
