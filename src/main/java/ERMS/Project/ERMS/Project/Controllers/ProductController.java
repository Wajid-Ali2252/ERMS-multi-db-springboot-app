package ERMS.Project.ERMS.Project.Controllers;

import ERMS.Project.ERMS.Project.Dto.request.ProductRequestDto;
import ERMS.Project.ERMS.Project.Dto.response.ApiResponse;
import ERMS.Project.ERMS.Project.ServicesImp.ProducServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequestMapping("api/v1/product")
public class ProductController {

    private final ProducServiceImpl producServiceImpl;
    public ProductController( ProducServiceImpl producServiceImpl)
    {
        this.producServiceImpl =producServiceImpl;
    }

    @PostMapping("/add-product")
    public ResponseEntity<ApiResponse> addproduct(@Valid @RequestBody ProductRequestDto productDto)
    {
        System.out.println("work");
      Boolean savedProduct =  producServiceImpl.addProduct(productDto);
      if(savedProduct == true)
      {
          return ResponseEntity.ok(ApiResponse.success("Product Created Sucessfully", Collections.emptyList()));
      }
        return   ResponseEntity.ok(ApiResponse.error("Product not created", Collections.emptyList()));

    }
}
