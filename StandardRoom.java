package Homework1;

public class StandardRoom extends Room {

    public StandardRoom(String type, int rate) {
        super(type, rate);
    }

    public void applyDiscountCodes(char[] discountCodes) {
        if (discountCodes == null || discountCodes.length == 0) {
            System.out.println("No discount codes provided.");
            return;
        }

        int currentRate = getRate();

        for (char code : discountCodes) {
            switch (code) {
                case 'A':
                    currentRate -= 10;
                    break;
                case 'B':
                    currentRate -= 5;
                    break;
                case 'C':
                    currentRate -= 2;
                    break;
                default:
                    System.out.println("Invalid discount code: " + code);
            }

            if (currentRate < 0) {
                currentRate = 0;
                break;
            }
        }

        setRate(currentRate);
        System.out.println("Final rate after discounts: $" + currentRate);
    }
}
