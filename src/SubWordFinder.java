import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * SubWordFinder looks through a dictionary and identifies valid sub words
 * @author 26mensahb
 * @version 2/6/26
 */

public class SubWordFinder implements WordFinder {
    private ArrayList<ArrayList<String>> dictionary;
    private String alpha = "abcdefghijklmnopqrstuvwxyz";

    public SubWordFinder() {
        dictionary = new ArrayList<>();
        for (int i = 0; i < 26; i++)
            dictionary.add(new ArrayList<>());
    }


    /**
     * Populates dictionary into 26 alphabetical buckets
     */
    @Override
    public void populateDictionary() {
        try {
            Scanner in = new Scanner(new File("words_all_os.txt"));
            while (in.hasNextLine()) {
                String temp = in.nextLine().toLowerCase();
                dictionary.get(alpha.indexOf(temp.charAt(0))).add(temp);
            }
            in.close();
        } catch (Exception e) {
            System.out.println("Error reading file");
        }

        for (int i = 0; i < dictionary.size(); i++) {
            Collections.sort(dictionary.get(i));
        }
    }

    /** Returns a list of subword objects found in the dictionary
     * @return an ArrayList of subword objects
     */

    @Override
    public ArrayList<SubWord> getSubWords() {
        ArrayList<SubWord> results = new ArrayList<>();

        String s1, s2;
        for (ArrayList<String> bucket : dictionary) {
            for (String word : bucket) {
                for (int i = 2; i < word.length() - 1; i++) {
                    s1 = word.substring(0, i);
                    s2 = word.substring(i);
                    if (inDictionary(s1) && inDictionary(s2)) {
                        results.add(new SubWord(word, s1, s2));
                    }
                }
            }
        }
        return results;
    }
    /** Returns true if a word exists in the dictionary, and vice versa
     * @param word the word to check
     * @return true if the word is in the dictionary
     */

    @Override
    public boolean inDictionary(String word) {
        int index = alpha.indexOf(word.charAt(0));
        if (index < 0) return false;
        ArrayList<String> bucket = dictionary.get(index);

        int low = 0;
        int high = bucket.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = word.compareTo(bucket.get(mid));
            if (compare == 0)
                return true;
            else if (compare < 0)
                high = mid - 1;
            else
                low = mid + 1;
        }
        return false;

    }

    /** Returns the subword with the longest root word from a list of subwords
     * @param subWords the list of subwords to check
     * @return the subword with the longest root
     */
    public SubWord getLongestSubWord(ArrayList<SubWord> subWords) {
        SubWord longest = null;

        for (SubWord sw : subWords) {
            // Only consider it if both subwords are in the dictionary
            if (inDictionary(sw.getSub1()) && inDictionary(sw.getSub2())) {
                if (longest == null || sw.getRoot().length() > longest.getRoot().length()) {
                    longest = sw;
                }
            }
        }

        return longest;
    }


    /*
    public void printDictionary() {
        for (ArrayList<String> bucket : dictionary)
            System.out.println(bucket);
    }

     */

    /**
     * Main entry point for this class
     * @param args command line args, if needed
     */

    public static void main(String[] args) {
        SubWordFinder app = new SubWordFinder();
        app.populateDictionary();
        ArrayList<SubWord> toprint = app.getSubWords();

        System.out.println("Longest Subword:" + app.getLongestSubWord(toprint));

        for (SubWord subword : toprint) {
            System.out.println(subword);
        }
    }
}