package Ns1.Smart_electric_project.repository;
import Ns1.Smart_electric_project.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ProductRepository extends MongoRepository<Product,String>{
    List<Product> findByProductNameContainingIgnoreCaseOrBrandContainingIgnoreCaseOrCategoryContainingIgnoreCase(
            String productName,
            String brand,
            String category
    );
    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByQuantityLessThanEqual(Integer quantity);


}
