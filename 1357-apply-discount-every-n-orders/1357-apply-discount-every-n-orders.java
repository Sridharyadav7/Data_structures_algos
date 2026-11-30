class Cashier {
    int cnt;
    Map<Integer, Integer> map;
    int DISCOUNT;
    int N;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        cnt = 0;
        DISCOUNT = discount;
        N = n;
        map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) map.get(product[i]) * amount[i];
        }

        if (cnt % N == 0) {
            bill = bill * ((100.0 - DISCOUNT) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */