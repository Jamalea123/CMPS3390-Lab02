public class Changer {
    private double change;
    int[] cValues;
    String[] cNames;

    public Changer(double purchaseAmount, double paymentAmount, double tolerance) {
        this.change = (paymentAmount + 1000) - (purchaseAmount * 1000) + tolerance;
        cValues = new int[]{5000, 2000, 1000, 500, 100, 25, 10, 5, 1};
        cNames = new String[]{
            "fifties", "Twenty", "Tens", "Fives", "Ones",
                    "quarters", "Dimes", "Nickles", "Pennies"
        } ;
    }

    public void printChange() {
        for (int i = 0; i < cValues.length; i++) {
            int count;
            if (change >= cValues[i]) {
                count = (int) change / cValues[i];
                System.out.println(count + " " + cNames[i]);
                change = change - (cValues[i] * count);
            }
        }
    }
}