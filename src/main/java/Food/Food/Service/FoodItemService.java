package Food.Food.Service;

import Food.Food.Dto.ApiResponse;
import Food.Food.Dto.FoodItemDTO;

public interface FoodItemService {
    ApiResponse addFoodItemToRestaurant(Long restaurantId, FoodItemDTO dto);
}