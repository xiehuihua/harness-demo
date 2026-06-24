package org.xhhyzy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.xhhyzy.entity.User;
import org.xhhyzy.mapper.UserMapper;
import org.xhhyzy.service.UserService;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String CACHE_KEY_PREFIX = "user:";
    private static final long CACHE_TTL = 30L;

    @Override
    public User getUserById(Long id) {
        String cacheKey = CACHE_KEY_PREFIX + id;

        Object cachedUser = redisTemplate.opsForValue().get(cacheKey);
        if (cachedUser != null) {
            return (User) cachedUser;
        }

        User user = userMapper.selectById(id);
        if (user != null) {
            redisTemplate.opsForValue().set(cacheKey, user, CACHE_TTL, TimeUnit.MINUTES);
        }

        return user;
    }

    @Override
    public User createUser(User user) {
        user.setCreateTime(LocalDateTime.now());
        userMapper.insert(user);
        return user;
    }

    @Override
    public User updateUser(User user) {
        User existingUser = userMapper.selectById(user.getId());
        if (existingUser == null) {
            return null;
        }

        user.setCreateTime(existingUser.getCreateTime());
        userMapper.updateById(user);

        String cacheKey = CACHE_KEY_PREFIX + user.getId();
        redisTemplate.delete(cacheKey);

        return user;
    }

    @Override
    public boolean deleteUser(Long id) {
        int deleted = userMapper.deleteById(id);
        if (deleted > 0) {
            String cacheKey = CACHE_KEY_PREFIX + id;
            redisTemplate.delete(cacheKey);
            return true;
        }
        return false;
    }

}