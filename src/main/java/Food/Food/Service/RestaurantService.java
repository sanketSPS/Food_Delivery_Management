package Food.Food.Service;

import java.util.List;

import Food.Food.Dto.AddRestaurantDTO;
import Food.Food.Dto.ApiResponse;
import Food.Food.Dto.RestaurantMenuDTO;
import Food.Food.Dto.RestaurantRespDTO;

public interface RestaurantService {
    List<RestaurantRespDTO> getAllRestaurants();
    ApiResponse deleteRestaurantDetail(Long restaurantId);
    RestaurantRespDTO getRestaurantDetails(Long id);
    ApiResponse updateDetails(Long id, AddRestaurantDTO restaurant);
    ApiResponse addNewRestaurant(AddRestaurantDTO transientRestaurant);
    RestaurantMenuDTO getCompleteDetails(Long restaurantId);
}
