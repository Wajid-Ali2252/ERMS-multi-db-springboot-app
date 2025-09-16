//package ERMS.Project.ERMS.Project.ServicesImp;
//
//import ERMS.Project.ERMS.Project.mysql.entity.User;
//import ERMS.Project.ERMS.Project.mysql.repo.UserRepository;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import java.util.Collection;
//import java.util.Collections;
//import  org.springframework.security.core.userdetails.User.UserBuilder;
//import java.util.List;
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
//
//    private final UserRepository userRepository;
//
//    public CustomUserDetailsService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//
////        User appUser = userRepository.findByuserName(username)
////                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
////
////
////        return new org.springframework.security.core.userdetails.User(
////                appUser.getLoginId(),
////                appUser.getPassword(),
////                Collections.emptyList()
////        );
////    }
//}