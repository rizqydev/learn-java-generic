package dev.rizqy.application;

import dev.rizqy.MyData;

public class InvariantApp {
  public static void main(String[] args) {
    MyData<String> stringMyData = new MyData<String>("Rizqy");

    // ERROR because Polymorpishm doesn't apply to generic 
    // doIt(stringMyData);
    // MyData<Object> objecMyData = stringMyData;

    
  }

  public static void doIt(MyData<Object> objectMyData) {
    // do nothing
  }

}
