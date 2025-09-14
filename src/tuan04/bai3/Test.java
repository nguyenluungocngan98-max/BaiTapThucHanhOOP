package tuan04.bai3;

import java.time.LocalDate;
import java.util.Arrays;

public class Test {

	public static void main(String[] args) {
		FoodProduct product1 = new FoodProduct("P00001");
		FoodProduct product2 = new FoodProduct("AG0025", "Gạo ST25", 30e3,
				LocalDate.of(2025, 8, 10), LocalDate.of(2025, 10, 20), ProductType.PACKAGE);
		FoodProduct product3 = new FoodProduct("AB0001", "Bông cải", 45e3,
				LocalDate.of(2025, 7, 15), LocalDate.of(2026, 8, 25), ProductType.VEGETABLE);
		FoodProduct product4 = new FoodProduct("AB0033", "Sườn bò", 29e3,
				LocalDate.of(2025, 6, 10), LocalDate.of(2025, 4, 20), ProductType.MEAT);
		FoodProduct product4c = new FoodProduct("AB0033", "Sườn heo", 40e3,
				LocalDate.of(2025, 6, 10), LocalDate.of(2025, 4, 20), ProductType.MEAT);
		FoodProduct product5 = new FoodProduct("AC0020", "Cải ngọt", 36e3,
				LocalDate.of(2025, 10, 15), LocalDate.of(2026, 1, 28), ProductType.VEGETABLE);
		FoodProduct product5c = new FoodProduct("AC0021", "Cải ngọt", 33e3,
				LocalDate.of(2025, 10, 15), LocalDate.of(2026, 1, 28), ProductType.VEGETABLE);
		FoodProduct product6 = new FoodProduct("AG0030", "Cánh gà", 43e3,
				LocalDate.of(2025, 9, 10), LocalDate.of(2025, 7, 21), ProductType.MEAT);
		
		
		String headerLine = String.format("%-6s | %-15s| %10s| %-10s| %12s| %12s| %-10s|",
				"Ma","Ten","Don Gia","Loai", "NSX","HH","Ghi chu");
		System.out.println(headerLine +"\n" + "-".repeat(100));
		Store store = new Store(10);
		System.out.println(store.add(product1));
		System.out.println(store.add(product2));
		System.out.println(store.add(product3));
		System.out.println(store.add(product4));
		System.out.println(store.add(product4c));
		System.out.println(store.add(product5));
		System.out.println(store.add(product5c));
		System.out.println(store.add(product6));
		System.out.println("----------------------");
		System.out.println(headerLine +"\n" + "-".repeat(100));
		Arrays.asList(store.sortByAscendingNameDescedingPrice()).forEach(System.out::println);
	}

}
