package Food.Food.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import Food.Food.Entity.FoodItem;

public interface FoodItemDao extends JpaRepository<FoodItem, Long> {

}