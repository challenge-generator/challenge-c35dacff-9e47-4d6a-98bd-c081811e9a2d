package infrastructure.repositories;

import domain.models.Product;
import domain.ports.ProductRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final JpaRepository<Product, Long> jpaRepository;

    public ProductRepositoryImpl(JpaRepository<Product, Long> jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Product save(Product product) {
        return jpaRepository.save(product);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Product> findByName(String name) {
        return jpaRepository.findAll().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}