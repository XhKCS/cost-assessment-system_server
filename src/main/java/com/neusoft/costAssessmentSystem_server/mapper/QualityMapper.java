package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.Project;
import com.neusoft.costAssessmentSystem_server.entity.Quality;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface QualityMapper {
    @Update("update t_quality set completion=#{completion},performance=#{performance},security=#{security},maintainability=#{maintainability},qualityFactor=#{qualityFactor} where projectId=#{projectId}")
    void updateAll(Quality quality);

    @Select("select * from t_quality where projectId=#{projectId}")
    Project findProjectById(Integer projectId);

    @Insert("insert into t_quality values (#{projectId}, #{completion}, #{performance}, #{security}, #{maintainability}, #{qualityFactor})")
    void insertQuality(Quality quality);
}
