package OrderManagement.og.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import OrderManagement.og.entity.Order;
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
