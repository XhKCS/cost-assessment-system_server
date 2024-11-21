package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.AtomicFunction;
import com.neusoft.costAssessmentSystem_server.entity.*;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FunctionMapper {
    @Insert("insert into t_function values (0, #{functionName}, #{belongProjectId}, #{functionType}, " +
            "#{complexity}, #{fp});")
    int insertFunction(AtomicFunction atomicFunction);

    @Select("select * from t_function where belongProjectId=#{projectId};")
    List<AtomicFunction> selectFunctionsByProjectId(int projectId);

    @Select("select * from t_function where functionName=#{functionName} and belongProjectId=#{projectId}")
    AtomicFunction selectFunctionByName(@Param("functionName")String functionName, @Param("projectId")int projectId);
    // 当有多个参数时，必须用@Param注解，否则不能识别

    @Select("select * from t_function where functionId=#{functionId};")
    AtomicFunction selectFunctionById(int functionId);

    @Delete("delete from t_function where functionId=#{functionId};")
    int deleteById(int functionId);

    @Update("update t_function set functionName=#{functionName},functionType=#{functionType}," +
            "complexity=#{complexity}, fp=#{fp} where functionId=#{functionId};")
    int updateFunction(AtomicFunction updatedFunction);

}
