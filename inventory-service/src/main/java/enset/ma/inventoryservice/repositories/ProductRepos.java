package enset.ma.inventoryservice.repositories;

import enset.ma.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepos extends JpaRepository<Product,String> {
}
