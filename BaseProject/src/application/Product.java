package application;

import java.util.Date;

public class Product {
	
	private int productId, branchesId, quantity;
	private String source, productSections;
	private Date importDate, productionDate, expirationDate;
	private double revenue, cost, profit;
	private static int AutoIncrement;
	
	
	public Product(int branchesId, int productId, String source, Date importDate, Date productionDate,
			String productSections, Date expirationDate, double revenue, double cost, int quantity) {
		if(AutoIncrement < productId)
			AutoIncrement = productId;
		this.productId = productId;
		this.branchesId = branchesId;
		this.source = source;
		this.importDate = importDate;
		this.productionDate = productionDate;
		this.productSections = productSections;
		this.expirationDate = expirationDate;
		this.revenue = revenue;
		this.cost = cost;
		this.quantity = quantity;
		this.profit = revenue - cost; // Calculated field
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getBranchesId() {
		return branchesId;
	}

	public void setBranchesId(int branchesId) {
		this.branchesId = branchesId;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public Date getImportDate() {
		return importDate;
	}

	public void setImportDate(Date importDate) {
		this.importDate = importDate;
	}

	public Date getProductionDate() {
		return productionDate;
	}

	public void setProductionDate(Date productionDate) {
		this.productionDate = productionDate;
	}

	public String getProductSections() {
		return productSections;
	}

	public void setProductSections(String productSections) {
		this.productSections = productSections;
	}

	public Date getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	public double getRevenue() {
		return revenue;
	}

	public void setRevenue(double revenue) {
		this.revenue = revenue;
		updateProfit(); // Update profit whenever revenue changes
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
		updateProfit();
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getProfit() {
		return profit;
	}

	// Method to update profit based on revenue and cost
	private void updateProfit() {
		this.profit = this.revenue - this.cost;
	}

	public static int getAutoIncrement() {
		return ++AutoIncrement;
	}

	public static void setAutoIncrement(int autoIncrement) {
		AutoIncrement = autoIncrement;
	}

	public void setProfit(double profit) {
		this.profit = profit;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", branchesId=" + branchesId + ", quantity=" + quantity + ", source="
				+ source + ", productSections=" + productSections + ", importDate=" + importDate + ", productionDate="
				+ productionDate + ", expirationDate=" + expirationDate + ", revenue=" + revenue + ", cost=" + cost
				+ ", profit=" + profit + "]";
	}


}
