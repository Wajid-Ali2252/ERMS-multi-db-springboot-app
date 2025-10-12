package ERMS.Project.ERMS.Project.mysql.repo;

import ERMS.Project.ERMS.Project.mysql.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface RoleRespository extends JpaRepository<Role,Integer> {

    @Override
    Optional<Role> findById(Integer integer);
}
