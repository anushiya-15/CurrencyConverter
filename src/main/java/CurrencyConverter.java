public class CurrencyConverter {

    public double rupeeToDollar(double rupee) {
        return rupee / 83.0;
    }

    public double dollarToRupee(double dollar) {
        return dollar * 83.0;
    }

    public double rupeeToEuro(double rupee) {
        return rupee / 90.0;
    }

    public double euroToRupee(double euro) {
        return euro * 90.0;
    }

    public static void main(String[] args) {

        CurrencyConverter c = new CurrencyConverter();

        System.out.println("1000 Rupees to Dollar = "
                + c.rupeeToDollar(1000));

        System.out.println("100 Dollar to Rupee = "
                + c.dollarToRupee(100));

        System.out.println("1000 Rupees to Euro = "
                + c.rupeeToEuro(1000));

        System.out.println("100 Euro to Rupee = "
                + c.euroToRupee(100));
    }
}