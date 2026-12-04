// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application.controllers;

import application.dto.ProductRequest;
import application.dto.ProductResponse;
import application.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }
}