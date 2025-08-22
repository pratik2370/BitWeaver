BitWeaver using java

This is simple java implementation of **Huffman Encoding and Decoding** for text compression

##Features:
  -Compress the text using Huffman coding
  -Shows compression ratio
  -Decodes encoded text back to original
  -CLI-based(command-line-interface)
  -Clean and easy-to-read source code

##Project Files
  -'Main.java'-Entry point
  -'Compressor.java'-Builds frequency map and encodes the text
  -'Decompressor.java'-Decodes encoded binary
  -'HuffmanNode.java'-Node class for the tree
  -'HuffmanTree.java'-Build and traverses the huffman tree
  -'input.txt'-Sample input text
  -'HuffanCompressor.jar'-compiled runnable version

##Requirements
  -Java 8 or higher version

##How to run

Option 1:Compile from source file

````bash
javac *.java
java Main

````
Option 2:Run pre-built Jar
 java -jar BitWeaver.jar	
