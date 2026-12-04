// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application.services;

import application.dto.ProductRequest;
import application.dto.ProductResponse;
import application.validators.ProductValidator;
import domain.models.Product;
import domain.ports.ProductRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductValidator productValidator;

    public ProductService(ProductRepository productRepository, ProductValidator productValidator) {
        this.productRepository = productRepository;
        this.productValidator = productValidator;
    }

    public ProductResponse createProduct(ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }
}