package com.outlet.interfaces;

import java.util.TreeSet;

import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;

public interface PizzaSortedStore {
	
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException;
	
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException;
	
	public TreeSet<Pizza> getPizzaNamesBySize(int size) throws NoPizzaFoundException;

}
