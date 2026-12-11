class Cashier {
    private int n, discount, count;
    private int[] products, prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        this.count = 0;
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            // linear search for the price of product[i]
            for (int j = 0; j < products.length; j++) {
                if (products[j] == product[i]) {
                    total += (double) prices[j] * amount[i];
                    break;
                }
            }
        }

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }
        return total;
    }
}