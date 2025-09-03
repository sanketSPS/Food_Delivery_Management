package Food.Food.Service;

import java.util.List;

import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;

import Food.Food.Dto.ApiResponse;
import Food.Food.Dto.OrderResponse;
import Food.Food.Dto.PlaceOrderDTO;

public interface OrderService {

    OrderResponse placeOrder(PlaceOrderDTO dto);

    ApiResponse cancelOrder(Long orderId);

    List<OrderDto> findAllDeliveredOrdersWithinSpecifiedTime(int hours);

}