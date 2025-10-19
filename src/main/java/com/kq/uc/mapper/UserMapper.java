package com.kq.uc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kq.uc.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}