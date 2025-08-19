package uz.tuit;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;

import java.time.Duration;
import java.util.Map;
import java.util.Random;

@DisplayName(value = "Savatcha uchun testlar")
@DisplayNameGeneration(DisplayNameGenerator.Simple.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BasketTests {

    Basket basket;

    @BeforeEach
    public void before(){
        basket = new Basket();
    }


    @Test
    @DisplayName(value = "Basketga element qo'shish testi")
    @Order(1)
    public void addTest(){

        BasketItem basketItem = new BasketItem(
                1, "Olma", 1.5, 12
        );

        basket.addItem(basketItem);

        Map<Integer, BasketItem> items = basket.getItems();

        Assertions.assertEquals(1, items.size());

    }

    @Test
    @DisplayName(value = "Basketga element qo'shish agar qiymat 0 bo'lib qolsa")
    @Order(2)
    public void addTestZeroAmount(){

        BasketItem basketItem = new BasketItem(
                1, "Olma", 1.5, 0
        );

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            basket.addItem(basketItem);
        });
    }

    @Test
    @DisplayName(value = "Basketga element qo'shish agar id null bo'lib qolsa")
    @Order(3)
    public void addTestIdNull(){

        BasketItem basketItem = new BasketItem(
                null, "Olma", 1.5, 10
        );

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            basket.addItem(basketItem);
        });
    }

    @Test
    @DisplayName(value = "Basketga element qo'shishda sarflanadigan vaqt")
    @Order(4)
    public void addToBasketTimeOut(){

        Assertions.assertTimeout(Duration.ofMillis(3000),()->{
            BasketItem basketItem = new BasketItem(
                    1, "Olma", 1.5, 10
            );
            basket.addItem(basketItem);
        });
    }

    @Test
    @DisplayName(value = "Basketdan yo'q id li element o'chirish")
    @Order(5)
    public void removeItemTestThrows(){

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            basket.removeItem(1);
        });

    }

    @Test
    @DisplayName(value = "Basketdan element o'chirish")
    @Order(6)
    public void removeItemTest(){

        BasketItem basketItem = new BasketItem(
                1, "Alma", 1.5, 10
        );
        basket.addItem(basketItem);

        basket.removeItem(1);

        Assertions.assertTrue(basket.getItems().isEmpty());


    }

    @Test
    @Disabled
    public void disabeTest(){
        System.out.println("Disable test");
    }

    @Test
    @EnabledIf(value = "testCondition")
    public void a(){
        System.out.println("testCondition");
    }

    public boolean testCondition(){
        return false;
    }

    @EnabledOnOs(OS.WINDOWS)
    @Test
    public void osTest(){
        System.out.println("Ishladi");
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_25)
    public void jreVersionTest(){
        System.out.println("JRE version");
    }





}
