package com.re.session01.mapper;

import com.re.session01.dto.response.UserResponseDto;
import com.re.session01.entity.User;

import java.util.List;

public interface UserMapper {
    List<UserResponseDto> toDtosSolution1(List<User> entities);
    List<UserResponseDto> toDtosSolution2(List<User> entities);
}
