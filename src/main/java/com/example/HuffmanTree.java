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

  // Getters for private variables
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
  // Method to build HuffmanTree
  public static HuffmanNode buildTree(Map<String, Integer> s){
    // PriorityQueue used to compare frequencies and combine them together
    // Comparator used to tell PriorityQueue how to compare the frequencies
    PriorityQueue<HuffmanNode> pQueue = new PriorityQueue<>(
        Comparator.comparingInt(HuffmanNode::getFrequency));

    // For-Each Loop, Makes new HuffmanNode for each character and its frequency
    for(Map.Entry<String, Integer> varMap : s.entrySet()){
      pQueue.add(new HuffmanNode(varMap.getKey(), varMap.getValue()));
    }

    while(pQueue.size() > 1){
      // Poll the lowest two values, add their frequency, combine them into a parent node
      HuffmanNode firstPoll = pQueue.poll();
      HuffmanNode secondPoll = pQueue.poll();

      int sumOfPollValues = firstPoll.getFrequency() + secondPoll.getFrequency();

      pQueue.add(new HuffmanNode(sumOfPollValues, firstPoll, secondPoll));
    }
    HuffmanNode root = pQueue.poll();
    return root;
  }

  // Method to build CodeMap for Encoder and Decoder
  public static Map<String, String> codeBuilder(HuffmanNode z){
    String emptyString = "";
    Map<String, String> codeMap = new HashMap<>();
    if (z == null) {
      return codeMap;
    }
    else {
      codeBuilderHelper(z, emptyString, codeMap);
      return codeMap;
    }
  }

  // Does the main job for building the CodeMap
  public static void codeBuilderHelper(HuffmanNode x, String s, Map<String, String> codeMap){
    // HuffmanTree's either have left & right nodes, or no nodes, use either or to build the map
    if (x.getLeft() != null)  {
      codeBuilderHelper(x.getLeft(), s + "0", codeMap);
      codeBuilderHelper(x.getRight(), s + "1", codeMap);
    }
    else {
      // CodeMap should be {Character, Code}
      if (s.equals("")) {
        codeMap.put(x.getSubstring(), "0");
      }
      else {
        codeMap.put(x.getSubstring(), s);
      }
    }
  }
}
