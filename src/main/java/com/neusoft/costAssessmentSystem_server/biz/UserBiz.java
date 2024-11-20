package com.neusoft.costAssessmentSystem_server.biz;

import com.neusoft.costAssessmentSystem_server.entity.User;
import com.neusoft.costAssessmentSystem_server.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserBiz {
    @Autowired
    private UserMapper mapper;

    public void setMapper(UserMapper mapper) {
        this.mapper = mapper;
    }

    public User login(String userName, String password) {
        User dbUser = mapper.selectUserByName(userName);
        if (dbUser != null && dbUser.getPassword().equals(password)) {
            return dbUser;
        }
        return null;
    }

    public boolean addUser(User user) {
        // 在Controller层先做用户名是否为空以及查重的判断
        return mapper.insertUser(user) > 0;
    }

    public User getUserByName(String userName) {
        return mapper.selectUserByName(userName);
    }

    public boolean updateUser(User updatedUser, String userName_before) {
        // 在Controller层注意判断更改后的用户名是否为空或与与其他用户名重复
        if (updatedUser.getUserType() == 1) { //企业管理员
            return mapper.updateUser(updatedUser, userName_before)>0
                    && mapper.updateCompany(updatedUser, userName_before)>0;
        } else { //评估师
            return mapper.updateUser(updatedUser, userName_before) > 0;
        }
    }

    public List<User> getAllUsers() {
        return mapper.selectAllUsers();
    }

    public List<User> getUsersByCompany(String belongCompany) {
        return mapper.selectUsersByCompany(belongCompany);
    }

    public List<User> getEvaluatorsByCompany(String belongCompany) {
        return mapper.selectEvaluatorsByCompany(belongCompany);
    }
}
