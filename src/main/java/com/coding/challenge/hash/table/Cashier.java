package com.coding.challenge.hash.table;

import java.util.HashMap;
import java.util.Map;

class Cashier {
	private static final int HUNDRED_PERCENT = 100;
	private final int n;
	private final int discount;
	private final Map<Integer, Integer> productPrice = new HashMap<>();
	private int cnt = 0;

	Cashier(int n, int discount, int[] products, int[] prices) {
		this.n = n;
		this.discount = discount;
		final int l = products.length;
		for (int i = 0; i < l; i++)
			productPrice.put(products[i], prices[i]);
	}

	public static void main(String[] args) {
		int[] products = { 1, 2, 3, 4, 5, 6, 7 };
		int[] prices = { 100, 200, 300, 400, 300, 200, 100 };
		Cashier cashier = new Cashier(3, 50, products, prices);

		int[] product1 = { 1, 2 };
		int[] amount1 = { 1, 2 };
		System.out.println(cashier.getBill(product1, amount1)); // return 500.0. 1st customer, no discount.
		// bill = 1 * 100 + 2 * 200 = 500.
		int[] product2 = { 3, 7 };
		int[] amount2 = { 10, 10 };
		System.out.println(cashier.getBill(product2, amount2)); // return 4000.0. 2nd customer, no discount.
		// bill = 10 * 300 + 10 * 100 = 4000.

		int[] product3 = { 1, 2, 3, 4, 5, 6, 7 };
		int[] amount3 = { 1, 1, 1, 1, 1, 1, 1 };
		System.out.println(cashier.getBill(product3, amount3)); // return 800.0. 3rd customer, 50% discount.
		// Original bill = 1600
		// Actual bill = 1600 * ((100 - 50) / 100) = 800.
		int[] product4 = { 4 };
		int[] amount4 = { 10 };
		System.out.println(cashier.getBill(product4, amount4)); // return 4000.0. 4th customer, no discount.

		int[] product5 = { 7, 3 };
		int[] amount5 = { 10, 10 };
		System.out.println(cashier.getBill(product5, amount5));

		// return 4000.0. 5th customer, no discount.
		int[] product6 = { 7, 5, 3, 1, 6, 4, 2 };
		int[] amount6 = { 10, 10, 10, 9, 9, 9, 7 };
		System.out.println(cashier.getBill(product6, amount6));
		// return 7350.0. 6th customer, 50% discount.
		// Original bill = 14700, but with
		// Actual bill = 14700 * ((100 - 50) / 100) = 7350.
		int[] product7 = { 2, 3, 5 };
		int[] amount7 = { 5, 3, 2 };
		System.out.println(cashier.getBill(product7, amount7)); // return 2500.0. 7th customer, no discount.
	}

	double getBill(int[] product, int[] amount) {
		cnt = cnt + 1;
		int sum = 0;
		final int l = product.length;
		for (int i = 0; i < l; i++)
			sum = sum + productPrice.get(product[i]) * amount[i];

		if (cnt % n == 0)
			return sum * 1.0 * (HUNDRED_PERCENT - discount) / HUNDRED_PERCENT;

		return sum;
	}
}
