package dev.rizqy.application;

import dev.rizqy.MyData;

public class CovariantApp {
  public static void main(String[] args) {
    MyData<String> stringMyData = new MyData<String>("Rizqy");

  
    process(stringMyData);
  }

  public static void process(MyData<? extends Object> myData) {
    System.out.println(myData.getData());

    // myData.setData("a"); // error
  }
}
