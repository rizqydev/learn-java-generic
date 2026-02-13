package dev.rizqy.application;

import dev.rizqy.Pair;

public class PairApp {
  public static void main(String[] args) {
    Pair<String, String> pair = new Pair<String, String>("Satu", "Dua");

    System.out.println(pair.getFirst());
    System.out.println(pair.getSecond());
  }
}
