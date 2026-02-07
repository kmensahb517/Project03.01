

/**
 * Header comment
 */
public class SubWord implements Comparable<SubWord> {
    private String root, sub1, sub2;


    /**
     * Constructs a SubWord object
     * @param r the root word, eg "baseball"
     * @param s1 the front sub, eg "base"
     * @param s2 the back sub, eg "ball"
     */
    public SubWord(String r, String s1, String s2) {
        root = r;
        sub1 = s1;
        sub2 = s2;

    }

    /**
     * Returns a textual representation of a SubWord object in the form:
     * root = sub1 + sub2
     * NOTE that if the JVM needs and object in a String form i222f the
     * programmer has defined the toString method for that class,
     * it is called automatically by the JVM
     * @return A string version of a SubWord
     */

    public String toString() {
        return root + " = " + sub1 + " + " + sub2;
    }

    public String getRoot() {
        return root;
    }

    public String getSub1() {
        return sub1;
    }

    public String getSub2() {
        return sub2;
    }

    @Override
    public int compareTo(SubWord o) {
        return this.root.compareTo(o.root);
        //return this.root.substring(o.root.length()-1).compareTo(root.substring(o.root.length()-1));
    }
}
