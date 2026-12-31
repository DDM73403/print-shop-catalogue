package pl.vistula.printhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.vistula.printhub.model.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryIgnoreCase(String category);
}