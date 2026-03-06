package com.example.demo.service;

import com.example.demo.entity.Menu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 镜子
 * @since 2024-03-07
 */
public interface IMenuService extends IService<Menu> {

     List<Menu> findMenus(String name);
}
