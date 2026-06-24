package org.xhhyzy.service;

import org.xhhyzy.entity.User;

public interface UserService {

    User getUserById(Long id);

    User createUser(User user);

    User updateUser(User user);

    boolean deleteUser(Long id);

}