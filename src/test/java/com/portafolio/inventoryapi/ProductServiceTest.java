
package com.portafolio.inventoryapi.service;

import com.portafolio.inventoryapi.dto.ProductRequest;
import com.portafolio.inventoryapi.dto.ProductResponse;
import com.portafolio.inventoryapi.entity.Product;
import com.portafolio.inventoryapi.exception.ResourceNotFoundException;
import com.portafolio.inventoryapi.repository.ProductRepository;
import com.portafolio.inventoryapi.service.ProductService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private ProductRequest request(
            String sku,
            String name,
            String description,
            BigDecimal price,
            int stock,
            int minimumStock) {
        return new ProductRequest(
                sku, name, description, price, stock, minimumStock
        );
    }

    private Product product(int stock, int minimumStock) {
        return new Product(
                "PROD-001",
                "Teclado Logitech",
                "Teclado USB",
                new BigDecimal("350.00"),
                stock,
                minimumStock
        );
    }

    @Test
    void shouldCreateProduct() {
        ProductRequest request = request(
                "PROD-001", "Teclado Logitech", "Teclado USB",
                new BigDecimal("350.00"), 20, 5
        );

        when(repository.findBySku("PROD-001"))
                .thenReturn(Optional.empty());

        when(repository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse response = service.create(request);

        assertNotNull(response);
        assertEquals("PROD-001", response.sku());
        assertEquals("Teclado Logitech", response.name());
        assertEquals(20, response.stock());
        assertFalse(response.lowStock());

        verify(repository).save(any(Product.class));
    }

    @Test
    void shouldRejectDuplicateSkuWhenCreatingProduct() {
        when(repository.findBySku("PROD-001"))
                .thenReturn(Optional.of(product(20, 5)));

        ProductRequest request = request(
                "PROD-001", "Otro teclado", "Descripción",
                new BigDecimal("200.00"), 10, 3
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.create(request)
        );

        verify(repository, never()).save(any(Product.class));
    }

    @Test
    void shouldReturnAllProducts() {
        when(repository.findAll())
                .thenReturn(List.of(product(20, 5)));

        List<ProductResponse> response = service.all();

        assertEquals(1, response.size());
        assertEquals("PROD-001", response.get(0).sku());

        verify(repository).findAll();
    }

    @Test
    void shouldGetProductById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(product(20, 5)));

        ProductResponse response = service.get(1L);

        assertEquals("PROD-001", response.sku());
        assertEquals(20, response.stock());

        verify(repository).findById(1L);
    }

    @Test
    void shouldUpdateProduct() {
        Product existing = product(20, 5);

        ProductRequest request = request(
                "PROD-001", "Teclado actualizado", "Nuevo teclado",
                new BigDecimal("400.00"), 15, 4
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repository.findBySku("PROD-001"))
        .thenReturn(Optional.empty());

        when(repository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse response = service.update(1L, request);

        assertEquals("Teclado actualizado", response.name());
        assertEquals(new BigDecimal("400.00"), response.price());
        assertEquals(15, response.stock());

        verify(repository).save(existing);
    }

    @Test
    void shouldAddStock() {
        Product existing = product(10, 5);

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse response = service.addStock(1L, 5);

        assertEquals(15, response.stock());

        verify(repository).save(existing);
    }

    @Test
    void shouldRemoveStock() {
        Product existing = product(20, 5);

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse response = service.removeStock(1L, 5);

        assertEquals(15, response.stock());

        verify(repository).save(existing);
    }

    @Test
    void shouldRejectRemovingMoreStockThanAvailable() {
        Product existing = product(3, 5);

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.removeStock(1L, 5)
        );

        verify(repository, never()).save(any(Product.class));
    }

    @Test
    void shouldIdentifyProductsWithLowStock() {
        Product lowStockProduct = product(3, 5);
        Product normalStockProduct = new Product(
                "PROD-002", "Mouse", "Mouse USB",
                new BigDecimal("150.00"), 20, 5
        );

        when(repository.findAll())
                .thenReturn(List.of(lowStockProduct, normalStockProduct));

        List<ProductResponse> response = service.lowStock();

        assertEquals(1, response.size());
        assertEquals("PROD-001", response.get(0).sku());
        assertTrue(response.get(0).lowStock());
    }

    @Test
    void shouldDeleteProduct() {
        when(repository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> service.delete(1L));

        verify(repository).deleteById(1L);
    }
}

