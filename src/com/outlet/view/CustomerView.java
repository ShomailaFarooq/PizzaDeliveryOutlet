package com.outlet.view;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;


import com.outlet.beans.Pizza;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;
import com.outlet.interfaces.PizzaListStore;
import com.outlet.interfaces.PizzaMapStore;
import com.outlet.interfaces.PizzaSortedStore;
import com.outlet.interfaces.PizzaStore;
import com.outlet.storage.PizzaStoreFactory;

public class CustomerView {
	
	private PizzaStore pizzastore1;
	private PizzaListStore pizzastore2;
	private PizzaSortedStore pizzastore3;
	private PizzaMapStore pizzastore4;
	int ch;
	public CustomerView(int ch) {
		this.ch=ch;
		if(ch==1)
		pizzastore1 = (PizzaStore) PizzaStoreFactory.getPizzaStore(ch);
		else if(ch==2)
		pizzastore2 =  (PizzaListStore) PizzaStoreFactory.getPizzaStore(ch);
		else if(ch==3)
		pizzastore3 =  (PizzaSortedStore) PizzaStoreFactory.getPizzaStore(ch);
		else
		pizzastore4 =  (PizzaMapStore) PizzaStoreFactory.getPizzaStore(ch);
	}
	
	Scanner sc=new Scanner(System.in);

	//to add pizza details
	public void addPizzaDetailsAndStore() throws PizzaAlreadyExistsException,ParseException
	{	
		
		System.out.println("Enter pizza name: ");
		String pizzaName=sc.next();
		System.out.println("Enter size of pizza in cms: ");
		int sizeInCms=sc.nextInt();
		System.out.println("Enter first major ingredient: ");
		String majorIngredientOne=sc.next();
		System.out.println("Enter second major ingredient: ");
		String majorIngredientTwo=sc.next();
		System.out.println("Enter third major ingredient: ");
		String majorIngredientThree=sc.next();
		System.out.println("Enter weight: ");
		float weight=sc.nextFloat();
		System.out.println("Enter price: ");
		float price=sc.nextFloat();
		SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yy");
		System.out.println("Enter Date in dd/mm/yy format");
		String str=sc.next();
		Date dt=null;
		dt=sdf.parse(str);
		if(ch==1)
		pizzastore1.addNewPizza(new Pizza(pizzaName,sizeInCms,majorIngredientOne,majorIngredientTwo,majorIngredientThree,weight,price,dt));
		else if(ch==2)
		pizzastore2.addNewPizza(new Pizza(pizzaName,sizeInCms,majorIngredientOne,majorIngredientTwo,majorIngredientThree,weight,price,dt));
		else if(ch==3)
		pizzastore3.addNewPizza(new Pizza(pizzaName,sizeInCms,majorIngredientOne,majorIngredientTwo,majorIngredientThree,weight,price,dt));
		else	
	    pizzastore4.addNewPizza(new Pizza(pizzaName,sizeInCms,majorIngredientOne,majorIngredientTwo,majorIngredientThree,weight,price,dt));
	}
	
	//to display pizza details by name
	public void displayPizzaDetailsByName() throws NoPizzaFoundException{
		
		System.out.println("Enter the name to display pizza details by name: ");
		String pizzaname=sc.next();
		if(ch==1) {
		Pizza p1 = pizzastore1.getPizzaByName(pizzaname);
		p1.preparation();}
		else if(ch==2) {
		Pizza p2 = pizzastore2.getPizzaByName(pizzaname);
		p2.preparation();}
		else if(ch==3) {
		Pizza p3 = pizzastore3.getPizzaByName(pizzaname);
		p3.preparation();}
		else {
		Pizza p4 = pizzastore4.getPizzaByName(pizzaname);
		p4.preparation();}
		}
	
    //to print pizza names by size
	public void printPizzaNamesBySize() throws NoPizzaFoundException   {
		
		System.out.println("Enter the size to print pizza names by size: ");
		int size=sc.nextInt();
		
		if(ch==1)     {
		               Pizza parr[]=pizzastore1.getPizzaNamesBySize(size);
		               System.out.println("Stored in Array");
		               Stream.of(parr).forEach(System.out::println);
		               }
		
		else if(ch==2) {
		                List<Pizza> p = pizzastore2.getPizzaNamesBySize(size);
		                System.out.println("Stored in ArrayList");
		                for(Pizza i:p) {
			                            i.preparation();
				                       }
		               }
		
		else if(ch==3) {
		                TreeSet<Pizza> p =  pizzastore3.getPizzaNamesBySize(size);
		                System.out.println("Stored in Tree");
		                for(Pizza i:p) {
			                           i.preparation();
				                      }
		               }
			
		else           {
		                System.out.println("Stored Map");
				        Map<String, Pizza> p = pizzastore4.getPizzaNamesBySize(size);
				        Set<String> keys = p.keySet();
				        for(String key:keys) {
				       System.out.print(key+ ":" );
				       p.get(key).preparation();}
			}
		
			
		} 
}
	
	

