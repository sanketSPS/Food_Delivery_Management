package Food.Food.Service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Food.Food.Exception.ApiException;
import Food.Food.Dao.UserDao;
import Food.Food.Dto.SignupReqDTO;
import Food.Food.Dto.UserRespDTO;
import Food.Food.Entity.User;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    // depcy
    private final UserDao userDao;
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserRespDTO signUp(SignupReqDTO dto) {
        // 1. check for dup email
        if (userDao.existsByEmail(dto.getEmail()))
            throw new ApiException("Dup Email detected - User exists already!!!!");
        // 2. dto -> entity

        User entity = mapper.map(dto, User.class);
        //3 encrypt password
        entity.setPassword(passwordEncoder.encode(entity.getPassword()));
        //4. save the entity n map persistent entity -> resp dto
        return mapper.map(userDao.save(entity), UserRespDTO.class);
    }


    @Override
    public List<UserRespDTO> getAllUsersByCity(String city) {
        // invoke dao's method
        return userDao.findByMyAddressCity(city) //List<Entity>
                .stream() //Stream<E>
                .map(user -> mapper.map(user, UserRespDTO.class))
                .toList();

    }



}