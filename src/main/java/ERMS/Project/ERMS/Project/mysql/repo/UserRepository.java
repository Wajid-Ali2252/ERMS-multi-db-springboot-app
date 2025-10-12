

package ERMS.Project.ERMS.Project.mysql.repo;

import ERMS.Project.ERMS.Project.Dto.response.UserResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ERMS.Project.ERMS.Project.mysql.entity.User;
import java.util.*;
@Repository
public interface UserRepository extends JpaRepository<User,Integer> {


    Optional<User> findByloginId(String loginId);
    @Query("""
        SELECT 
            u.firstName AS firstName,
            u.middleName AS middleName,
            u.lastName AS lastName,
            u.loginId AS loginId,
            u.employeeNumber AS employeeNumber,
            u.cnicNumber AS cnicNumber,
            u.email AS email,
            u.personalEmail AS personalEmail,
            u.phone AS phone,
            u.personalCell AS personalCell,
            u.userCell AS userCell,
            u.address AS address,
            c.cityName AS cityName,
            u.allowExternalAccess AS allowExternalAccess,
            r.RoleName AS roleName,
            u.userStatus AS userStatus,
            u.usersId AS usersId,
            u.lastLogin AS lastLogin
        FROM User u
         JOIN u.city c
         JOIN u.role r
    """)
    List<UserResponseDto> findAllUsersWithRoleAndCity();

}