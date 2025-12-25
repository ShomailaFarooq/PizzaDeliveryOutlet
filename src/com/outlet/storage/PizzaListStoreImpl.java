package com.outlet.storage;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;
import com.outlet.interfaces.PizzaListStore;

public class PizzaListStoreImpl implements PizzaListStore {
	
	private static List<Pizza> list = new ArrayList<>();
	 static{
	Date date = new Date();
	list.add(new Pizza("pizzahut", 100,"cheese","crust","tomato",35.0f,200.0f,date));
	list.add(new Pizza("lapino", 90,"pan","crust","chicken",30.0f,300.0f,date));
	list.add(new Pizza("dominos", 80,"jalapeno","crust","topping",25.0f,400.0f,date));
	}
	 
	//adding new pizza
	@Override
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
		if(list.contains(e))
			  throw new PizzaAlreadyExistsException("Pizza Already Exists!");
		list.add(e);
		System.out.println("Added in Array List");
	}
	
	//get pizza by name
	@Override
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
		System.out.println("in Array List");
		for(Pizza p:list) {
			if(p.getPizzaName().equals(pizzaName)) {
				return p;
			}
		}
		throw new NoPizzaFoundException("No Pizza Found!");
	}
	
	//get pizza names by size
	@Override
	public List<Pizza> getPizzaNamesBySize(int size) throws NoPizzaFoundException {
		System.out.println("in Array List");
		List<Pizza> temp = new ArrayList<>();
		for(Pizza p:list) {
			if(p.getSizeInCms()==size) {
				temp.add(p);
				return temp;
			}
		}
		throw new NoPizzaFoundException("No Pizza Found!");
	}
	
}