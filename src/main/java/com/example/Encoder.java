package com.example;

import java.util.Map;

public class Encoder {
  public static String encoding(String text, Map<String, String> cMap){
    StringBuilder binaryHolder = new StringBuilder();

    for(int i = 0; i < text.length(); i ++) {
      binaryHolder.append(cMap.get(text.substring(i, i + 1)));
    }
    return binaryHolder.toString();
  }
}
