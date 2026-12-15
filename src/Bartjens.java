import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Bartjens {
    private final String digits;
    private boolean found;

    public Bartjens(String digits) {
        this.digits = digits;
    }

    private void search(int pos, long subtotal, long term,
                        String expression) {

        // Check if all digits have been used
        if (pos == digits.length()) {
            if (expression.length() > digits.length()
                    && subtotal + term == 2000) {
                System.out.println("  " + expression + "=");
                found = true;
            }
            return;
        }

        for (int end = pos + 1; end <= digits.length(); end++) {

            // Prevent leading zeros
            if (digits.charAt(pos) == '0' && end > pos + 1) {
                break;
            }

            String number = digits.substring(pos, end);
            long value = Long.parseLong(number);

            if (pos == 0) {
                // Start with the first number
                search(end, 0, value, number);
            } else {
                // Try addition
                search(end, subtotal + term, value,
                        expression + "+" + number);

                // Try subtraction
                search(end, subtotal + term, -value,
                        expression + "-" + number);

                // Try multiplication
                search(end, subtotal, term * value,
                        expression + "*" + number);
            }
        }
    }

    public void solve() {
        found = false;
        search(0, 0, 0, "");

        if (!found) {
            System.out.println("  IMPOSSIBLE");
        }
    }

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter input filename: ");
        String filename = keyboard.nextLine().trim();

        try (Scanner file = new Scanner(new File(filename))) {
            int caseNumber = 1;

            while (file.hasNextLine()) {
                String line = file.nextLine().trim();

                if (line.equals("=")) {
                    break;
                }

                if (line.isEmpty()) {
                    continue;
                }

                String digits = line.substring(0, line.length() - 1);

                System.out.println("Problem " + caseNumber);

                Bartjens problem = new Bartjens(digits);
                problem.solve();

                caseNumber++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open " + filename);
        }
    }
}