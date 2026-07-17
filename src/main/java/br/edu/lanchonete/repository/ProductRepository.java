package br.edu.lanchonete.repository;

import br.edu.lanchonete.model.Product;
import br.edu.lanchonete.model.ProductCategory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    
    // Método customizado para buscar produtos filtrados por categoria (SUCO, LANCHE, PIZZA)
    List<Product> findByCategory(ProductCategory category);
}
