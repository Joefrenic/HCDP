package com.example;

import java.util.PriorityQueue;

import com.example.FrequencyCounter;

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
}

public class HuffmanTree {
  PriorityQueue<HuffmanNode> prioQueue =  new PriorityQueue<>();

}
