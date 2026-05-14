import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class All_Inclusive {
    public static void main(String[] args) {
        // Create the list using ArrayList and Arrays.asList for concise initialization
        List<String> myList = new ArrayList<>(Arrays.asList("bsjq", "qbsj", "sjqb", "twZNsslC", "jqbs"));

        // Call the method from the Rotations class
        boolean aaa = containAllRots("bsjq", myList);

        // Print the result to the console
        System.out.println(aaa);
    }

    public static boolean containAllRots(String s, List<String> arr) {
        List<String> combinations = new ArrayList<>();
        String listEntry = "";
        String suffix = "";

        for (int x = 0; x <= s.length() - 1; x++) {
            for (int y = x; y <= s.length() - 1; y++) {
                listEntry += s.charAt(y);
            }

            System.out.println(suffix);

            listEntry = listEntry + suffix;

            System.out.println(listEntry);

            if (!arr.contains(listEntry)) {
                return false;
            }

            combinations.add(listEntry);
            suffix += listEntry.charAt(0);
            listEntry = "";
        }

        return true;
    }
}
