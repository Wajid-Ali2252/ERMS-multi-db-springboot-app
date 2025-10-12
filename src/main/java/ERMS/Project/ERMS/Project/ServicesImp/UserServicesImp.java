package ERMS.Project.ERMS.Project.ServicesImp;

import ERMS.Project.ERMS.Project.Dto.response.ApiResponse;
import ERMS.Project.ERMS.Project.Dto.request.UserRequestDto;
import ERMS.Project.ERMS.Project.Dto.response.UserResponseDto;
import ERMS.Project.ERMS.Project.Exceptions.CityNotFoundException;
import ERMS.Project.ERMS.Project.Exceptions.DataIntegrityViolationException;
import ERMS.Project.ERMS.Project.Exceptions.InvalidUsernameAndPassword;
import ERMS.Project.ERMS.Project.Exceptions.RoleNotFoundException;
import ERMS.Project.ERMS.Project.Services.UserService;
import ERMS.Project.ERMS.Project.jwt.JwtService;
import ERMS.Project.ERMS.Project.mysql.entity.City;
import ERMS.Project.ERMS.Project.mysql.entity.Role;
import ERMS.Project.ERMS.Project.mysql.entity.User;
import ERMS.Project.ERMS.Project.mysql.repo.CityRepository;
import ERMS.Project.ERMS.Project.mysql.repo.RoleRespository;
import ERMS.Project.ERMS.Project.mysql.repo.UserRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class UserServicesImp implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRespository roleRespository;
    private final CityRepository  cityRepository;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtService jwtService;
    @Autowired
    public UserServicesImp(JwtService jwtService ,AuthenticationManager authenticationManager,CustomUserDetailsService customUserDetailsService ,UserRepository userRepository,PasswordEncoder passwordEncoder,RoleRespository roleRespository, CityRepository cityRepository)
    {
        this.userRepository = userRepository;
        this.passwordEncoder= passwordEncoder;
        this.roleRespository = roleRespository;
        this.cityRepository = cityRepository;
        this.customUserDetailsService = customUserDetailsService;
        this.authenticationManager =authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public void createUser(UserRequestDto userdto) {
       User user = new User();
        City city = cityRepository.findById(userdto.getCityId())
                .orElseThrow(() -> new CityNotFoundException("Invalid City ID: " + userdto.getCityId()));


        Role role = roleRespository.findById(userdto.getRoleId())
                .orElseThrow(() -> new RoleNotFoundException("Invalid Role ID: " + userdto.getRoleId()));
       user.setCity(city);
       user.setRole(role);
       user.setFirstName(userdto.getFirstName());
       user.setMiddleName(userdto.getMiddleName());
       user.setLastName(userdto.getLastName());
       user.setLoginId(userdto.getLoginId());
       user.setPassword(passwordEncoder.encode(userdto.getPassword()));
       user.setCnicNumber(userdto.getCnicNumber());
       user.setEmail(userdto.getEmail());
       user.setUserCell(userdto.getUserCell());
       user.setPhone(userdto.getPhone());
       user.setAddress(userdto.getAddress());
       user.setUserStatus(1);
       user.setAllowExternalAccess(userdto.getAllowExternalAccess());
       user.setPersonalCell(userdto.getPersonalCell());
       user.setPersonalEmail(userdto.getPersonalEmail());
       user.setEmployeeNumber(userdto.getEmployeeNumber());
       user.setParentUsersId(userdto.getParentUsersId());
       try{
           userRepository.save(user);
       } catch (RuntimeException e) {
           throw new DataIntegrityViolationException("Email is Already Exist");
       }



    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        try {
             List<UserResponseDto> users = userRepository.findAllUsersWithRoleAndCity();
              return users;

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("Failed to fetch users", e);
        }
    }

    @Override
    public ResponseEntity<ApiResponse<Object>> LoginUser(UserRequestDto userdto)
    {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userdto.getLoginId(), userdto.getPassword())
            );
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(userdto.getLoginId());
            String jwttoken = jwtService.generateToken(userdto.getLoginId());
            String refreshToken = jwtService.generateRefreshToken(userdto.getLoginId());
            Map<String, String> responseData = new HashMap<>();

            responseData.put("access_token", jwttoken);
            responseData.put("token_type", "bearer");
            responseData.put("expires_in", String.valueOf(jwtService.expiration/1000)); // milliseconds -> seconds
            responseData.put("scope", "read write");
             responseData.put("refresh_token", refreshToken);
            responseData.put("refresh_expires_in", String.valueOf(jwtService.refreshexpiration));

            return ResponseEntity.ok(ApiResponse.success("Token Generated Successfully", Collections.singletonList(responseData)));
        } catch (RuntimeException e) {
        //   log.error("Login failed: {}", e.getMessage());
            System.out.println(e);
           throw new InvalidUsernameAndPassword("Invalid Username password");
        }
     
    }
}
