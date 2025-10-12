package ERMS.Project.ERMS.Project.Dto.response;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
        "productId",
        "productName",
        "productCode",
        "productDesc",
        "productPrice",
        "productQty",
        "productCategory",
        "productStatus",


})
public interface ProductResponseDto {
     Integer  getproductId();
     String getproductName();
     String getproductCode();
     String getproductDesc();
     Double getproductPrice();
     Integer getproductQty();
     String getproductCategory();
     Boolean getproductStatus();

}
