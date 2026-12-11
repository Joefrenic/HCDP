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
  private JFrame screen = new JFrame();
  private JPanel textPanel = new JPanel();

  private Map<String, Integer> storedMap = new HashMap<>();

  private String encodedText;
  private String decodedText;

  private JButton encode = new JButton();
  private JButton decode = new JButton();
  private JTextArea encodableText = new JTextArea();
  private JTextArea encodedTextArea = new JTextArea();
  private JTextArea decodedTextArea = new JTextArea();

  Map<String, String> bCodeMap = new HashMap<>();
  public GUI() {
    // Instance_Init to define Screen dimensions, add buttons and textareas for Encoding and Decoding
    this.encode.setText("Encode");
    this.encode.setFont(new Font("Calibri", 1, 60));
    this.encode.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.encode.addActionListener(this);

    this.decode.setText("Decode");
    this.decode.setFont(new Font("Calibri", 1, 60));
    this.decode.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.decode.addActionListener(this);

    this.encodableText.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.encodableText.setFont(new Font("Times New Roman", 1, 34));
    this.encodableText.setLineWrap(true);
    this.encodableText.setWrapStyleWord(true);

    this.encodedTextArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.encodedTextArea.setFont(new Font("Times New Roman", 1, 34));
    this.encodedTextArea.setLineWrap(true);
    this.encodedTextArea.setWrapStyleWord(true);
    this.encodedTextArea.setEditable(false);

    this.decodedTextArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    this.decodedTextArea.setFont(new Font("Times New Roman", 1, 34));
    this.decodedTextArea.setLineWrap(true);
    this.decodedTextArea.setWrapStyleWord(true);
    this.decodedTextArea.setEditable(false);

    this.screen.add(this.textPanel);

    JScrollPane textScroll = new JScrollPane(encodableText);
    JScrollPane encodedTextScroll = new JScrollPane(encodedTextArea);
    JScrollPane decodedTextScroll = new JScrollPane(decodedTextArea);
    this.textPanel.setLayout(new GridLayout(0, 1));
    this.textPanel.add(textScroll);
    this.textPanel.add(this.encode);
    this.textPanel.add(encodedTextScroll);
    this.textPanel.add(this.decode);
    this.textPanel.add(decodedTextScroll);

    this.screen.setTitle("HCDP Screen");
    this.screen.setSize(1920, 1080);
    this.screen.setResizable(false);
    this.screen.setVisible(true);
    this.screen.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
  }

  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == this.encode) {
      if (encodableText.getText().equals("")) {
        System.out.println("Line Empty!");
      }
      else {
        long encodeStartTime = System.currentTimeMillis();

        this.storedMap = FrequencyCounter.count(encodableText.getText());
        HuffmanNode root = HuffmanTree.buildTree(storedMap);
        this.bCodeMap = HuffmanTree.codeBuilder(root);
        this.encodedText = Encoder.encoding(encodableText.getText(), bCodeMap);
        this.encodedTextArea.setText(this.encodedText);

        long encodeEndTime = System.currentTimeMillis();
        long encodeTotalTime = (encodeEndTime - encodeStartTime);
        System.out.println("Total encoding time in milliseconds: " + encodeTotalTime);
      }
    }

    else if (e.getSource() == this.decode) {
      try {
        if (this.encodedText == null || this.encodableText.getText().equals("")) {
          System.out.println("Can't decode nothing");
        }
        else {
          long decodeStartTime = System.currentTimeMillis();

          this.decodedText = Decoder.decoding(this.encodedText, this.bCodeMap);
          this.decodedTextArea.setText(this.decodedText);

          long decodeEndTime = System.currentTimeMillis();
          long decodeTotalTime = decodeEndTime - decodeStartTime;
          System.out.println("Total decoding time in milliseconds: " + decodeTotalTime);
        }
      }
      catch (NullPointerException npe) {
        npe.printStackTrace();
      }
    }
  }
}

