package Food.Food.Service;

import java.util.List;

import Food.Food.Dto.SignupReqDTO;
import Food.Food.Dto.UserRespDTO;

public interface UserService {


    UserRespDTO signUp(SignupReqDTO dto);


    //get users by city
    List<UserRespDTO> getAllUsersByCity(String city);
}