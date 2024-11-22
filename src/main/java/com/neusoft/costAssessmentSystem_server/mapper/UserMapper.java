package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Insert("insert into t_user values (#{userName}, #{phoneNumber}, #{email}, " +
            "#{password}, #{userType}, #{belongCompany}, #{createTime}, #{imgUrl})")
    int insertUser(User user);

    @Select("select * from t_user")
    List<User> selectAllUsers();

    @Select("select * from t_user where userName=#{userName}")
    User selectUserByName(String userName);

    // 业务不需要删除用户

    //根据公司名称选出所有属于该公司的用户
    @Select("select * from t_user where belongCompany=#{belongCompany}")
    List<User> selectUsersByCompany(String belongCompany);

    @Select("select * from t_user where belongCompany=#{belongCompany} and userType=2")
    List<User> selectEvaluatorsByCompany(String belongCompany);

    // MySQL不允许在单个 @Update 注解中执行多个更新操作，所以要将上面的方法拆成两个单独的update，并在biz层让它们同时执行
    // 更新user表，注意不能更新belongCompany, userType等
    @Update("update t_user set userName=#{e.userName}, phoneNumber=#{e.phoneNumber}, email=#{e.email}, " +
            "password=#{e.password}, imgUrl=#{e.imgUrl} where userName=#{userName_before}")
    public int updateUser(@Param("e") User updatedUser, @Param("userName_before") String userName_before);

    // 更新company表
    @Update("update t_company set managerName=#{e.userName} where managerName=#{userName_before}")
    public int updateCompany(@Param("e") User updatedUser, @Param("userName_before") String userName_before);
}
