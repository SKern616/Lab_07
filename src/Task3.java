public class Task2 {
    public static void main(String[] args) {
        int diceRoll1;
        int diceRoll2;
        int diceRoll3;
        int sum;
        int currRollNum = 0;
        boolean isTriple = false;

        System.out.printf("%-6s %-6s %-6s %-6s %-6s", "Roll", "Die1", "Die2", "Die3", "Sum");
        System.out.println("\n-------------------------------");
        while (!isTriple) {
            currRollNum++;
            diceRoll1 = (int)(Math.random() * 6) + 1;
            diceRoll2 = (int)(Math.random() * 6) + 1;
            diceRoll3 = (int)(Math.random() * 6) + 1;

            if (diceRoll1 == diceRoll2 && diceRoll1 == diceRoll3) {
                isTriple = true;
            }

            sum = diceRoll1 + diceRoll2 + diceRoll3;
            System.out.printf("%-6d %-6d %-6d %-6d %-6d", currRollNum, diceRoll1, diceRoll2, diceRoll3, sum);
            System.out.println();
        }
    }
}
