package com.outlet.interfaces;

import java.util.Map;

import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;

public interface PizzaMapStore {
	
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException;
	
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException;
	
	public Map<String,Pizza> getPizzaNamesBySize(int size) throws NoPizzaFoundException;

}
