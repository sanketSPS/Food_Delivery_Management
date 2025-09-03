package Food.Food.Service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Food.Food.Exception.ResourceNotFoundException;
import Food.Food.Dao.FoodItemDao;
import Food.Food.Dao.RestaurantDao;
import Food.Food.Dto.ApiResponse;
import Food.Food.Dto.FoodItemDTO;
import Food.Food.Entity.FoodItem;
import Food.Food.Entity.Restaurant;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class FoodItemServiceImpl implements FoodItemService {
    //depcy
    private final FoodItemDao foodItemDao;
    private final ModelMapper modelMapper;
    private final RestaurantDao restaurantDao;

    @Override
    public ApiResponse addFoodItemToRestaurant(Long restaurantId,
                                               FoodItemDTO dto) {
        // 1. get restaurant from its id - MUST
        Restaurant restaurantEntity=
                restaurantDao.findById(restaurantId).orElseThrow(() ->
                        new ResourceNotFoundException("Invalid restaurant id - Food Item can't be added!!!!"));
        //1.5 TO DO - add validation rule - for dup checking
        //restaurantEntity : persistent
        //2. map food item dto -> entity
        FoodItem foodItemEntity = modelMapper.map(dto, FoodItem.class);
        //3. Establish bi dir association between entities Restaurant 1 <---> * FoodItem
        restaurantEntity.addFoodItem(foodItemEntity);
        //no need to explicitl call dao.save - cascadeType.ALL
        return new ApiResponse("New food item added to the restaurant");
    }

}