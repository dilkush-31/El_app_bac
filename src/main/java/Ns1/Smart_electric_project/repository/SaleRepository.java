package Ns1.Smart_electric_project.repository;
import java.time.LocalDateTime;
import Ns1.Smart_electric_project.entity.Sale;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface SaleRepository extends MongoRepository<Sale, String> {

    List<Sale> findAllByOrderBySaleDateDesc();

    List<Sale> findByProductId(String productId);
    List<Sale> findBySaleDateBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}
