import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Read input text from file
            String inputText = new String(Files.readAllBytes(Paths.get("input.txt")));

            // Build frequency map
            Map<Character, Integer> freqMap = Compressor.buildFrequencyMap(inputText);

            // Build Huffman Tree
            HuffmanNode root = HuffmanTree.buildTree(freqMap);

            // Generate Huffman codes
            Map<Character, String> codeMap = new HashMap<>();
            HuffmanTree.generateCodes(root, "", codeMap);

            // Encode text
            String encodedText = Compressor.encode(inputText, codeMap);

            // Show encoding result
            System.out.println("Original Text:\n" + inputText);
            System.out.println("\nHuffman Codes:\n" + codeMap);
            System.out.println("\nEncoded Binary String:\n" + encodedText);
            System.out.println("\nOriginal Size: " + (inputText.length() * 8) + " bits");
            System.out.println("Compressed Size: " + encodedText.length() + " bits");
            System.out.printf("Compression Ratio: %.2f%%\n",
                (100.0 * encodedText.length() / (inputText.length() * 8)));

            // Save encoded output (optional)
            Files.write(Paths.get("encoded.txt"), encodedText.getBytes());

            // Decode the encoded string
            String decodedText = Decompressor.decode(encodedText, root);
            System.out.println("\nDecoded Text:\n" + decodedText);

            // Check if decoding is correct
            if (decodedText.equals(inputText)) {
                System.out.println("\n Decoding successful! Text matches original.");
            } else {
                System.out.println("\n Decoding failed! Text does not match.");
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

