package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.entity.Risk;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RiskMapper {
    @Insert("insert into t_risk values (#{projectId}, #{riskId}, #{riskName}, #{riskDescription}, #{riskNum})")
    int insertRisk(Risk risk);
    @Select("select * from t_risk")
    List<Risk> selectAllRisks();
    @Select("select * from t_risk where riskName=#{riskName}")
    Risk selectRisksByName(String riskName);
    @Select("select * from t_risk where projectId=#{projectId}")
    List<Risk> selectRiskByProjectId(int projectId);
    @Delete("delete from t_risk where riskId=#{riskId}")
    int deleteRisk(int riskId);
    @Update("update t_risk SET riskName=#{riskName}, riskDescription=#{riskDescription}, riskNum=#{riskNum} where riskId=#{riskId}")
    int updateRisk(@Param("riskId") int riskId, @Param("riskName") String riskName, @Param("riskDescription") String riskDescription, @Param("riskNum") int riskNum);

}
