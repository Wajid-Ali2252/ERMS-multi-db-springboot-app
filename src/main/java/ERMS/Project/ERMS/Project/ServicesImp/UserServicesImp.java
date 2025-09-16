package ERMS.Project.ERMS.Project.ServicesImp;

import ERMS.Project.ERMS.Project.Dto.UserRequestDto;
import ERMS.Project.ERMS.Project.Dto.UserResponseDto;
import ERMS.Project.ERMS.Project.Services.UserService;
import ERMS.Project.ERMS.Project.mysql.entity.User;
import ERMS.Project.ERMS.Project.mysql.repo.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServicesImp implements UserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    @Autowired
    public UserServicesImp(UserRepository userRepository,PasswordEncoder passwordEncoder)
    {
        this.userRepository = userRepository;
        this.passwordEncoder= passwordEncoder;
    }

    @Override
    public void createUser(UserRequestDto userdto) {
//        User user = new User(userdto.getUserName(), passwordEncoder.encode(userdto.getPassword()), userdto.getUserMobileNo());
//        userRepository.save(user);

    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return List.of();
    }
}
