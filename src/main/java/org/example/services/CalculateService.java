package org.example.services;

public class CalculateService {


public static int addTwoNo(int a,int b){
    return  a+b;
}

public static  int productTwoNo(int a, int b){
    return  a*b;
}

public  static double divideTwoNo(int a, int b){

    return a/b;
}

public static int sumAnyNo(int... num){
    int s=0;
    for(int n:num){
        s=s+n;
    }
    return  s;
}

}
