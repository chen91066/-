package com.example.healthpreseervation.volunteer.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.healthpreseervation.common.PageRequest;
import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.volunteer.entity.Volunteer;
import com.example.healthpreseervation.volunteer.mapper.VolunteerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/api/volunteer")
public class VolunteerController {

    @Autowired
    private VolunteerMapper volunteerMapper;

    @PostMapping("/page")
    public Result<Page<Volunteer>> page(@RequestBody PageRequest pageRequest,
                                        @RequestParam(required = false) String name,
                                        @RequestParam(required = false) String phone,
                                        @RequestParam(required = false) Integer auditStatus) {
        Page<Volunteer> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<Volunteer> wrapper = new LambdaQueryWrapper<>();

        if (name != null && !name.isEmpty()) {
            wrapper.like(Volunteer::getName, name);
        }
        if (phone != null && !phone.isEmpty()) {
            wrapper.like(Volunteer::getPhone, phone);
        }
        if (auditStatus != null) {
            wrapper.eq(Volunteer::getAuditStatus, auditStatus);
        }

        wrapper.orderByDesc(Volunteer::getCreateTime);
        Page<Volunteer> result = volunteerMapper.selectPage(page, wrapper);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Volunteer volunteer) {
        volunteerMapper.insert(volunteer);
        return Result.success();
    }

    @GetMapping("/detail/{id}")
    public Result<Volunteer> detail(@PathVariable Long id) {
        Volunteer volunteer = volunteerMapper.selectById(id);
        return Result.success(volunteer);
    }

    @PatchMapping("/audit/{id}")
    public Result<Void> audit(@PathVariable Long id, @RequestParam Integer status) {
        Volunteer volunteer = new Volunteer();
        volunteer.setId(id);
        volunteer.setAuditStatus(status);
        volunteerMapper.updateById(volunteer);
        return Result.success();
    }

    @PatchMapping("/blacklist/{id}")
    public Result<Void> blacklist(@PathVariable Long id, @RequestParam Integer status) {
        Volunteer volunteer = new Volunteer();
        volunteer.setId(id);
        volunteer.setBlackStatus(status);
        volunteerMapper.updateById(volunteer);
        return Result.success();
    }

    @PostMapping("/batch-audit")
    public Result<Void> batchAudit(@RequestBody List<Long> ids, @RequestParam Integer status) {
        for (Long id : ids) {
            Volunteer volunteer = new Volunteer();
            volunteer.setId(id);
            volunteer.setAuditStatus(status);
            volunteerMapper.updateById(volunteer);
        }
        return Result.success();
    }

    @GetMapping("/export")
    public void export(HttpServletResponse response) {
        // TODO: 导出Excel
    }
}
