package ERMS.Project.ERMS.Project.Dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductRequestDto {


    private Long Id;
    @NotBlank(message = "Product Name is required")
    private  String productName;
    @NotBlank(message = "Product Code is required")
    private String code;
    @NotBlank(message = "Product Descrption is required")
    private String description;
    @NotNull(message = "Product Price is required")
    private Double price;
    @NotNull(message = "Product Qty is required")
    private Integer qty;
    @NotNull(message = "Product Category is required")
    private  Integer category;
   // private Boolean status;


    public  ProductRequestDto(Long id,String name,String code,String desc,Double price,Integer qty,Integer category,Boolean status)
    {
        this.Id =id;
        this.productName=name;
        this.code=code;
        this.description=desc;
        this.price=price;
        this.qty=qty;
        this.category=category;
       // this.status=status;
    }

    public Integer getCategory() {
        return category;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = qty;
    }

//    public Boolean getStatus() {
//        return status;
//    }
//
//    public void setStatus(Boolean status) {
//        this.status = status;
//    }
}
