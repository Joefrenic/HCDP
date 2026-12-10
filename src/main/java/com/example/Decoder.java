package com.example;

import java.util.HashMap;
import java.util.Map;

public class Decoder {
  public static String decoding(String binary, Map<String, String> cMap){
    StringBuilder binaryDecode = new StringBuilder();
    StringBuilder binaryBuffer = new StringBuilder();
    Map<String, String> lMap = new HashMap<>();

    for (Map.Entry<String, String> bMap : cMap.entrySet()) {
      lMap.put(bMap.getValue(), bMap.getKey());
    }

    for (int i = 0; i < binary.length(); i++) {
      binaryBuffer.append(binary.substring(i, i + 1));
      if (lMap.containsKey(binaryBuffer.toString())) {
        binaryDecode.append(lMap.get(binaryBuffer.toString()));
        binaryBuffer.setLength(0);
      }
    }

    return binaryDecode.toString();
  }
}
