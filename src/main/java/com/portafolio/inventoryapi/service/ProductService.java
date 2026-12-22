package com.portafolio.inventoryapi.service;
import com.portafolio.inventoryapi.entity.*;
import com.portafolio.inventoryapi.repository.*;
import com.portafolio.inventoryapi.dto.*;
import com.portafolio.inventoryapi.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.*;
import java.math.BigDecimal;

@Service
public class ProductService {
 private final ProductRepository repository;
 public ProductService(ProductRepository repository){this.repository=repository;}
 public ProductResponse create(ProductRequest r){if(repository.findBySku(r.sku()).isPresent())throw new IllegalArgumentException("El SKU ya existe");return response(repository.save(new Product(r.sku(),r.name(),r.description(),r.price(),r.stock(),r.minimumStock())));}
    public List<ProductResponse> all(){return repository.findAll().stream().map(this::response).toList();}
    public ProductResponse get(Long id){return response(repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Producto no encontrado")));}
    public ProductResponse update(Long id,ProductRequest r){Product p=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Producto no encontrado"));repository.findBySku(r.sku()).filter(x->!x.getId().equals(id)).ifPresent(x->{throw new IllegalArgumentException("El SKU ya existe");});p.setSku(r.sku());p.setName(r.name());p.setDescription(r.description());p.setPrice(r.price());p.setStock(r.stock());p.setMinimumStock(r.minimumStock());return response(repository.save(p));}
    public ProductResponse addStock(Long id,int quantity){Product p=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Producto no encontrado"));p.setStock(p.getStock()+quantity);return response(repository.save(p));}
    public ProductResponse removeStock(Long id,int quantity){Product p=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Producto no encontrado"));if(p.getStock()<quantity)throw new IllegalArgumentException("Stock insuficiente");p.setStock(p.getStock()-quantity);return response(repository.save(p));}
    public List<ProductResponse> search(String q){return repository.findByNameContainingIgnoreCase(q).stream().map(this::response).toList();}
    public List<ProductResponse> lowStock(){return repository.findAll().stream().filter(p->p.getStock()<=p.getMinimumStock()).map(this::response).toList();}
    public void delete(Long id){if(!repository.existsById(id))throw new ResourceNotFoundException("Producto no encontrado");repository.deleteById(id);}
    private ProductResponse response(Product p){return new ProductResponse(p.getId(),p.getSku(),p.getName(),p.getDescription(),p.getPrice(),p.getStock(),p.getMinimumStock(),p.getStock()<=p.getMinimumStock());}
}
