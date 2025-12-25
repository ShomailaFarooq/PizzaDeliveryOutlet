package com.outlet.beans;

import java.util.Date;
import java.util.Objects;


public class Pizza implements Comparable<Pizza>{
	  private String pizzaName;// unique field String description;
	  private int sizeInCms;
	  private String majorIngredientOne; 
	  private String majorIngredientTwo; 
	  private String majorIngredientThree; 
	  private float weight; 
	  private float price;
	  private Date insertionDate;
	 
//paameterized constructor
	  
	public Pizza(String pizzaName, int sizeInCms, String majorIngredientOne, String majorIngredientTwo,
			String majorIngredientThree, float weight, float price, Date insertionDate) {
		super();
		this.pizzaName = pizzaName;
		this.sizeInCms = sizeInCms;
		this.majorIngredientOne = majorIngredientOne;
		this.majorIngredientTwo = majorIngredientTwo;
		this.majorIngredientThree = majorIngredientThree;
		this.weight = weight;
		this.price = price;
		this.insertionDate = insertionDate;
	}

	public Pizza(String pizzaName) {
		super();
		this.pizzaName = pizzaName;
	}
	
 //getters and setters 

	public Date getInsertionDate() {
		return insertionDate;
	}

	public void setInsertionDate(Date insertionDate) {
		this.insertionDate = insertionDate;
	}


	public String getPizzaName() {
		return pizzaName;
	}



	public void setPizzaName(String pizzaName) {
		this.pizzaName = pizzaName;
	}



	public int getSizeInCms() {
		return sizeInCms;
	}



	public void setSizeInCms(int sizeInCms) {
		this.sizeInCms = sizeInCms;
	}



	public String getMajorIngredientOne() {
		return majorIngredientOne;
	}



	public void setMajorIngredientOne(String majorIngredientOne) {
		this.majorIngredientOne = majorIngredientOne;
	}



	public String getMajorIngredientTwo() {
		return majorIngredientTwo;
	}



	public void setMajorIngredientTwo(String majorIngredientTwo) {
		this.majorIngredientTwo = majorIngredientTwo;
	}



	public String getMajorIngredientThree() {
		return majorIngredientThree;
	}



	public void setMajorIngredientThree(String majorIngredientThree) {
		this.majorIngredientThree = majorIngredientThree;
	}



	public float getWeight() {
		return weight;
	}



	public void setWeight(float weight) {
		this.weight = weight;
	}



	public float getPrice() {
		return price;
	}



	public void setPrice(float price) {
		this.price = price;
	}

	
	//to display
	public void preparation() { //this method displays the procedure for preparation
		System.out.println("Pizza [pizzaName=" + pizzaName + ", sizeInCms=" + sizeInCms + ", majorIngredientOne="
				+ majorIngredientOne + ", majorIngredientTwo=" + majorIngredientTwo + ", majorIngredientThree="
				+ majorIngredientThree + ", weight=" + weight + ", price=" + price + "]");
	}


	@Override
	public int hashCode() {
		//return Objects.hash(pizzaName);
		return pizzaName.hashCode();
	}


	@Override
	public boolean equals(Object obj) {
		/*if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;*/
		Pizza other = (Pizza) obj;
		return Objects.equals(pizzaName, other.pizzaName);
	}


	@Override
	public int compareTo(Pizza o) {
		return this.pizzaName.compareTo(o.pizzaName);
	
	}
	
	
  }



