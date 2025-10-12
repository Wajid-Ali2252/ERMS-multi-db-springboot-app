package ERMS.Project.ERMS.Project.Services;

import ERMS.Project.ERMS.Project.Dto.request.ProductRequestDto;
import ERMS.Project.ERMS.Project.Dto.response.ProductResponseDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface ProductService {
    Boolean addProduct(ProductRequestDto dto);
    List<ProductResponseDto> getAllProducts();
    Boolean updateProduct();
    Boolean deleteProduct();

}
