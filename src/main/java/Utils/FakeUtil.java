package Utils;

import com.github.javafaker.Faker;

public class FakeUtil {
    public static void main(String[] args) {
        Faker faker = new Faker();

        // Generate random data
        System.out.println("Name: " + faker.name().fullName());
        System.out.println("First Name: " + faker.name().firstName());
        System.out.println("Last Name: " + faker.name().lastName());
        System.out.println("Email: " + faker.internet().emailAddress());
        System.out.println("Phone: " + faker.phoneNumber().cellPhone());
        System.out.println("City: " + faker.address().city());
        System.out.println("Country: " + faker.address().country());
        System.out.println("Random Animal: " + faker.animal().name());
    }
}
