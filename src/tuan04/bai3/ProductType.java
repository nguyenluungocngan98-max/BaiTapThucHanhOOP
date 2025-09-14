package tuan04.bai3;

public enum ProductType {
	PACKAGE("Dong goi"),
	MEAT("Thit"),
	VEGETABLE("Rau");
	
	private String text;

	private ProductType(String text) {
		this.text = text;
	}
	
	@Override
	public String toString() {
		return text;
	}

}
