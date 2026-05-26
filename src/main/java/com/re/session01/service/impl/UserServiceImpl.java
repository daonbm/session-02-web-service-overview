package com.re.session01.service.impl;

import com.re.session01.dto.response.UserResponseDto;
import com.re.session01.entity.User;
import com.re.session01.mapper.UserMapper;
import com.re.session01.repository.UserRepository;
import com.re.session01.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponseDto> findUsers() {
        List<User> entities = userRepository.findAll();
        return userMapper.toDtosSolution1(entities);
//        return userMapper.toDtosSolution2(entities);
    }
}
