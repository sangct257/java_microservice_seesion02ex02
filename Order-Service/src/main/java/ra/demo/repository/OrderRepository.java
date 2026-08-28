package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{
}
