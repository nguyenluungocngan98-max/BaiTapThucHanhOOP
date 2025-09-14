package tuan04.bai3;

import java.util.Arrays;
import java.util.Comparator;

public class Store {
	private  FoodProduct[] list;
	private int count = 0;
	
	public Store() {
		this(10);
	}
	
	public Store(int capacity) {
		if(capacity <= 0) {
			throw new IllegalArgumentException("Sức chứa lớn hơn 0.");
		}
		this.list = new FoodProduct[capacity];
//		this.count = 0;
	}
	
	public FoodProduct add(FoodProduct foodProduct) {
		if(foodProduct  == null) {
			return null;
		}
//		for(int i = 0; i < count; i++ ) {
//			if(list[i].getCode().equalsIgnoreCase(foodProduct.getCode())) {
//				return null;
//			}
//		}
		if(Arrays.asList(list).contains(foodProduct)) {
			return null;
		}
		if(list.length == count) {
			Arrays.copyOf(list, (int) (count * 2));
		}
		list[count++] = foodProduct;
		return foodProduct;
	}
	public int getSize() {
		return count;

	}
	public FoodProduct[] getList() {
		return Arrays.copyOf(list, count);
	}
	public double calulateUnitPriceTotal() {
		double total = 0.0;
		for(int i = 0; i < count; i++) {
			total += list[i].getUnitPrice();
		}
		return total;
	}
	public double calulateUnitPriceAverage() {
		double total = 0.0;
		for(int i = 0; i < count; i++) {
			total += list[i].getUnitPrice();
		}
		int size = count == 0 ? 1 : count;
		return total/size;
	}
	public FoodProduct[] sortByAscendingNameDescedingPrice() {
		FoodProduct[] sorted = getList();
		Arrays.sort(sorted, Comparator.comparing(FoodProduct::getName).reversed()
				.thenComparing(FoodProduct::getName).reversed()
				);
		return sorted;
	}
}
