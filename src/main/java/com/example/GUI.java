package com.example;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Time;
import java.util.HashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;

public class GUI implements ActionListener {
  JFrame screen = new JFrame();
  JPanel textPanel = new JPanel();
  Map<String, Integer> storedMap = new HashMap<>();

  JButton encode = new JButton();
  JTextArea encodableText = new JTextArea();

  Map<String, String> bCodeMap = new HashMap<>();
  public GUI() {
    // Instance_Init to define Screen dimensions, add buttons and textareas for Encoding and Decoding
    this.encode.setMaximumSize(new Dimension(800, 200));
    this.encode.setText("Encode");
    this.encode.setFont(new Font("Calibri", 1, 44));
    this.encode.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.encode.setMargin(new Insets(0, 0, 0, 0));
    this.encode.addActionListener(this);

    this.encodableText.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.encodableText.setMargin(new Insets(0, 0, 0, 0));
    this.encodableText.setFont(new Font("Times New Roman", 1, 22));

    this.screen.add(this.textPanel);

    JScrollPane textScroll = new JScrollPane(encodableText);
    this.textPanel.setLayout(new GridLayout(0, 1));
    this.textPanel.add(textScroll);
    this.textPanel.add(this.encode);

    this.screen.setTitle("HCDP Screen");
    this.screen.setSize(1920, 1080);
    this.screen.setResizable(false);
    this.screen.setVisible(true);
    this.screen.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
  }

  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == this.encode) {
      if(encodableText.getText().equals("")){
        System.out.println("Line Empty!");
      }
      else {
        long encodeStartTime = System.currentTimeMillis();
        storedMap = FrequencyCounter.count(encodableText.getText());
        HuffmanNode root = HuffmanTree.buildTree(storedMap);
        bCodeMap = HuffmanTree.codeBuilder(root);
        Encoder.encoding(encodableText.getText(), bCodeMap);

        System.out.println(Encoder.encoding(encodableText.getText(), bCodeMap));

        long encodeEndTime = System.currentTimeMillis();
        long encodeTotalTime = (encodeEndTime - encodeStartTime);
        System.out.println("Total encoding time in milliseconds: " + encodeTotalTime);
      }
    }
  }
}

