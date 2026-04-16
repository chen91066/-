package com.example.healthpreseervation.order.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.healthpreseervation.common.PageRequest;
import com.example.healthpreseervation.common.Result;
import com.example.healthpreseervation.order.entity.ServiceOrder;
import com.example.healthpreseervation.order.mapper.ServiceOrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/order")
public class ServiceOrderController {

    @Autowired
    private ServiceOrderMapper orderMapper;

    @PostMapping("/page")
    public Result<Page<ServiceOrder>> page(@RequestBody PageRequest pageRequest,
                                           @RequestParam(required = false) String volunteerName,
                                           @RequestParam(required = false) String volunteerPhone,
                                           @RequestParam(required = false) String orderNo,
                                           @RequestParam(required = false) String contactName,
                                           @RequestParam(required = false) String contactPhone,
                                           @RequestParam(required = false) Integer orderStatus,
                                           @RequestParam(required = false) String serviceType,
                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
                                           @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime) {
        Page<ServiceOrder> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<ServiceOrder> wrapper = new LambdaQueryWrapper<>();

        if (volunteerName != null && !volunteerName.isEmpty()) {
            wrapper.like(ServiceOrder::getVolunteerName, volunteerName);
        }
        if (orderNo != null && !orderNo.isEmpty()) {
            wrapper.like(ServiceOrder::getOrderNo, orderNo);
        }
        if (contactName != null && !contactName.isEmpty()) {
            wrapper.like(ServiceOrder::getContactName, contactName);
        }
        if (contactPhone != null && !contactPhone.isEmpty()) {
            wrapper.like(ServiceOrder::getContactPhone, contactPhone);
        }
        if (orderStatus != null) {
            wrapper.eq(ServiceOrder::getOrderStatus, orderStatus);
        }
        if (startTime != null && endTime != null) {
            wrapper.between(ServiceOrder::getCreateTime, startTime, endTime);
        }

        wrapper.orderByDesc(ServiceOrder::getCreateTime);
        Page<ServiceOrder> result = orderMapper.selectPage(page, wrapper);
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<ServiceOrder> detail(@PathVariable Long id) {
        ServiceOrder order = orderMapper.selectById(id);
        return Result.success(order);
    }

    @PutMapping("/update/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody ServiceOrder order) {
        order.setId(id);
        orderMapper.updateById(order);
        return Result.success();
    }

    @PatchMapping("/visit/{id}")
    public Result<Void> updateVisitStatus(@PathVariable Long id, @RequestParam Integer visitStatus) {
        ServiceOrder order = new ServiceOrder();
        order.setId(id);
        order.setVisitStatus(visitStatus);
        orderMapper.updateById(order);
        return Result.success();
    }

    @GetMapping("/visit-records")
    public Result<Page<ServiceOrder>> visitRecords(@RequestBody PageRequest pageRequest) {
        Page<ServiceOrder> page = new Page<>(pageRequest.getPageNum(), pageRequest.getPageSize());
        LambdaQueryWrapper<ServiceOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ServiceOrder::getVisitStatus, 1);
        wrapper.orderByDesc(ServiceOrder::getUpdateTime);
        Page<ServiceOrder> result = orderMapper.selectPage(page, wrapper);
        return Result.success(result);
    }
}

