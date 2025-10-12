package ERMS.Project.ERMS.Project.mysql.repo;

import ERMS.Project.ERMS.Project.mysql.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<ProductCategory,Integer> {

}
