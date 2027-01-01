package pl.vistula.printhub.service;

import org.springframework.stereotype.Service;
import pl.vistula.printhub.exception.ProductNotFoundException;
import pl.vistula.printhub.model.Product;
import pl.vistula.printhub.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;

    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public List<Product> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product create(Product product) {

        product.setId(null);
        return repository.save(product);
    }

    public Product update(Long id, Product newData) {
        Product existing = findById(id);
        existing.setName(newData.getName());
        existing.setCategory(newData.getCategory());
        existing.setPrice(newData.getPrice());
        existing.setDetails(newData.getDetails());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }

}