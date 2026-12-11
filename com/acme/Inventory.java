/**
* This class contains the code for the Tech Items assignment.
* Manages a collection of TechItem objects, allowing them to be stored, sorted, counted and displayed.
* 
*
* @version 1.0, 10/24/2025
* @author Anna McFerrin
*/

package com.acme;

import java.util.List;
import java.util.LinkedList;
import java.util.Collections;

public class Inventory {
	private List<TechItem> items;

	public Inventory(TechItem[] technologyItems) {
		items = new LinkedList<TechItem>();
		for (TechItem t : technologyItems) {
			items.add(t);
			}
		}
	

	public void sort() {
		Collections.sort(items);
	}

	public int getInventorySize() {
		return items.size();
	}

	public void displayInventory() {
		for (TechItem item : items) {
			System.out.println(item);
		}
	}

}
