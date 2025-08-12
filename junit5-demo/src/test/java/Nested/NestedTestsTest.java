package Nested;

import com.github.Customer;
import com.github.Gender;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;


//按功能或场景分组测试，提高可读性和可维护性。
//可以为每个嵌套类单独设置初始化和清理逻辑。
//便于测试复杂对象或流程的不同阶段。
public class NestedTestsTest {
    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Smith";

    @Nested
    class BuilderTest {
        private String MIDDLE_NAME = "Michael";

        @Test
        void customerBuilder() throws ParseException {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy");
            Date customerDate = simpleDateFormat.parse("04-21-2019");
            
            Customer customer = new Customer.Builder(
                    Gender.MALE, FIRST_NAME, LAST_NAME)
                    .withMiddleName(MIDDLE_NAME)
                    .withBecomeCustomer(customerDate)
                    .build();
            
            assertAll(() -> {
                        assertEquals(Gender.MALE, customer.getGender());
                        assertEquals(FIRST_NAME, customer.getFirstName());
                        assertEquals(LAST_NAME, customer.getLastName());
                        assertEquals(MIDDLE_NAME, customer.getMiddleName());
                        assertEquals(customerDate, customer.getBecomeCustomer());
                    }
            );
        }
    }

    @Nested
    class CustomerHashCodeTest {
        @Test
        void testHashCodeForSameCustomer() throws ParseException {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy");
            Date customerDate = simpleDateFormat.parse("04-21-2019");
            
            Customer customer1 = new Customer.Builder(
                    Gender.FEMALE, "Alice", "Johnson")
                    .withMiddleName("Bob")
                    .withBecomeCustomer(customerDate)
                    .build();
            
            Customer customer2 = new Customer.Builder(
                    Gender.FEMALE, "Alice", "Johnson")
                    .withMiddleName("Bob")
                    .withBecomeCustomer(customerDate)
                    .build();
            
            assertEquals(customer1.hashCode(), customer2.hashCode());
        }
        
        @Test
        void testHashCodeForDifferentCustomers() throws ParseException {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-yyyy");
            Date customerDate = simpleDateFormat.parse("04-21-2019");
            
            Customer customer1 = new Customer.Builder(
                    Gender.MALE, "John", "Smith")
                    .withMiddleName("Michael")
                    .withBecomeCustomer(customerDate)
                    .build();
            
            Customer customer2 = new Customer.Builder(
                    Gender.FEMALE, "Alice", "Johnson")
                    .withMiddleName("Bob")
                    .withBecomeCustomer(customerDate)
                    .build();
            
            assertNotEquals(customer1.hashCode(), customer2.hashCode());
        }
    }
}