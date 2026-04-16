package com.example.healthpreseervation.content.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.healthpreseervation.common.PageRequest;
import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.content.entity.ServiceItem;
import com.example.healthpreseervation.content.mapper.ServiceItemMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service")
public class ServiceItemController {

    @Autowired
    private ServiceItemMapper serviceItemMapper;

    @PostMapping("/page")
    public Result<Page<ServiceItem>> page(@RequestBody PageRequest pageRequest,
                                          @RequestParam(required = false) String type,
                                          @RequestParam(required = false) String content,
                                          @RequestParam(required = false) Integer status) {
        Page<ServiceItem> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<ServiceItem> wrapper = new LambdaQueryWrapper<>();

        if (type != null && !type.isEmpty()) {
            wrapper.like(ServiceItem::getType, type);
        }
        if (content != null && !content.isEmpty()) {
            wrapper.like(ServiceItem::getContent, content);
        }
        if (status != null) {
            wrapper.eq(ServiceItem::getStatus, status);
        }

        wrapper.orderByDesc(ServiceItem::getCreateTime);
        Page<ServiceItem> result = serviceItemMapper.selectPage(page, wrapper);
        return Result.success(result);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody ServiceItem serviceItem) {
        serviceItemMapper.insert(serviceItem);
        return Result.success();
    }

    @PutMapping("/update/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody ServiceItem serviceItem) {
        serviceItem.setId(id);
        serviceItemMapper.updateById(serviceItem);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        serviceItemMapper.deleteById(id);
        return Result.success();
    }

    @PatchMapping("/batch-status")
    public Result<Void> batchUpdateStatus(@RequestBody List<Long> ids, @RequestParam Integer status) {
        for (Long id : ids) {
            ServiceItem item = new ServiceItem();
            item.setId(id);
            item.setStatus(status);
            serviceItemMapper.updateById(item);
        }
        return Result.success();
    }
}

