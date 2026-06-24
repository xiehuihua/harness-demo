package org.xhhyzy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.xhhyzy.entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}