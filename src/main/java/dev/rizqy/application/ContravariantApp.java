package dev.rizqy.application;

import dev.rizqy.MyData;

public class ContravariantApp {
  public static void main(String[] args) {
    MyData<Object> objeMyData = new MyData<Object>(1000);

    MyData<? super String> myData = objeMyData;


    process(myData);

    System.out.println(myData.getData());
  }

  public static void process(MyData<? super String> myData) {
    myData.setData("sdfs");
    // Integer value = myData.getData(); // error
    // Integer value = myData.getData(); // error

    // Contravariant is safe when setData, dangerous when getData
  }

}
