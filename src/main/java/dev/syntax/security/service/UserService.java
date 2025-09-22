package dev.syntax.security.service;

import dev.syntax.security.model.User;


public interface UserService {


    // 문제1. 사용자 회원 가입 기능
    void createUser(User user);

}

