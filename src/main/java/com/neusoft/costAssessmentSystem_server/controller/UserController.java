package com.neusoft.costAssessmentSystem_server.controller;

import com.neusoft.costAssessmentSystem_server.biz.CompanyBiz;
import com.neusoft.costAssessmentSystem_server.biz.UserBiz;
import com.neusoft.costAssessmentSystem_server.entity.Company;
import com.neusoft.costAssessmentSystem_server.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserBiz userBiz;

    @Autowired
    private CompanyBiz companyBiz;

    @RequestMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String,String> request , HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        String userName = request.get("userName");
        String password = request.get("password");
        User dbUser = userBiz.getUserByName(userName);
        if (dbUser == null) {
            response.put("user", null);
            response.put("msg", "用户名不存在");
            return response;
        }
        if (dbUser.getPassword().equals(password)) {
            httpServletRequest.getSession().setAttribute("user", dbUser);
            response.put("user", dbUser);
            response.put("msg", "登录成功");
        } else {
            response.put("user", null);
            response.put("msg", "密码错误");
        }
        return response;
    }

    @RequestMapping("/logout")
    public Map<String, Object> logout(HttpServletRequest httpServletRequest) {
        Map<String, Object> response = new HashMap<>();
        //清空session中存储的user对象
        httpServletRequest.getSession().setAttribute("user", null);
        response.put("msg", "已退出登录");
        return response;
    }

    @RequestMapping("/register")
    public Map register(@RequestBody Map<String,Object> request, HttpServletRequest httpServletRequest) {
        System.out.println("处理用户注册-----");
        Map<String, Object> response = new HashMap<>();
        String userName = (String) request.get("userName");
        int userType = (int) request.get("userType"); // 1或2
        String belongCompany = (String) request.get("belongCompany");
        String password = (String) request.get("password");
        String phoneNumber=(String) request.get("phoneNumber");
        String email = (String) request.get("email");
        String imgUrl = (String) request.get("imgUrl");
        if (userName.isEmpty() || belongCompany.isEmpty() || password.isEmpty()
         || phoneNumber.isEmpty() || email.isEmpty()) {
            response.put("isOk", false);
            response.put("msg", "不能存在空白输入");
            return response;
        }
        User checkUser = userBiz.getUserByName(userName);
        if (checkUser != null) {
            response.put("isOk", false);
            response.put("msg", "该用户名已存在");
            return response;
        }

        response.put("isOk", false);
        response.put("msg", "发生了未知的错误");
        if (userType == 1) { //企业管理员
            Company checkCompany = companyBiz.getCompanyByName(belongCompany);
            if (checkCompany != null) {
                response.put("isOk", false);
                response.put("msg", "该企业名称已存在");
                return response;
            }
            Company newCompany = new Company(belongCompany, userName);
            boolean isOk1 = companyBiz.addCompany(newCompany);
            if (isOk1) {
                User newUser= new User(userName, phoneNumber, email, password, userType, belongCompany, imgUrl);
                boolean isOk2 = userBiz.addUser(newUser);
                if (isOk2) {
                    response.put("isOk", true);
                    response.put("msg", "注册成功");
                }
            }
        }
        else if (userType == 2) { // 评估师
            Company dbCompany = companyBiz.getCompanyByName(belongCompany);
            if (dbCompany == null) {
                response.put("isOk", false);
                response.put("msg", "该企业名称不存在");
                return response;
            }
            User newUser= new User(userName, phoneNumber, email, password, userType, belongCompany, imgUrl);
            boolean isOk = userBiz.addUser(newUser);
            if (isOk) {
                response.put("isOk", true);
                response.put("msg", "注册成功");
            }
        }
        return response;
    }

    // 加载当前session中已登录的user对象
    @RequestMapping("/load")
    public Map<String,Object> load(HttpServletRequest httpServletRequest) {
        Map<String,Object> response = new HashMap<>();
        if (httpServletRequest.getSession().getAttribute("user") != null) {
            User user = (User) httpServletRequest.getSession().getAttribute("user");
            response.put("user", user);
        }
        else {
            response.put("user", null);
        }
        return response;
    }

    @RequestMapping("/update")
    public Map<String, Object> updateUser(@RequestBody User updatedUser, HttpServletRequest httpServletRequest) {
        Map<String,Object> response = new HashMap<>();
        User user = (User) httpServletRequest.getSession().getAttribute("user");
        //获取到更改之前的用户名
        String userName_before = user.getUserName();
        if ( !updatedUser.getUserName().equals(userName_before)) {
            User checkUser = userBiz.getUserByName(updatedUser.getUserName());
            if (checkUser != null) {
                response.put("isOk", false);
                response.put("msg", "该用户名已存在，更新失败");
                return response;
            }
        }
        boolean isOk = userBiz.updateUser(updatedUser, userName_before);
        if (isOk) {
            response.put("isOk", true);
            response.put("msg", "更新成功");
        } else {
            response.put("isOk", false);
            response.put("msg", "更新失败");
        }
        return response;
    }

    @RequestMapping("/listAll")
    public Map<String, Object> listAllUsers() {
        Map<String,Object> response = new HashMap<>();
        List<User> userList = userBiz.getAllUsers();
        response.put("userList", userList);
        response.put("msg", "查询成功");
        return response;
    }

    @RequestMapping("/listByCompany")
    public Map<String, Object> listUsersByCompany(@RequestBody Map<String,Object> request) {
        Map<String,Object> response = new HashMap<>();
        String belongCompany = (String) request.get("belongCompany");
        List<User> userList = userBiz.getUsersByCompany(belongCompany);
        if (userList != null && !userList.isEmpty()) {
            response.put("userList", userList);
            response.put("msg", "查询成功");
        } else {
            response.put("userList", null);
            response.put("msg", "查询失败");
        }
        return response;
    }

    @RequestMapping("/listEvaluatorsByCompany")
    public Map<String, Object> listEvaluatorsByCompany(@RequestBody Map<String,Object> request) {
        Map<String,Object> response = new HashMap<>();
        String belongCompany = (String) request.get("belongCompany");
        List<User> userList = userBiz.getEvaluatorsByCompany(belongCompany);
        if (userList != null && !userList.isEmpty()) {
            System.out.println(userList.size());
            response.put("userList", userList);
            response.put("msg", "查询成功");
        } else {
            response.put("userList", null);
            response.put("msg", "查询失败");
        }
        return response;
    }
}
