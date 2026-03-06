package com.example.demo.controller;


import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.Result;
import com.example.demo.utils.TokenUtils;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.example.demo.service.IAdviceService;
import com.example.demo.entity.Advice;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 镜子
 * @since 2024-03-14
 */
@RestController
@RequestMapping("/advice")
public class AdviceController {

    @Resource
    private IAdviceService adviceService;

    //新增或者更新
    @PostMapping
    public Result save(@RequestBody Advice advice){
        if(advice.getId() == null){
            advice.setTime(DateUtil.now());
            advice.setUser(TokenUtils.getCurrentUser().getNickname());
        }
        return Result.success(adviceService.saveOrUpdate(advice));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {

        return Result.success( adviceService.removeById(id));
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return Result.success(adviceService.removeByIds(ids));
    }

    @GetMapping
    public Result findAll() {

        return Result.success(adviceService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {

        return Result.success(adviceService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam(defaultValue = "") String name,
                           @RequestParam(defaultValue = "") String user,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Advice> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        if (!"".equals(name)){
            queryWrapper.like("name", name);
        }
        if (!"".equals(user)) {
            queryWrapper.like("user", user);
        }
        return Result.success(adviceService.page(new Page<>(pageNum, pageSize),queryWrapper));
    }



}

