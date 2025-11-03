import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("DFA String Acceptance Checker ('exit' to stop)");
        while(true){
            System.out.print("Input: ");
            String input = scan.nextLine();

            if(input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting...");
                break;
            }

            int currentState = 0;

            for(int i=0; i<input.length(); i++){
                char c = input.charAt(i);

                if (currentState == 0){
                    if (c == '0') {
                        currentState = 1;
                    } else if (c == '1') {
                        currentState = 0;
                    }
                } else if (currentState == 1) {
                    if (c == '0') {
                        currentState = 1;
                    } else if (c == '1') {
                        currentState = 2;
                    }
                } else if (currentState == 2) {
                    if (c == '0') {
                        currentState = 1;
                    } else if (c == '1') {
                        currentState = 0;
                    }
                }
            }

            if (currentState == 2) {
                System.out.println("Output: Accepted");
            } else {
                System.out.println("Output: Rejected");
            }
        }
    }
}
