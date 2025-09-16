package ERMS.Project.ERMS.Project.Services;

import ERMS.Project.ERMS.Project.Dto.UserRequestDto;
import ERMS.Project.ERMS.Project.Dto.UserResponseDto;

import  java.util.*;

public interface UserService {
    void createUser(UserRequestDto userRequestDto);
    List<UserResponseDto> getAllUsers();
}
