package ERMS.Project.ERMS.Project.Services;

import ERMS.Project.ERMS.Project.Dto.response.ApiResponse;
import ERMS.Project.ERMS.Project.Dto.request.UserRequestDto;
import ERMS.Project.ERMS.Project.Dto.response.UserResponseDto;
import org.springframework.http.ResponseEntity;

import  java.util.*;

public interface UserService {
    void createUser(UserRequestDto userRequestDto);
    List<UserResponseDto> getAllUsers();
    ResponseEntity<ApiResponse<Object>> LoginUser(UserRequestDto userRequestDto);

}
