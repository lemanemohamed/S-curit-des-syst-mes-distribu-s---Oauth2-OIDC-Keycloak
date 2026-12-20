package enset.ma.orderservice.repositories;

import enset.ma.orderservice.entites.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}