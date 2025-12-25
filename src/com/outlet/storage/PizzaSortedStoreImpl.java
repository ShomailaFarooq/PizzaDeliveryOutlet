package com.outlet.storage;

import java.util.Date;
import java.util.TreeSet;
import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;
import com.outlet.interfaces.PizzaSortedStore;


public class PizzaSortedStoreImpl implements PizzaSortedStore {
	
	private static TreeSet<Pizza> set = new TreeSet<>();
	 static{
	Date date = new Date();
	set.add(new Pizza("pizzahut", 100,"cheese","crust","tomato",35.0f,200.0f,date));
	set.add(new Pizza("lapino", 90,"pan","crust","chicken",30.0f,300.0f,date));
	set.add(new Pizza("dominos", 80,"jalapeno","crust","topping",25.0f,400.0f,date));
	 }
	 
	//adding new pizza
	@Override
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
		/*if(set.contains(e))
			throw new PizzaAlreadyExistsException("Pizza Already Exists!");
		else {
		set.add(e);*/
		if(!set.add(e)) {
			throw new PizzaAlreadyExistsException("Pizza Already Exists!");}
		System.out.println("Added in Tree Set");	
	}
	
	//get pizza by name
	@Override
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
		System.out.println("in Tree Set");
		for(Pizza p:set) {
			if(p.getPizzaName().equals(pizzaName)) {
				return p;
			}
		}
		throw new NoPizzaFoundException("No Pizza Found!");
	}
	
	//get pizza names by size
	@Override
	public TreeSet<Pizza> getPizzaNamesBySize(int size) throws NoPizzaFoundException {
		System.out.println("in Tree Set");
		TreeSet<Pizza> temp = new TreeSet<>();
		for(Pizza p:set) {
			if(p.getSizeInCms()==size) {
				temp.add(p);
			}
		}
		
		if(temp.size()>0) {
			return temp;
		}
		throw new NoPizzaFoundException("No Pizza Found!!");
	}
	
}
