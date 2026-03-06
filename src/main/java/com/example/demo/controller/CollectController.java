package com.example.demo.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.Result;
import com.example.demo.utils.TokenUtils;
import jdk.nashorn.internal.parser.Token;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.example.demo.service.ICollectService;
import com.example.demo.entity.Collect;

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
@RequestMapping("/collect")
public class CollectController {

    @Resource
    private ICollectService collectService;

    //新增或者更新
    @PostMapping
    public Result save(@RequestBody Collect collect){
            collect.setTime(DateUtil.now());
            collect.setUsername(TokenUtils.getCurrentUser().getNickname());
        return Result.success(collectService.savecollect(collect));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {

        return Result.success( collectService.removeById(id));
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return Result.success(collectService.removeByIds(ids));
    }

    @GetMapping
    public Result findAll() {

        return Result.success(collectService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {

        return Result.success(collectService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam String name,
                           @RequestParam String username,
                           @RequestParam Integer pageNum,
                           @RequestParam Integer pageSize) {
        QueryWrapper<Collect> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        queryWrapper.like("username",username);
        if (StrUtil.isNotBlank(name)){
            queryWrapper.like("name",name);
        }
        return Result.success(collectService.page(new Page<>(pageNum, pageSize),queryWrapper));
}



}

