package ERMS.Project.ERMS.Project.mysql.repo;

import ERMS.Project.ERMS.Project.mysql.entity.Options;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OptionsRepository extends JpaRepository<Options,Integer> {
    @Override
    Optional<Options> findById(Integer integer);
}
