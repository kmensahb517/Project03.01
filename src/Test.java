import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Test {
    public static void main(String[] args) {
        SubWord s1 = new SubWord("rattlesnake", "rattle", "snake");
        SubWord s2 = new SubWord("abstain", "ab", "stain");
        SubWord s3 = new SubWord("cockroach", "cock", "roach");

        ArrayList<SubWord> subwords = new ArrayList<SubWord>();
        subwords.add(s1);

        subwords.add(s3);
        subwords.add(new SubWord("affection", "affect", "ion"));
        subwords.add(new SubWord("grandmother", "grand", "mother"));

        for(SubWord subword : subwords) {
            System.out.println(subword);
        }
        Collections.sort(subwords);


    }

}
