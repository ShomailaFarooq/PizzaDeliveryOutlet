package com.outlet.interfaces;

import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;

public interface PizzaStore {

	void addNewPizza(Pizza pizza)throws PizzaAlreadyExistsException;

	Pizza[] getPizzaNamesBySize(int size)throws NoPizzaFoundException;

	Pizza getPizzaByName(String pizzaname)throws NoPizzaFoundException;
	
    
	
	
}
