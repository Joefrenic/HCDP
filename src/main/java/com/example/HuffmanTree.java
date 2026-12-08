package com.example;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

class HuffmanNode {
  private String substring;
  private int frequency;
  private HuffmanNode left;
  private HuffmanNode right;

  // Leaf Nodes
  HuffmanNode(String s, int f){
    substring = s;
    frequency = f;
    left = null;
    right = null;
  }

  // Internal Nodes
  HuffmanNode(int f, HuffmanNode left, HuffmanNode right){
    substring = null;
    frequency = f;
    this.left = left;
    this.right = right;
  }

  public int getFrequency() {
    return frequency;
  }

  public String getSubstring() {
    return substring;
  }

  public HuffmanNode getLeft() {
    return left;
  }

  public HuffmanNode getRight() {
    return right;
  }
}

public class HuffmanTree {
  public static HuffmanNode buildTree(Map<String, Integer> s){
    PriorityQueue<HuffmanNode> pQueue = new PriorityQueue<>(
        Comparator.comparingInt(HuffmanNode::getFrequency));

    for(Map.Entry<String, Integer> varMap : s.entrySet()){
      pQueue.add(new HuffmanNode(varMap.getKey(), varMap.getValue()));
    }

    while(pQueue.size() > 1){
      HuffmanNode firstPoll = pQueue.poll();
      HuffmanNode secondPoll = pQueue.poll();

      int sumOfPollValues = firstPoll.getFrequency() + secondPoll.getFrequency();

      pQueue.add(new HuffmanNode(sumOfPollValues, firstPoll, secondPoll));
    }
    HuffmanNode root = pQueue.poll();
    return root;
  }

  public static Map<String, String> codeBuilder(HuffmanNode z){
    String emptyString = "";
    Map<String, String> codeMap = new HashMap<>();
    if(z == null){
      return codeMap;
    }
    else {
      codeBuilderHelper(z, emptyString, codeMap);
      return codeMap;
    }
  }

  public static void codeBuilderHelper(HuffmanNode x, String s, Map<String, String> codeMap){
    if(x.getLeft() != null){
      codeBuilderHelper(x.getLeft(), s + "0", codeMap);
      codeBuilderHelper(x.getRight(), s + "1", codeMap);
    }
    else {
      if(s.equals("")){
        codeMap.put(x.getSubstring(), "0");
      }
      else {
        codeMap.put(x.getSubstring(), s);
      }
    }
  }
}
