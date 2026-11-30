class Cashier {
    int prices[];
    int n;
    int discount;
    int curr;
    HashMap<Integer,Integer>map;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n ;
        this.prices= prices;
        this.discount = discount;
        curr = 0;
        map = new HashMap<>();
        for( int i = 0;  i < products.length; i++ ){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        curr++;
        int m = product.length;
        for( int j = 0; j < m ; j++ ){
            bill += amount[j] * map.get(product[j]);
        }
        if( curr % n == 0 ){
            bill = bill * ((100.0 - discount) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */