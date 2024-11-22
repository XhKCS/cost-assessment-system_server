package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.FpAfDetail;
import com.neusoft.costAssessmentSystem_server.mapper.FpAfMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FpAfBiz {
    @Autowired
    private FpAfMapper fpAFMapper;

    public void setFpAFMapper(FpAfMapper fpAFMapper) {
        this.fpAFMapper = fpAFMapper;
    }

    public boolean addFpAF(FpAfDetail fpAFDetail) {
        // 记得在Controller层更新对应project
        return fpAFMapper.insertFpAf(fpAFDetail) > 0;
    }

    public FpAfDetail getFpAFByProjectId(int projectId) {
        return fpAFMapper.selectFpAfByProjectId(projectId);
    }

    public boolean updateFpAF(FpAfDetail updatedFpAF) {
        // 记得在Controller层更新对应project
        return fpAFMapper.updateFpAf(updatedFpAF) > 0;
    }
}
