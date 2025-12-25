package com.outlet.storage;


import java.util.Date;
import java.util.HashMap;

import java.util.Map;
import java.util.Set;
import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;
import com.outlet.interfaces.PizzaMapStore;


public class PizzaMapStoreImpl implements PizzaMapStore  {
	public static Map<String,Pizza> map = new HashMap<>();
	private static int c;
	static {
	Date date = new Date();
	map.put("pizzahut",new Pizza("pizzahut", 100,"cheese","crust","tomato",35.0f,200.0f,date));
	map.put("lapino",new Pizza("lapino", 90,"pan","crust","chicken",30.0f,300.0f,date));
	map.put("dominos",new Pizza("dominos", 80,"jalapeno","crust","topping",25.0f,400.0f,date));
	c=3;
	}
	
	//adding new pizza
	@Override
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
		if(map.containsKey(e.getPizzaName())) {
			throw new PizzaAlreadyExistsException("Pizza Already Exists");
		}
		map.put(e.getPizzaName(), e);
		c++;
		System.out.println("Added in Hash Map");
	}
	
	//get pizza by name
	@Override
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
		System.out.println("in Hash Map");
		Set<String> keys = map.keySet();
		for(String p: keys) {
			if(p.equals(pizzaName)) {
				return map.get(p);
			}
		}
		throw new NoPizzaFoundException("No Pizza Found!");
	}
	
	//get pizza names by size
	@Override
	public Map<String, Pizza> getPizzaNamesBySize(int size) throws NoPizzaFoundException {
		System.out.println("in Hash Map");
		Map<String, Pizza> temp = new HashMap<>();
		Pizza[] value = new Pizza[c];
		Set<String> keys = map.keySet();
		int i=0;
		for(String k:keys) {
			value[i] = map.get(k);
			i++;
		}
		for(Pizza j:value) {
			if(j.getSizeInCms()==size) {
				temp.put(j.getPizzaName(), j);
				
			}
		}
		
		if(temp.size()>0) {
			return temp;
		}
		throw new NoPizzaFoundException("No Pizza Found!!");
	}
		
		/*for(Pizza p:value) {
			if(p.getSizeInCms()==size) {
				temp.put(p.getPizzaName(), p);
			}
		}*/

}

	
