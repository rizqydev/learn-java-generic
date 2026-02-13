package dev.rizqy.application;

public class ContraintApp {
  public static void main(String[] args) {
    NumberData<Integer> integNumberData = new NumberData<Integer>(1);

    NumberData<Long> longNumberData = new NumberData<Long>(1L);

    // NumberData<String> stringNumberData = new NumberData<String>("1"); // error , because String is not inherit from Number
    
  }

  public static class NumberData<T extends Number> {

    private T data;

    public NumberData(T data) {
      this.data = data;
    }

    public T getData() {
      return data;
    }

    public void setData(T data) {
      this.data = data;
    }

    
  }

}
