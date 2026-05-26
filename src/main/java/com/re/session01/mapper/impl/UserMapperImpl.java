package com.re.session01.mapper.impl;

import com.re.session01.dto.response.UserResponseDto;
import com.re.session01.entity.User;
import com.re.session01.mapper.UserMapper;
import com.re.session01.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public List<UserResponseDto> toDtosSolution1(List<User> entities) {
        List<UserResponseDto> dtos = new ArrayList<>();

        for (User entity: entities) {
            UserResponseDto dto = new UserResponseDto();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public List<UserResponseDto> toDtosSolution2(List<User> entities) {
        List<UserResponseDto> dtos = new ArrayList<>();

        for (User entity: entities) {
            UserResponseDto dto = new UserResponseDto();
            BeanUtils.copyProperties(entity, dto);
            dtos.add(dto);
        }
        return dtos;
    }
}
