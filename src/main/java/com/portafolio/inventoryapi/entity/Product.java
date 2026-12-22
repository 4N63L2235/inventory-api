package com.portafolio.inventoryapi.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(unique=true) private String sku;
    @NotBlank private String name;
    private String description;
    @DecimalMin("0.00") @Column(precision=12,scale=2) private BigDecimal price;
    @Min(0) private int stock;
    @Min(0) private int minimumStock;
    public Product() {}
    public Product(String sku,String name,String description,BigDecimal price,int stock,int minimumStock){this.sku=sku;this.name=name;this.description=description;this.price=price;this.stock=stock;this.minimumStock=minimumStock;}
    public Long getId(){return id;} public String getSku(){return sku;} public void setSku(String v){sku=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;} public int getStock(){return stock;} public void setStock(int v){stock=v;} public int getMinimumStock(){return minimumStock;} public void setMinimumStock(int v){minimumStock=v;}
}
