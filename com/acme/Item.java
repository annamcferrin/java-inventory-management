/**
* This class contains the code for the Tech Items assignment.
* Inventory item that stores a SKU number.
* 
*
* @version 1.0, 10/24/2025
* @author Anna McFerrin
*/

package com.acme;

public class Item {
	private int skuNumber;

	public Item(int sku) {
		this.skuNumber = sku;
	}

	public int getSkuNumber() {
		return skuNumber;
	}

	public void setSkuNumber(int skuNumber) {
		this.skuNumber = skuNumber;
	}
}
