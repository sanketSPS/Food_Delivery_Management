package Food.Food.Service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Food.Food.Exception.ResourceNotFoundException;
import Food.Food.Dao.AddressDao;
import Food.Food.Dao.UserDao;
import Food.Food.Dto.AddressDTO;
import Food.Food.Dto.ApiResponse;
import Food.Food.Entity.Address;
import Food.Food.Entity.User;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressDao addressDao;
    private final UserDao userDao;
    private ModelMapper mapper;

    @Override
    public ApiResponse assignAddress(Long userId, AddressDTO dto) {
        // 1. get UserEntityby its id
        User userEntity = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid UserEntityid - can;t link UserEntityaddress!!!!!"));
        // userEntity : persistent
        // 2. Check if address already exists - if yes update it
        Address addressEntity = userEntity.getMyAddress();
        if (addressEntity != null) {
            mapper.map(dto, addressEntity);
            return new ApiResponse("address updated ....");
        }
        // 3 .  new address, so link it to UserEntity.
        //map adr dto -> adr entity
        Address adrEntity = mapper.map(dto, Address.class);
        // 3 establish uni dir asso between entities : UserEntity1--->1 Address
        userEntity.setMyAddress(adrEntity);// modifying state of persistent entity
        return new ApiResponse("address linked to UserEntity....");
    }// no run time exc -> tx.commit -> session.flush -> DML -> insert - adr , update
    // - users -> close

    @Override
    public AddressDTO getUserAddress(Long userId) {
        Address address = addressDao.fetchUserAddress(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid UserEntityid or address not yet assigned !!!!"));
        return mapper.map(address, AddressDTO.class);
    }

}