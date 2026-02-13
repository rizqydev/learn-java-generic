package dev.rizqy.application;

import dev.rizqy.MyData;

public class GenericClassApp {
  public static void main(String[] args) {
    MyData<String> stringMyData = new MyData<String>("22");
    MyData<Integer> integerMyData = new MyData<Integer>(1);

    System.out.println(stringMyData.getData());
    System.out.println(integerMyData.getData());
  }
}
