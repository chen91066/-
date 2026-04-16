package com.example.healthpreseervation.content.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.healthpreseervation.common.PageRequest;
import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.content.entity.Advertisement;
import com.example.healthpreseervation.content.mapper.AdvertisementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ad")
public class AdvertisementController {

    @Autowired
    private AdvertisementMapper advertisementMapper;

    @GetMapping("/page")
    public Result<Page<Advertisement>> page(PageRequest pageRequest,
                                            @RequestParam(required = false) String title,
                                            @RequestParam(required = false) Integer status) {
        Page<Advertisement> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<Advertisement> wrapper = new LambdaQueryWrapper<>();

        if (title != null && !title.isEmpty()) {
            wrapper.like(Advertisement::getTitle, title);
        }
        if (status != null) {
            wrapper.eq(Advertisement::getStatus, status);
        }

        wrapper.orderByAsc(Advertisement::getSort);
        Page<Advertisement> result = advertisementMapper.selectPage(page, wrapper);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Advertisement ad) {
        advertisementMapper.insert(ad);
        return Result.success();
    }

    @PutMapping("/update/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Advertisement ad) {
        ad.setId(id);
        advertisementMapper.updateById(ad);
        return Result.success();
    }

    @PatchMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        Advertisement ad = new Advertisement();
        ad.setId(id);
        ad.setStatus(status);
        advertisementMapper.updateById(ad);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        advertisementMapper.deleteById(id);
        return Result.success();
    }
}

