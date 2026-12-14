package TestData;

import com.github.javafaker.Faker;

import java.util.Locale;

public class UserData {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    
    //The only constructor. Use random()
    private UserData(String firstName, String lastName, String email, String password){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;

    }

    // A new random user, used when registering.
    public static UserData random(){
        Faker faker = new Faker();
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = (firstName + "." + lastName)
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9.]", "")
                + faker.number().numberBetween(100, 999)
                + "@gmail.com";
        return new UserData(firstName, lastName, email, "@12345678");

    }

    // A saved user read from the database. Login only needs the email and password.
    public static UserData forLogin(String email, String password){

        return new UserData("", "", email, password);

    }


    public String getFirstName(){
        return firstName;

    }
    public String getLastName(){
        return lastName;

    }
    public String getEmail(){
        return email;

    }
    public String getPassword(){
        return password;

    }
}
