// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example;

import java.util.HashMap;
import java.util.Map;

public class FrequencyCounter {
  // HashMap for String and its frequency value
   Map<String, Integer> frequencies = new HashMap();

  // Method to find frequencies, return Character and String
  public  Map<String, Integer> count(String text) {
    for (int i = 0; i < text.length(); ++i) {
    String key = text.substring(i, i + 1);
      frequencies.put(key, (Integer) frequencies.getOrDefault(key, 0) + 1);
    }

    return frequencies;
  }
}

