package com.example.demo.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.Result;
import com.example.demo.utils.TokenUtils;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import com.example.demo.service.IChoiceService;
import com.example.demo.entity.Choice;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 镜子
 * @since 2024-04-24
 */
@RestController
@RequestMapping("/choice")
public class ChoiceController {

    @Resource
    private IChoiceService choiceService;

    //新增或者更新
    @PostMapping
    public Result save(@RequestBody Choice choice){
        choice.setName(TokenUtils.getCurrentUser().getNickname());
        return Result.success(choiceService.saveOrUpdate(choice));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {

        return Result.success( choiceService.removeById(id));
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids){

        return Result.success(choiceService.removeByIds(ids));
    }

    @GetMapping
    public Result findAll() {

        return Result.success(choiceService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {

        return Result.success(choiceService.getById(id));
    }

    @GetMapping("/page")
    public Result findPage(@RequestParam String name,
                           @RequestParam Integer pageNum,
                                    @RequestParam Integer pageSize) {
        QueryWrapper<Choice> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        queryWrapper.like("name",name);
        return Result.success(choiceService.page(new Page<>(pageNum, pageSize),queryWrapper));
}



}

