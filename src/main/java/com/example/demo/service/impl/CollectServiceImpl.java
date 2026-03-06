package com.example.demo.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.log.Log;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.common.Constants;
import com.example.demo.entity.Collect;
import com.example.demo.entity.User;
import com.example.demo.exception.ServiceException;
import com.example.demo.mapper.CollectMapper;
import com.example.demo.service.ICollectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 镜子
 * @since 2024-03-14
 */
@Service
public class CollectServiceImpl extends ServiceImpl<CollectMapper, Collect> implements ICollectService {

    private static final Log LOG = Log.get();

    @Override
    public Collect savecollect(Collect collect) {
        QueryWrapper<Collect> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name",collect.getName());
        queryWrapper.eq("username",collect.getUsername());
        Collect one;
        try{
            one = getOne(queryWrapper);
        } catch (Exception e){
            LOG.error(e);
            throw new ServiceException(Constants.CODE_500,"系统错误");
        }
        if (one == null){
            one = new Collect();
            BeanUtil.copyProperties(collect,one,true);
            save(one);
        }else {
            throw new ServiceException(Constants.CODE_600,"已收藏");
        }
        return one;
    }
}
