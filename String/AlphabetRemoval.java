package String;

import java.util.Scanner;

public class AlphabetRemoval {
    public static String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.length() > 0) {
                char last = st.charAt(st.length() - 1);
                int diff = Math.abs(ch - last);

                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String s = sc.nextLine();

        System.out.println("Result: " + resultingString(s));

        sc.close();
    }
}
