package ru.pro;

import ru.pro.annotations.AfterSuite;
import ru.pro.annotations.AfterTest;
import ru.pro.annotations.BeforeSuite;
import ru.pro.annotations.BeforeTest;
import ru.pro.annotations.CsvSource;
import ru.pro.annotations.Test;

import static ru.pro.annotations.Test.PriorityValue.*;
import static ru.pro.annotations.Test.PriorityValue.VALUE_10;

public class AppTest {

    @BeforeSuite
    public static void before() {
        System.out.println("Before suite");
    }

    @AfterSuite
    public static void after() {
        System.out.println("After suite");
    }

    @BeforeTest
    public static void beforeTest() {
        System.out.println("before Test");
    }

    @AfterTest
    public static void afterTest() {
        System.out.println("After Test");
    }

    @Test(priority = VALUE_1)
    public void test1() {
        System.out.println("Test 1");

    }

    @Test(priority = VALUE_2)
    public void test2() {
        System.out.println("Test 2");
    }

    @Test(priority = VALUE_3)
    public void test3() {
        System.out.println("Test 3");
    }

    @Test(priority = VALUE_4)
    public void test4() {
        System.out.println("Test 4");
    }

    @Test(priority = VALUE_5)
    public void test5() {
        System.out.println("Test 5");
    }

    @Test(priority = VALUE_5)
    public void test5_2() {
        System.out.println("Test 5");
    }

    @Test(priority = VALUE_6)
    public void test6() {
        System.out.println("Test 6");
    }

    @Test(priority = VALUE_7)
    public void test7() {
        System.out.println("Test 7");
    }

    @Test(priority = VALUE_8)
    public void test8() {
        System.out.println("Test 8");
    }

    @Test(priority = VALUE_9)
    public void test9() {
        System.out.println("Test 9");
    }

    @Test(priority = VALUE_10)
    public void test10() {
        System.out.println("Test 10");
    }

    @CsvSource("10, Hello, true")
    public void testCsvSource(Integer a, String b, boolean c) {
        System.out.printf("Integer: %s String: %s Boolean: %s%n", a, b, c);
    }
}
