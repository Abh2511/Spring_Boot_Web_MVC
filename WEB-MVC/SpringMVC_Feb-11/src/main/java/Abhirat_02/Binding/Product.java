package Abhirat_02.Binding;

public class Product {
	
	private String name;
	
	private Float price;
	
	private Float qty;

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the price
	 */
	public Float getPrice() {
		return price;
	}

	/**
	 * @param price the price to set
	 */
	public void setPrice(Float price) {
		this.price = price;
	}

	/**
	 * @return the qty
	 */
	public Float getQty() {
		return qty;
	}

	/**
	 * @param qty the qty to set
	 */
	public void setQty(Float qty) {
		this.qty = qty;
	}

	@Override
	public String toString() {
		return "Product [" + (name != null ? "name=" + name + ", " : "")
				+ (price != null ? "price=" + price + ", " : "") + (qty != null ? "qty=" + qty : "") + "]";
	}
	
	
	

}
