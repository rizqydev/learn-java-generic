package dev.rizqy.application;

import dev.rizqy.MyData;

public class WillcardApp {
  public static void main(String[] args) {
    print(new MyData<Integer>(100));
    print(new MyData<Integer>(100));
  }

  // <?> is wildcard, which we can insert anything in
  public static void print(MyData<?> myData) {
    System.out.println(myData.getData());
  }

}
