package Food.Food.Dao;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Food.Food.Entity.Order;
import Food.Food.Entity.OrderStatus;

public interface OrderDao extends JpaRepository<Order, Long> {
    List<Order> findByOrderStatus(OrderStatus orderStatus);

    //list all orders delivered after specified date n time
    List<Order> findByOrderStatusAndDeliveryDateTimeGreaterThan(OrderStatus orderStatus, LocalDateTime dateTime);
}