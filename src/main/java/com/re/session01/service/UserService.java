package com.re.session01.service;

import com.re.session01.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {
    List<UserResponseDto> findUsers();
}
