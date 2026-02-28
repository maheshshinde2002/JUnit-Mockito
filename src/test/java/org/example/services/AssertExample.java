package org.example.services;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssertExample {

// assertion :- means validating actual and expected results are equals or not

    //Assertions  class

    @Test
    public  void test1(){
        System.out.println("Testing some asertion method ");
        float actual=12;
        float expected=12.0f;

        //Overrloaded
        Assertions.assertEquals(expected,actual);
//
//        int []actualIntArray={1,2,3,4};
//        int []expectedIntArray={1,2,3,4};
//        Assertions.assertArrayEquals(expectedIntArray,actualIntArray);
//
        //assertSame :- used to check object equality

//        String name=new String("xyz");
//        String expectedName=new String("xyz");
//        Assertions.assertSame(expected,name);

    }

}
