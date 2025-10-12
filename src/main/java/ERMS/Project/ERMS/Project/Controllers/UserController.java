package ERMS.Project.ERMS.Project.Controllers;

import ERMS.Project.ERMS.Project.Dto.response.ApiResponse;
import ERMS.Project.ERMS.Project.Dto.request.UserRequestDto;
import ERMS.Project.ERMS.Project.Dto.response.UserResponseDto;
import ERMS.Project.ERMS.Project.ServicesImp.UserServicesImp;
import ERMS.Project.ERMS.Project.mysql.entity.User;
import ERMS.Project.ERMS.Project.mysql.repo.UserRepository;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("api/v1/user")
public class UserController {

    @Autowired
    UserRepository userRepository;

    private UserServicesImp userServicesImp;
    @Autowired
    public  UserController(UserServicesImp userServicesImp)
    {
         this.userServicesImp=userServicesImp;

    }

    @PostConstruct
    public void init() {
        System.out.println("userServicesImp inside UserController: " + userServicesImp);
    }

    @PostMapping
    @RequestMapping("/signin")
    public ResponseEntity<ApiResponse<User>> addUser(@Valid @RequestBody  UserRequestDto UserDto)
    {
        userServicesImp.createUser(UserDto);

        return ResponseEntity.ok(ApiResponse.success("User Created Successuflly", Collections.emptyList()));
    }



    @GetMapping
    @RequestMapping("/get-all-users")
    public ResponseEntity<ApiResponse<UserResponseDto>> getAllUsers() {
        List<UserResponseDto> users = userServicesImp.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success("User Fetched Successfully", users));
    }

}
