package com.outlet.interfaces;

import java.util.List;

import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;

public interface PizzaListStore {
	
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException;
	
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException;
	
	public List<Pizza> getPizzaNamesBySize(int size) throws NoPizzaFoundException;

}
