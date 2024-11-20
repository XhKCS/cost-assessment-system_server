package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.FpAfDetail;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface FpAfMapper {
    @Insert("insert into t_fpAf values (#{belongProjectId}, #{methodType}, #{gscValues}, #{vaf}, #{sf});")
    int insertFpAf(FpAfDetail fpAfDetail);

    @Select("select * from t_fpAf where belongProjectId=#{projectId};")
    FpAfDetail selectFpAfByProjectId(int projectId);

    // 由于开始评估功能点时对应项目已经不能删除，所以这个也不能删除

    @Update("update t_fpAf set methodType=#{methodType}, gscValues=#{gscValues}, " +
            "vaf=#{vaf}, sf=#{sf} where belongProjectId=#{belongProjectId};")
    int updateFpAf(FpAfDetail updatedFpAf);
}
