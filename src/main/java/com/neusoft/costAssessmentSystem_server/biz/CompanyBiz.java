package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.Company;
import com.neusoft.costAssessmentSystem_server.mapper.CompanyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyBiz {
    @Autowired
    private CompanyMapper mapper;

    public boolean addCompany(Company company) {
        // 在Controller层要判断重名或空
        return mapper.insertCompany(company) > 0;
    }

    public List<Company> getAllCompanies() {
        return mapper.selectAllCompanies();
    }

    public Company getCompanyByName(String companyName) {
        return mapper.selectCompanyByName(companyName);
    }
}
