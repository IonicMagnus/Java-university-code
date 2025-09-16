import java.util.HashMap;
import java.util.Map;

class TrieNode {
    char value;
    Map<Character, TrieNode> children;
    boolean isEndOfWord;

    // Constructor to initialize a node
    public TrieNode(char value) {
        this.value = value;
        this.children = new HashMap<>();
        this.isEndOfWord = false;
    }

    // Mark the node as the end of a word
    public void markAsLeaf() {
        this.isEndOfWord = true;
    }
}

public class PrefixTree {
    private TrieNode root;

    // Constructor to initialize the PrefixTree with a root node
    public PrefixTree() {
        root = new TrieNode('\0'); // Root doesn't hold a character
    }

    // Inserts a word into the Trie
    public void insert(String word) {
        TrieNode current = root;
        for (char c : word.toCharArray()) {
            current.children.putIfAbsent(c, new TrieNode(c));
            current = current.children.get(c);
        }
        current.markAsLeaf();
    }

    // Searches for a complete word in the Trie
    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord;
    }

    // Checks if any word in the Trie starts with the given prefix
    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    // Helper method to return the last node of a given word/prefix
    private TrieNode findNode(String word) {
        TrieNode current = root;
        for (char c : word.toCharArray()) {
            if (!current.children.containsKey(c)) {
                return null;
            }
            current = current.children.get(c);
        }
        return current;
    }

    // Public method to start traversal
    public void traverse() {
        traverseHelper(root, 0);
    }

    // Recursive DFS helper method for printing the Trie structure
    private void traverseHelper(TrieNode node, int depth) {
        for (TrieNode child : node.children.values()) {
            printIndent(depth);
            System.out.print("  └── " + child.value);
            if (child.isEndOfWord) {
                System.out.print(" (end)");
            }
            System.out.println();
            traverseHelper(child, depth + 1);
        }
    }

    // Helper to print indentation for tree formatting
    private void printIndent(int depth) {
        for (int i = 0; i < depth; i++) {
            System.out.print("  ");
        }
    }
}
