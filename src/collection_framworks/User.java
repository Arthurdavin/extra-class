package collection_framworks;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;
@Getter
@Setter
@ToString
public class User {

    private Long id;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String password;
    private String phone;
    private LocalDate dateOfBirth;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Gender gender;
    private Address address;

    public  enum Gender{
        MALE,FEMALE,OTHER
    }

    public User(String firstName, String lastName, String userName, Gender gender, String email, String phone, String password, LocalDate dateOfBirth, Address address) {
        this.id = new Random().nextLong(99);
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

}
