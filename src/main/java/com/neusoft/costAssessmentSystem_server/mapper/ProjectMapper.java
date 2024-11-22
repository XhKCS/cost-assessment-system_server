package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.Project;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProjectMapper {
    @Insert("insert into t_project values (0, #{projectName}, #{belongCompany}, #{evaluatorName}, #{functionDescription}," +
            "#{state}, #{ufp}, #{fpAf}, #{dfp}, #{ae}, #{personMonthRate}, #{dnc}, #{rsk}, #{qualityFactor}, #{esdc}, #{createTime})")
    int insertProject(Project project);

    @Select("select * from t_project")
    List<Project> selectAllProjects();

    @Select("select * from t_project where belongCompany=#{belongCompany}")
    List<Project> selectProjectsByCompany(String belongCompany);

    @Select("select * from t_project where evaluatorName=#{evaluatorName} and state!=1")
    List<Project> selectProjectsByEvaluator(String evaluatorName);

    // 选择已进入综合造价评估阶段的项目
    @Select("select * from t_project where evaluatorName=#{evaluatorName} and state>=3")
    List<Project> selectProjectsByEvaluator2(String evaluatorName);

    @Select("select * from t_project where projectName=#{projectName}")
    Project selectProjectByName(String projectName);

    @Select("select * from t_project where projectId=#{projectId}")
    Project selectProjectById(int projectId);

    @Delete("delete from t_project where projectId=#{projectId}")
    int deleteById(int projectId);

    // 只有在项目状态为1（还未正式提交项目基本信息）时，才能改变项目基本信息；不能改变所属公司
    @Update("update t_project set projectName=#{projectName},evaluatorName=#{evaluatorName}," +
            "functionDescription=#{functionDescription} where projectId=#{projectId}")
    int updateBasicInfo(Project updatedProject);

    // 改变功能点评估相关属性，注意会将项目状态修改为2
    @Update("update t_project set ufp=#{ufp},fpAf=#{fpAf},dfp=#{dfp}, state=2 where projectId=#{projectId}")
    int updateFpEvaluation(Project updatedProject);

    // 改变综合造价评估相关属性，注意会将项目状态修改为3
    @Update("update t_project set ae=#{ae},personMonthRate=#{personMonthRate},dnc=#{dnc},rsk=#{rsk}," +
            "qualityFactor=#{qualityFactor},esdc=#{esdc}, state=3 where projectId=#{projectId}")
    int updateComprehensiveCostEvaluation(Project updatedProject);

    // 不能通过该函数直接改变状态state，要通过专门的提交来改变

    // status:1->2（待提交基本信息 -> 待评估功能点） 记得先判断项目状态是否为1
    @Update("update t_project set state=2 where projectId=#{projectId}")
    int commitBasicInfo(int projectId);

    // status:2->3（待评估功能点 -> 功能点评估已完成，待综合评估） 记得先判断项目状态是否为2
    @Update("update t_project set state=3 where projectId=#{projectId}")
    int commitFpEvaluation(int projectId);

    // status:3->4（待综合评估 -> 综合评估已完成） 记得先判断项目状态是否为3
    @Update("update t_project set state=4 where projectId=#{projectId}")
    int commitComprehensiveCostEvaluation(int projectId);

    @Update("UPDATE t_project " +
            "SET projectName = #{project.projectName}, " +
            "evaluatorName = #{project.evaluatorName}, " +
            "functionDescription = #{project.functionDescription}, " +
            "ufp = #{project.ufp}, " +
            "fpAf = #{project.fpAf}, " +
            "dfp = #{project.dfp}, " +
            "ae = #{project.ae}, " +
            "personMonthRate = #{project.personMonthRate}, " +
            "dnc = #{project.dnc}, " +
            "rsk = #{project.rsk}, " +
            "qualityFactor = #{project.qualityFactor}, " +
            "esdc = #{project.esdc} " +
            "WHERE projectId = #{project.projectId}")
    int updateProjectByProjectName(@Param("project") Project project);


    @Update("update t_project set qualityFactor=#{qualityFactor} where projectId=#{projectId}")
    void updateQualityFactor(@Param("qualityFactor") double qualityFactor, @Param("projectId") Integer projectId);

    @Update("update t_project set rsk = #{rsk} where projectId=#{projectId}")
    int updateRSK(@Param("projectId") int projectId, @Param("rsk") double rsk);

    @Update("update t_project set ae = #{ae} where projectId=#{projectId}")
    int updateAE(@Param("projectId") int projectId, @Param("ae") double ae);
}
