/**
* This class contains the code for the Tech Items assignment.
* TechItem stores order number, company, and quantity.
* 
*
* @version 1.0, 10/24/2025
* @author Anna McFerrin
*/

package com.acme;

import java.util.Objects;

public class TechItem extends Item implements Comparable<TechItem> {
	private String orderNumber;
	private String company;
	private int quantity;

	public TechItem(int sku, String orderNumber, String company, int quantity) {
		super(sku);
		this.orderNumber = orderNumber;
		this.company = company;
		this.quantity = quantity;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		} else {
			TechItem other = (TechItem) o;
			return Objects.equals(orderNumber, other.orderNumber);
		}
	}

	public int hashCode() {
		return Objects.hash(orderNumber);
	}

	@Override
	public int compareTo(TechItem other) {
		return this.orderNumber.compareTo(other.orderNumber);
	}

	@Override
	public String toString() {
		return getSkuNumber() + " " + orderNumber + " " + company + " " + quantity;
	}
}
