package com.neusoft.costAssessmentSystem_server.biz;


import com.neusoft.costAssessmentSystem_server.entity.CostRequest;
import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.mapper.CityMapper;
import com.neusoft.costAssessmentSystem_server.mapper.ProjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CostBiz {

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private CityMapper cityMapper;


    public double calculateESDC(CostRequest request) {


        Project project=projectMapper.selectProjectByName(request.getProjectName());
        if (project == null) {
            throw new IllegalArgumentException("项目不存在");
        }
        double personMonthRate = cityMapper.findRateByCity(request.getCity());
        System.out.println(personMonthRate);
        double ae = project.getAe();
        double rsk = project.getRsk();
        double qualityFactor = project.getQualityFactor();
        double dnc = request.getDnc();
        double esdc = (ae * personMonthRate + dnc) * rsk * qualityFactor;

        // 保存结果到数据库
        project.setPersonMonthRate(personMonthRate);
        project.setDnc(dnc);
        project.setEsdc(esdc);
        projectMapper.updateProjectByProjectName(project);


        return esdc;
    }
}
