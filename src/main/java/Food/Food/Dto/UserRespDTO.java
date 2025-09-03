package Food.Food.Dto;

import java.time.LocalDate;

import Food.Food.Entity.UserRole;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRespDTO extends BaseDTO{
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dob;
    private UserRole userRole;
    private double subscriptionAmount;

}