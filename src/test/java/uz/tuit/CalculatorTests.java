package uz.tuit;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Random;
import java.util.stream.Stream;

public class CalculatorTests {

    Calculator calculator;

    @BeforeEach
    public void before(){
        System.out.println("Ishladi:  ");
        calculator = new Calculator();
    }

    @AfterEach
    public void after(){
        System.out.println("After");
    }

    @Test
    public void sumTest(){

        int p1 = 1;
        int p2 = 2;
        int expected=3;
        int sum = calculator.sum(p1, p2);  // Step 2 Line:(12-15) Execute
        Assertions.assertEquals(expected,sum); // Step 3 Assert
    }

    @Test
    public void multiplyTest(){

        int p1 = 10;
        int p2 = 20;
        int expected=200;
        int sum = calculator.multiply(p1, p2);
        Assertions.assertEquals(expected,sum);
    }

    @RepeatedTest(10)
    public void repeatedTest(){
        Random random = new Random();
        int a = random.nextInt(1,100);
        int b = random.nextInt(1,200);

        int sum = calculator.sum(a, b);
        Assertions.assertEquals(a+b,sum);
    }

    @ValueSource(ints = {1,2,3,4,5,6,7,8,9,10})
    @ParameterizedTest
    public void valueSourceTest(Integer num){

        int sum = calculator.sum(num, num);
        Assertions.assertEquals(num+num,sum);

    }

    @ParameterizedTest
    @MethodSource("sumSource")
    public void methodSourceTest(SumSource sumSource){
        int sum = calculator.sum(sumSource.a, sumSource.b);
        Assertions.assertEquals(sumSource.a+sumSource.b, sum);
    }

    static Stream<SumSource> sumSource(){
        return Stream.of(
                new SumSource(1, 10),
                new SumSource(2,4),
                new SumSource(2,-4),
                new SumSource(2,0)
        );
    }


    record SumSource(int a,int b){

    }


    // CSV Test
    @ParameterizedTest
    @CsvSource({
            "0,1,1",
            "2,3,5",
            "4,5,9"
        })
    public void scvTest(int a, int b, int expected){
        Assertions.assertEquals(expected,calculator.sum(a,b));
    }




}
