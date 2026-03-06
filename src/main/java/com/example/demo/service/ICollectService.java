package com.example.demo.service;

import com.example.demo.entity.Collect;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 镜子
 * @since 2024-03-14
 */
public interface ICollectService extends IService<Collect> {

    Collect savecollect(Collect collect);
}
