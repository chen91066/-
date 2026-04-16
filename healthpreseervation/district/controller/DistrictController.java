package com.example.healthpreseervation.district.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.healthpreseervation.common.PageRequest;
import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.district.entity.District;
import com.example.healthpreseervation.district.mapper.DistrictMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/district")
public class DistrictController {

    @Autowired
    private DistrictMapper districtMapper;

    @PostMapping("/page")
    public Result<Page<District>> page(@RequestBody PageRequest pageRequest,
                                       @RequestParam(required = false) String name) {
        Page<District> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<District> wrapper = new LambdaQueryWrapper<>();

        if (name != null && !name.isEmpty()) {
            wrapper.like(District::getName, name);
        }

        wrapper.orderByDesc(District::getCreateTime);
        Page<District> result = districtMapper.selectPage(page, wrapper);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody District district) {
        districtMapper.insert(district);
        return Result.success();
    }

    @PutMapping("/update/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody District district) {
        district.setId(id);
        districtMapper.updateById(district);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        districtMapper.deleteById(id);
        return Result.success();
    }

    @PostMapping("/import")
    public Result<Void> importExcel(@RequestParam MultipartFile file) {
        // TODO: 解析Excel并批量导入
        return Result.success();
    }
}

