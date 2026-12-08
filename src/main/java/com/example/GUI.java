package com.example;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;

public class GUI implements ActionListener {
  JFrame screen = new JFrame();
  JPanel textPanel = new JPanel();
  Map<String, Integer> storedMap = new HashMap<>();
  FrequencyCounter freq = new FrequencyCounter();

  JButton encode = new JButton();
  JTextArea encodableText = new JTextArea();

  public GUI() {
    this.encode.setPreferredSize(new Dimension(1920, 200));
    this.encode.setMaximumSize(new Dimension(1920, 200));
    this.encode.setText("Encode");
    this.encode.setFont(new Font("Calibri", 1, 44));
    this.encode.addActionListener(this);

    this.encodableText.setPreferredSize(new Dimension(1920, 200));
    this.encodableText.setMaximumSize(new Dimension(1920, 200));
    this.encodableText.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.encodableText.setFont(new Font("Times New Roman", 1, 22));

    this.screen.add(this.textPanel);

    this.textPanel.setLayout(new BoxLayout(this.textPanel, 1));
    this.textPanel.add(this.encodableText);
    this.textPanel.add(this.encode);

    this.screen.setTitle("HCDP Screen");
    this.screen.setSize(1920, 1080);
    this.screen.setResizable(true);
    this.screen.setVisible(true);
    this.screen.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
  }

  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == this.encode) {
      if(encodableText.getText().equals("")){
        System.out.println("Line Empty!");
      }
      else {
        freq.count(this.encodableText.getText());
        storedMap = freq.count(encodableText.getText());
        System.out.println(storedMap);
        HuffmanTree.buildTree(storedMap);
      }
    }
  }
}

