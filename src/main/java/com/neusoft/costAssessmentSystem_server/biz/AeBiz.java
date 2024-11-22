package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.Ae;
import com.neusoft.costAssessmentSystem_server.mapper.AeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AeBiz {
    @Autowired
    private AeMapper aeMapper;

    public boolean addAe(Ae ae){
        return aeMapper.insertAe(ae) > 0;
    }

    public Ae getAeByProjectId(int projectId){
        return aeMapper.selectAeByProjectId(projectId);
    }

    public boolean updateAe(Ae updatedAe) {
        return aeMapper.updateAe(updatedAe) > 0;
    }

}
