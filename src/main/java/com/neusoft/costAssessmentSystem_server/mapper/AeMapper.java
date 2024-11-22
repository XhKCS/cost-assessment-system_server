package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.Ae;
import com.neusoft.costAssessmentSystem_server.entity.FpAfDetail;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AeMapper {
    @Insert("insert into t_ae values (#{belongProjectId}, #{swf}, #{rdf})")
    int insertAe(Ae ae);

    @Select("select * from t_ae where belongProjectId=#{projectId};")
    Ae selectAeByProjectId(int projectId);

    @Update("update t_ae set swf=#{swf}, rdf=#{rdf} where belongProjectId=#{belongProjectId};")
    int updateAe(Ae updatedAe);
}
