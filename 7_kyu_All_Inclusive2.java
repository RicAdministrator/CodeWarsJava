import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class All_Inclusive2 {
    public static void main(String[] args) {
        // Create the list using ArrayList and Arrays.asList for concise initialization
        List<String> myList = new ArrayList<>(Arrays.asList("bsjq", "qbsj", "sjqb", "twZNsslC", "jqbs"));

        // Call the method from the Rotations class
        boolean aaa = containAllRots("bsjq", myList);

        // Print the result to the console
        System.out.println(aaa);
    }

    public static boolean containAllRots(String s, List<String> arr) {
        if (s.isEmpty())
            return true;

        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.substring(i));
            System.out.println(s.substring(0, i));

            String rotation = s.substring(i) + s.substring(0, i);

            System.out.println(rotation);

            if (!arr.contains(rotation)) {
                return false;
            }
        }

        return true;
    }
}