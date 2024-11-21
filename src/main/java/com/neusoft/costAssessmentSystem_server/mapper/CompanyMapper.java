package com.neusoft.costAssessmentSystem_server.mapper;

import com.neusoft.costAssessmentSystem_server.entity.Company;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CompanyMapper {
    @Insert("insert into t_company values (#{companyName}, #{managerName}, #{createTime})")
    int insertCompany(Company company);

    @Select("select * from t_company")
    List<Company> selectAllCompanies();

    @Select("select * from t_company where companyName=#{companyName}")
    Company selectCompanyByName(String companyName);
}
