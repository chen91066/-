package com.example.healthpreseervation.district.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.healthpreseervation.common.PageRequest;
import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.district.entity.ElderArchive;
import com.example.healthpreseervation.district.mapper.ElderArchiveMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/elder")
public class ElderArchiveController {

    @Autowired
    private ElderArchiveMapper elderArchiveMapper;

    @PostMapping("/page")
    public Result<Page<ElderArchive>> page(@RequestBody PageRequest pageRequest,
                                           @RequestParam(required = false) String name,
                                           @RequestParam(required = false) String phone,
                                           @RequestParam(required = false) String allergy) {
        Page<ElderArchive> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<ElderArchive> wrapper = new LambdaQueryWrapper<>();

        if (name != null && !name.isEmpty()) {
            wrapper.like(ElderArchive::getName, name);
        }
        if (phone != null && !phone.isEmpty()) {
            wrapper.like(ElderArchive::getPhone, phone);
        }
        if (allergy != null && !allergy.isEmpty()) {
            wrapper.like(ElderArchive::getAllergy, allergy);
        }

        wrapper.orderByDesc(ElderArchive::getCreateTime);
        Page<ElderArchive> result = elderArchiveMapper.selectPage(page, wrapper);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody ElderArchive archive) {
        elderArchiveMapper.insert(archive);
        return Result.success();
    }

    @GetMapping("/detail/{id}")
    public Result<ElderArchive> detail(@PathVariable Long id) {
        ElderArchive archive = elderArchiveMapper.selectById(id);
        return Result.success(archive);
    }

    @PutMapping("/update/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody ElderArchive archive) {
        archive.setId(id);
        elderArchiveMapper.updateById(archive);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        elderArchiveMapper.deleteById(id);
        return Result.success();
    }

    @PostMapping("/import")
    public Result<Void> importExcel(@RequestParam MultipartFile file) {
        // TODO: 解析Excel并批量导入
        return Result.success();
    }

    @GetMapping("/export")
    public void export(HttpServletResponse response) {
        // TODO: 导出Excel
    }
}

