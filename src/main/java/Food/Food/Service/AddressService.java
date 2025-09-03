package Food.Food.Service;

import Food.Food.Dto.AddressDTO;
import Food.Food.Dto.ApiResponse;

public interface AddressService {
    ApiResponse assignAddress(Long userId, AddressDTO dto);

    AddressDTO getUserAddress(Long userId);
}