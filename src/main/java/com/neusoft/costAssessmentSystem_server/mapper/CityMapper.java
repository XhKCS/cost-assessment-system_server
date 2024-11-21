package com.neusoft.costAssessmentSystem_server.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CityMapper {
    @Select("SELECT person_month_rate FROM city_person_month_rate WHERE city_name = #{city}")
    double findRateByCity(String city);
}
