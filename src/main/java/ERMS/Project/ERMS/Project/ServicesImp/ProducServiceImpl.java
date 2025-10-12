package ERMS.Project.ERMS.Project.ServicesImp;


import ERMS.Project.ERMS.Project.Dto.request.ProductRequestDto;
import ERMS.Project.ERMS.Project.Dto.response.ProductResponseDto;
import ERMS.Project.ERMS.Project.Exceptions.CategoryNotFound;
import ERMS.Project.ERMS.Project.Services.ProductService;
import ERMS.Project.ERMS.Project.mysql.entity.Product;
import ERMS.Project.ERMS.Project.mysql.entity.ProductCategory;
import ERMS.Project.ERMS.Project.mysql.repo.CategoryRepository;
import ERMS.Project.ERMS.Project.mysql.repo.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import  java.util.List;


@Service

public class ProducServiceImpl implements ProductService {

    private CategoryRepository categoryRepository;
    private ProductRepository productRepository;

    public ProducServiceImpl(CategoryRepository categoryRepository,ProductRepository productRepository)
    {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public Boolean addProduct(ProductRequestDto dto) {
        Product product = new Product();

        ProductCategory cat = categoryRepository.findById(dto.getCategory()).orElseThrow(() -> new CategoryNotFound("Category Not found :"+dto.getCategory()));
        product.setProductName(dto.getProductName());
        product.setCode(dto.getCode());
        product.setCategory(cat);
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQty(dto.getQty());
        product.setStatus(true);
        try {
            productRepository.save(product);
            return true;
        } catch (Exception e) {
        //    log.error("Error while saving product", e);
            return false;
        }

    }
    @Override
    public List<ProductResponseDto> getAllProducts()
    {
        return  null;
    }
    @Override
    public Boolean updateProduct() {
      return  false;
    }
    @Override
    public Boolean deleteProduct() {
        return  false;
    }
}
