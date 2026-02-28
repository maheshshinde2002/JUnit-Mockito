package org.example.services;

import org.junit.jupiter.api.*;


public class CalculateServiceTests5 {



    //excute logic before all test cases

    @BeforeAll
    public static void init(){
        System.out.println("This is single time logic");
    }

    @AfterAll
    public  static  void cleanup(){
        System.out.println("After all test cases ");
    }

    @BeforeEach
    public  void eachTestCase(){
        System.out.println("with every test case");
    }

    @AfterEach
    public  void afterTestCase(){
        System.out.println("after every test case ");

    }


    @Test
    @DisplayName("This is custom")       //used to to custom name to test case
    public  void addTwoNo(){
        System.out.println("First test case");
       int actualResult= CalculateService.addTwoNo(10,20);
        int expectedResult=30;
        Assertions.assertEquals(expectedResult,actualResult,"Test Failed ");
    }

    @Test
//    @Disabled                //used to skip or ignore the test clas sor method
    public  void sumAnyNo(){
        System.out.println("Second test case");
        int result=CalculateService.sumAnyNo(10,30,20);
        int expectedResult=60;
        Assertions.assertEquals(expectedResult,result,"Test Fails ");

    }

}
