package ERMS.Project.ERMS.Project.oracle.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ERMS.Project.ERMS.Project.oracle.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Long,Employee> {
    
}
