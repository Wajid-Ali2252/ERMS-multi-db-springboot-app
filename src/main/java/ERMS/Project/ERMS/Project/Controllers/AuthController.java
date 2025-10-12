package ERMS.Project.ERMS.Project.Controllers;

import ERMS.Project.ERMS.Project.Dto.response.ApiResponse;
import ERMS.Project.ERMS.Project.Dto.request.UserRequestDto;
import ERMS.Project.ERMS.Project.ServicesImp.UserServicesImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {


    private UserServicesImp userServicesImp;

    public  AuthController(UserServicesImp userServicesImp)
    {
        this.userServicesImp=userServicesImp;
    }

    @PostMapping
    @RequestMapping("/signup")
    public ResponseEntity<ApiResponse<Object>> login(@RequestBody UserRequestDto userRequestDto)
    {
        return userServicesImp.LoginUser(userRequestDto);


    }
}
