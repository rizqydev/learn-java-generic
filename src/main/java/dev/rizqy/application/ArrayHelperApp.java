package dev.rizqy.application;

import dev.rizqy.util.ArrayHelper;

public class ArrayHelperApp {
  public static void main(String[] args) {
    String[] names = {"Rizqy", "Nurhaqy"};

    System.out.println(
      ArrayHelper.count(names)
    );


    Integer[] numbers = {1, 2, 3, 4, 5};

    System.out.println(
      ArrayHelper.count(numbers)
    );
  }

}
