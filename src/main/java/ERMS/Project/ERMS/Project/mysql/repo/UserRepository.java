

package ERMS.Project.ERMS.Project.mysql.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ERMS.Project.ERMS.Project.mysql.entity.User;
import java.util.*;
@Repository
public interface UserRepository extends JpaRepository<User,Integer> {


//    Optional<User> findByuserName(String userName);
}