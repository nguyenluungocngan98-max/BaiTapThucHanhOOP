package tuan04.bai3;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FoodProduct {
		private String code;
		private String name;
		private double unitPrice;
		private LocalDate manufactoryDate;
		private LocalDate expiredDate;
		private ProductType type;
		
		public FoodProduct(String code) {
			this(code, "nameless", 1.0,
					LocalDate.now(), LocalDate.now(),
					ProductType.PACKAGE);
			
		}

		public FoodProduct(String code, String name, double unitPrice, LocalDate manufactoryDate, LocalDate expiredDate,
				ProductType type) {
			setCode(code);
			this.name = name;
			this.unitPrice = unitPrice;
			this.manufactoryDate = manufactoryDate;
			this.expiredDate = expiredDate;
			this.type = type;
		}


		public String getCode() {
			return code;
		}


		public void setCode(String code) {
			if(code == null || code.isEmpty()) {
				code = "000000";
			}
			this.code = code;
		}


		public String getName() {
			return name;
		}


		public void setName(String name) {
			if(name == null|| name.isEmpty()) {
				name = "nameless";
			}
			this.name = name;
		}


		public double getUnitPrice() {
			return unitPrice;
		}


		public void setUnitPrice(double unitPrice) {
			if (unitPrice <= 0) {
				unitPrice = 1.0;
			}
			this.unitPrice = unitPrice;
		}


		public LocalDate getManufactoryDate() {
			return manufactoryDate;
		}


		public void setManufactoryDate(LocalDate manufactoryDate) {
			if (manufactoryDate == null || manufactoryDate.isAfter(LocalDate.now())) {
				manufactoryDate = LocalDate.now();
			}
			this.manufactoryDate = manufactoryDate;
		}


		public LocalDate getExpiredDate() {
			return expiredDate;
		}


		public void setExpiredDate(LocalDate expiredDate) {
			if (expiredDate == null || manufactoryDate.compareTo(expiredDate) >= 0) {
				expiredDate = manufactoryDate;
			}
			this.expiredDate = expiredDate;
		}


		public ProductType getType() {
			return type;
		}


		public void setType(ProductType type) {
			if (type == null || type instanceof ProductType) {
				type = ProductType.PACKAGE;
			}
			this.type = type;
		}
		
		public boolean isExpired() {
			return expiredDate.isBefore(LocalDate.now());
		}
		
		@Override
		public String toString() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vi","VN"));
		DecimalFormat df = new DecimalFormat("#,##0");
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		return String.format("%-6s | %-15s| %10s| %-10s| %12s| %12s| %-10s|",
				code,
				name,
				df.format(unitPrice),
				type,
				dtf.format(manufactoryDate),
				dtf.format(expiredDate),
				isExpired() ? "HET HAN" : "CON HAN"
				);
		}
		
	}


