package com.example.healthpreseervation.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.healthpreseervation.system.dto.LoginRequest;
import com.example.healthpreseervation.system.dto.LoginResponse;
import com.example.healthpreseervation.system.entity.SysAdmin;
import com.example.healthpreseervation.system.entity.VerifyCode;
import com.example.healthpreseervation.system.mapper.SysAdminMapper;
import com.example.healthpreseervation.system.mapper.VerifyCodeMapper;
import com.example.healthpreseervation.system.service.AuthService;
import com.example.healthpreseervation.util.JwtUtil;
import com.example.healthpreseervation.volunteer.entity.Volunteer;
import com.example.healthpreseervation.volunteer.mapper.VolunteerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private SysAdminMapper adminMapper;

    @Autowired
    private VolunteerMapper volunteerMapper;

    @Autowired
    private VerifyCodeMapper verifyCodeMapper;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public LoginResponse login(LoginRequest request) {
        LambdaQueryWrapper<SysAdmin> adminWrapper = new LambdaQueryWrapper<>();
        adminWrapper.eq(SysAdmin::getAccount, request.getAccount());
        SysAdmin admin = adminMapper.selectOne(adminWrapper);

        if (admin != null && admin.getStatus() == 1) {
            if (request.getPassword().equals(admin.getPassword())) {
                String token = jwtUtil.generateToken(admin.getAccount(), admin.getId());
                
                LoginResponse response = new LoginResponse();
                response.setToken(token);
                response.setAdminId(admin.getId());
                response.setUsername(admin.getAccount());
                response.setUserType(1);
                return response;
            }
        }

        LambdaQueryWrapper<Volunteer> volunteerWrapper = new LambdaQueryWrapper<>();
        volunteerWrapper.eq(Volunteer::getName, request.getAccount());
        Volunteer volunteer = volunteerMapper.selectOne(volunteerWrapper);

        if (volunteer != null) {
            if (volunteer.getBlackStatus() != null && volunteer.getBlackStatus() == 1) {
                throw new RuntimeException("账号已被禁用");
            }
            
            if (volunteer.getAuditStatus() == null || volunteer.getAuditStatus() != 1) {
                throw new RuntimeException("账号未通过审核");
            }

            if (request.getPassword().equals(volunteer.getPhone())) {
                String token = jwtUtil.generateToken(volunteer.getPhone(), volunteer.getId());
                
                LoginResponse response = new LoginResponse();
                response.setToken(token);
                response.setUserId(volunteer.getId());
                response.setUsername(volunteer.getName());
                response.setUserType(2);
                return response;
            }
        }

        throw new RuntimeException("账号或密码错误");
    }

    private LoginResponse loginAsAdmin(LoginRequest request) {
        LambdaQueryWrapper<SysAdmin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysAdmin::getAccount, request.getAccount());
        SysAdmin admin = adminMapper.selectOne(wrapper);

        if (admin == null || admin.getStatus() == 0) {
            throw new RuntimeException("账号或密码错误");
        }

        if (!request.getPassword().equals(admin.getPassword())) {
            throw new RuntimeException("账号或密码错误");
        }

        String token = jwtUtil.generateToken(admin.getAccount(), admin.getId());

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setAdminId(admin.getId());
        response.setUsername(admin.getAccount());
        response.setUserType(1);
        return response;
    }

    private LoginResponse loginAsVolunteer(LoginRequest request) {
        LambdaQueryWrapper<Volunteer> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Volunteer::getPhone, request.getAccount());
        Volunteer volunteer = volunteerMapper.selectOne(wrapper);

        if (volunteer == null) {
            throw new RuntimeException("账号或密码错误");
        }

        if (volunteer.getBlackStatus() != null && volunteer.getBlackStatus() == 1) {
            throw new RuntimeException("账号已被禁用");
        }

        if (volunteer.getAuditStatus() == null || volunteer.getAuditStatus() != 1) {
            throw new RuntimeException("账号未通过审核");
        }

        if (!request.getPassword().equals(volunteer.getPhone())) {
            throw new RuntimeException("账号或密码错误");
        }

        String token = jwtUtil.generateToken(volunteer.getPhone(), volunteer.getId());

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUserId(volunteer.getId());
        response.setUsername(volunteer.getName());
        response.setUserType(2);
        return response;
    }

    @Override
    public void sendForgetCode(String email) {
        String code = String.format("%06d", new Random().nextInt(999999));

        VerifyCode verifyCode = new VerifyCode();
        verifyCode.setTarget(email);
        verifyCode.setCode(code);
        verifyCode.setExpireTime(LocalDateTime.now().plusMinutes(5));
        verifyCode.setType(2);
        verifyCode.setUsed(0);
        verifyCodeMapper.insert(verifyCode);

        System.out.println("发送验证码到 " + email + ": " + code);
    }

    @Override
    public void resetPassword(String email, String code, String newPassword) {
        LambdaQueryWrapper<VerifyCode> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(VerifyCode::getTarget, email)
               .eq(VerifyCode::getCode, code)
               .eq(VerifyCode::getType, 2)
               .eq(VerifyCode::getUsed, 0)
               .gt(VerifyCode::getExpireTime, LocalDateTime.now());

        VerifyCode verifyCode = verifyCodeMapper.selectOne(wrapper);
        if (verifyCode == null) {
            throw new RuntimeException("验证码错误或已过期");
        }

        LambdaQueryWrapper<SysAdmin> adminWrapper = new LambdaQueryWrapper<>();
        adminWrapper.eq(SysAdmin::getEmail, email);
        SysAdmin admin = adminMapper.selectOne(adminWrapper);

        if (admin == null) {
            throw new RuntimeException("邮箱未注册");
        }

        admin.setPassword(passwordEncoder.encode(newPassword));
        adminMapper.updateById(admin);

        verifyCode.setUsed(1);
        verifyCodeMapper.updateById(verifyCode);
    }
}

