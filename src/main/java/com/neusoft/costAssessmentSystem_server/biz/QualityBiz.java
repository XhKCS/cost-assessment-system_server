package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.entity.Quality;
import com.neusoft.costAssessmentSystem_server.mapper.QualityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QualityBiz {
    @Autowired
    private QualityMapper qualityMapper;

    public void modifyAll(Quality quality) {
        qualityMapper.updateAll(quality);
    }

    public Project findProject(Integer projectId) {
        return qualityMapper.findProjectById(projectId);
    }

    public void insert(Quality quality) {
        qualityMapper.insertQuality(quality);
    }

    public void setQualityMapper(QualityMapper qualityMapper) {
        this.qualityMapper = qualityMapper;
    }
}
