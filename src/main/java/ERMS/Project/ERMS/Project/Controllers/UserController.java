package ERMS.Project.ERMS.Project.Controllers;

import ERMS.Project.ERMS.Project.Dto.ApiResponse;
import ERMS.Project.ERMS.Project.Dto.UserRequestDto;
import ERMS.Project.ERMS.Project.ServicesImp.UserServicesImp;
import ERMS.Project.ERMS.Project.mysql.entity.User;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("api/v1/user")
public class UserController {

    private UserServicesImp userServicesImp;
    @Autowired
    public  UserController(UserServicesImp userServicesImp)
    {
         this.userServicesImp=userServicesImp;

    }

    @PostMapping
    @RequestMapping("/create-user")
    public ResponseEntity<ApiResponse<User>> addUser(@Valid @RequestBody  UserRequestDto UserDto)
    {
        userServicesImp.createUser(UserDto);
        return ResponseEntity.ok(ApiResponse.success("User Created Successsuflly", Collections.emptyList()));
    }

}
